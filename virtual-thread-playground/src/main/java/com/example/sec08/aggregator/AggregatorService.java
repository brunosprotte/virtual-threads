package com.example.sec08.aggregator;

import com.example.sec08.client.Client;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public class AggregatorService {

    private final ExecutorService executorService;

    public AggregatorService(ExecutorService executorService) {
        this.executorService = executorService;
    }

    public ProductDTO getProductDto(int id) {
        var product = CompletableFuture.supplyAsync(() -> Client.getProduct(id), executorService)

                .exceptionally(e -> "product not found")
                .orTimeout(2000, TimeUnit.MILLISECONDS)
                .exceptionally(ex -> null);

        var rating = CompletableFuture.supplyAsync(() -> Client.getRating(id), executorService)
                .exceptionally(ex -> -1)
                .orTimeout(2000, TimeUnit.MILLISECONDS)
                .exceptionally(ex -> -2);

        return new ProductDTO(id, product.join(), rating.join());
    }
}
