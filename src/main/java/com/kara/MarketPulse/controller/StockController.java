package com.kara.MarketPulse.controller;

import com.kara.MarketPulse.model.BaseFinancialEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

@RestController
public class StockController {

    private static final HttpClient client = HttpClient.newHttpClient();

    @GetMapping("/stock")
    public String getStock () {

        String url =
                "https://query1.finance.yahoo.com/v7/finance/quote?symbols=GOOG";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        CompletableFuture<Void> future =
                client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                        .thenApply(HttpResponse::body)
                        .thenAccept(body -> {
                            System.out.println("Response received:");
                            System.out.println(body);
                        })
                        .exceptionally(ex -> {
                            System.err.println("API call failed: " + ex.getMessage());
                            return null;
                        });

        // Keep JVM alive for async completion (demo only)
        future.join();
    }
}
