package com.gaston;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ClienteApi {

    private static final String API_KEY = "TU_API_KEY";

    public String obtenerDatos() throws Exception {

        String url = "https://v6.exchangerate-api.com/v6/719cd6d89624d7542f27af13/latest/USD";

        HttpClient cliente = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                cliente.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}