package com.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.WebSocket;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicBoolean;

public class TaylorClient {

    private final DatagramSocket socket;
    private final InetAddress address;
    private final int port = 8081;
    private int idCounter = 1;

    // Flag: wird true sobald WebSocket "Kostenlimit erreicht" meldet
    private final AtomicBoolean limitReached = new AtomicBoolean(false);

    public TaylorClient() throws Exception {
        this.socket = new DatagramSocket();
        this.address = InetAddress.getByName("localhost");
        connectWebSocket();
    }

    // ── WebSocket verbinden ──────────────────────────────────────
    private void connectWebSocket() throws Exception {
        HttpClient httpClient = HttpClient.newHttpClient();
        httpClient.newWebSocketBuilder()
                .buildAsync(URI.create("ws://localhost:8082"), new WebSocket.Listener() {
                    @Override
                    public CompletionStage<?> onText(WebSocket ws, CharSequence data, boolean last) {
                        String msg = data.toString();
                        System.out.println("[WebSocket] Nachricht: " + msg);
                        if (msg.contains("Kostenlimit")) {
                            limitReached.set(true);
                        }
                        return WebSocket.Listener.super.onText(ws, data, last);
                    }

                    @Override
                    public void onError(WebSocket ws, Throwable error) {
                        System.err.println("[WebSocket] Fehler: " + error.getMessage());
                    }
                }).join();

        System.out.println("[WebSocket] Verbunden mit ws://localhost:8082");
    }

    // ── JSON-RPC Request ─────────────────────────────────────────
    private long calculate(String operation, long a, long b) throws Exception {
        // Vor jedem Request prüfen ob Limit erreicht
        if (limitReached.get()) {
            throw new IllegalStateException("Kostenlimit erreicht! Operation abgebrochen");
        }

        String request = String.format(
                "{\"jsonrpc\":\"2.0\",\"method\":\"calculate\",\"params\":{\"operation\":\"%s\",\"a\":%d,\"b\":%d},\"id\":%d}",
                operation, a, b, idCounter++);

        byte[] buf = request.getBytes();
        socket.send(new DatagramPacket(buf, buf.length, address, port));

        byte[] respBuf = new byte[1024];
        DatagramPacket response = new DatagramPacket(respBuf, respBuf.length);
        socket.receive(response);

        String json = new String(response.getData(), 0, response.getLength());
        String resultStr = json.replaceAll(".*\"result\":(\\-?[0-9]+).*", "$1");

        Thread.sleep(50);

        if (limitReached.get()) {
            throw new IllegalStateException("Kostenlimit erreicht! Operation abgebrochen");
        }

        return Long.parseLong(resultStr);
    }

    public void computeExp(long x, int N) throws Exception {
        System.out.println("Berechne e^" + x + " mit N=" + N);
        long sum = 0;

        try {
            for (int n = 0; n <= N; n++) {
                long xPowN = (n == 0) ? 1 : calculate("^", x, n);
                long nFac = (n == 0) ? 1 : calculate("!", n, 0);
                long term = calculate("/", xPowN, nFac);
                sum = (n == 0) ? term : calculate("+", sum, term);

                System.out.printf("n=%d: %d^%d / %d! = %d / %d = %d  Summe: %d%n",
                        n, x, n, n, xPowN, nFac, term, sum);
            }
            System.out.println("\nErgebnis: e^" + x + " = " + sum);

        } catch (IllegalStateException e) {
            // Limit wurde vom WebSocket gemeldet
            System.out.println("Abgebrochen: " + e.getMessage());
            System.out.println("Bisheriges Ergebnis: e^" + x + " = " + sum);
        }
    }

    public static void main(String[] args) throws Exception {
        HttpClient httpClient = HttpClient.newHttpClient();

        HttpRequest totalRequest = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:8080/math/total-costs"))
            .GET()
            .build();

        HttpRequest resetRequest = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:8080/math/reset-costs"))
            .POST(HttpRequest.BodyPublishers.noBody())
            .build();

        // Kosten vorher anzeigen
        HttpResponse<String> response = httpClient.send(totalRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("Gesamtkosten vorher: " + response.body());

        // Reset
        httpClient.send(resetRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("Kosten zurückgesetzt");

        // Taylor berechnen
        TaylorClient client = new TaylorClient();
        client.computeExp(40, 50);

        // Reset nach Berechnung
        httpClient.send(resetRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println("Kosten zurückgesetzt");

        // Kosten nachher anzeigen
        response = httpClient.send(totalRequest, HttpResponse.BodyHandlers.ofString());  // ← kein neues 'HttpResponse'
        System.out.println("Gesamtkosten nachher: " + response.body());
        }
    }