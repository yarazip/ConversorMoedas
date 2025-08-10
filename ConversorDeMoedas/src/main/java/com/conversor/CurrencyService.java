package com.conversor;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class CurrencyService {
    private static final String API_KEY = System.getenv("EXCHANGE_RATE_API_KEY");
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    private static final boolean DEBUG = false;

    public double getRate(String from, String to) throws IOException, InterruptedException {
        if (API_KEY == null || API_KEY.isEmpty()) {
            throw new RuntimeException("Chave da API não está definida. Defina a variável de ambiente EXCHANGE_RATE_API_KEY.");
        }

        String url = BASE_URL + API_KEY + "/latest/" + from;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (DEBUG) {
            System.out.println("Resposta da API: " + response.body());
        }

        Gson gson = new Gson();
        CurrencyResponse currencyResponse = gson.fromJson(response.body(), CurrencyResponse.class);

        if (currencyResponse == null ||
            currencyResponse.getConversionRates() == null ||
            !currencyResponse.getConversionRates().containsKey(to)) {
            throw new RuntimeException("Taxa de conversão não encontrada. Verifique a moeda ou a chave da API.");
        }

        return currencyResponse.getConversionRates().get(to);
    }
}
