package com.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    public static void main(String[] args) {

        try { // warten 10 sek bis server in container ausgeführt wird
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }  // 10 Sekunden

        try {
            HttpClient httpClient = HttpClient.newHttpClient();

            // get total cost
            HttpRequest totalRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://server:8080/math/total-costs"))
                    .GET()
                    .build();

            // reset total cost
            HttpRequest resetRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://server:8080/math/reset-costs"))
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
            response = httpClient.send(totalRequest, HttpResponse.BodyHandlers.ofString()); // ← kein neues
                                                                                            // 'HttpResponse'
            System.out.println("Gesamtkosten nachher: " + response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}