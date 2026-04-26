package com.example;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    public static void main(String[] args) {
        try {
            HttpClient httpClient = HttpClient.newHttpClient();

            // TODO: replace HTTP request with JSON-RPC request
            HttpRequest totalRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/math/total-costs"))
                    .GET()
                    .build();

            // TODO: replace HTTP request with JSON-RPC request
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
            // TODO: replace HTTP request with JSON-RPC request
            response = httpClient.send(totalRequest, HttpResponse.BodyHandlers.ofString()); // ← kein neues
                                                                                            // 'HttpResponse'
            System.out.println("Gesamtkosten nachher: " + response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}