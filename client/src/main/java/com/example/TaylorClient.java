package com.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.util.UUID;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicBoolean;

import com.example.DTOs.CalculateParamsDto;
import com.example.DTOs.JSON_RPC.JsonRpcRequestDto;
import com.example.DTOs.JSON_RPC.JsonRpcResponseDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class TaylorClient {

    private final DatagramSocket socket;
    private final InetAddress address;
    private final int port = 8081;
    private int idCounter = 1;
    private final AtomicBoolean limitReached = new AtomicBoolean(false);
    private final String uuid = UUID.nameUUIDFromBytes("4711".getBytes()).toString();
    private Gson gson;

    public TaylorClient() throws Exception {
        this.socket = new DatagramSocket();
        this.address = InetAddress.getByName("server");
        this.gson = new GsonBuilder().serializeNulls().create();
        connectWebSocket();
    }

    // WebSocket verbinden
    private void connectWebSocket() throws Exception {
        HttpClient httpClient = HttpClient.newHttpClient();

        String url = "ws://server:8082";

        httpClient.newWebSocketBuilder()
                .buildAsync(URI.create(url), new WebSocket.Listener() {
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

        System.out.println("[WebSocket] Verbunden mit "+ url);
    }

    // JSON-RPC Request
    private long calculate(String operation, long a, long b) throws Exception {

        if (limitReached.get()) {
            throw new IllegalStateException("Kostenlimit erreicht! Operation abgebrochen");
        }

        JsonRpcRequestDto<CalculateParamsDto> request = new JsonRpcRequestDto<CalculateParamsDto>("calculate",
                new CalculateParamsDto(operation, a, b, uuid), idCounter++);

        //Send request
        String json = this.gson.toJson(request);
        byte[] buf = json.getBytes();
        socket.send(new DatagramPacket(buf, buf.length, address, port));

        // Await response
        byte[] respBuf = new byte[1024];
        DatagramPacket datagramPacket = new DatagramPacket(respBuf, respBuf.length);
        socket.receive(datagramPacket);

        Thread.sleep(2);
        if (limitReached.get()) {  //avoid race condition
        throw new IllegalStateException("Kostenlimit erreicht! Operation abgebrochen");
    }


        String jsonResponse = new String(datagramPacket.getData(), 0, datagramPacket.getLength());

        JsonRpcResponseDTO response = gson.fromJson(jsonResponse, JsonRpcResponseDTO.class);

        if (response.getError() != null) {
            throw new IllegalArgumentException(response.getError().getMessage());
        }

        return ((Double) response.getResult()).longValue();
    }

    public void computeExp(long x, int N) throws Exception {
        System.out.println("Berechne e^" + x + " mit N=" + N);
        long sum = 0;

        try {
            for (int n = 0; n <= N; n++) {
                if (limitReached.get()) { //race condition
                throw new IllegalStateException("Kostenlimit erreicht! Operation abgebrochen");
            }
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
}