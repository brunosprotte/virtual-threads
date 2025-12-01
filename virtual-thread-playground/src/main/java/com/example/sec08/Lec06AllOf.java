package com.example.sec08;

import com.example.sec08.aggregator.AggregatorService;
import com.example.sec08.aggregator.ProductDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class Lec06AllOf {

    public static final Logger log = LoggerFactory.getLogger(Lec06AllOf.class);

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        var executor = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("virtual-", 1).factory());

        var aggregator = new AggregatorService(executor);

        var futures = IntStream.rangeClosed(1, 100)
                .mapToObj(id -> CompletableFuture.supplyAsync(() -> aggregator.getProductDto(id), executor))
                .toList();

        CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new)).join();

        List<ProductDTO> list = futures.stream()
                .map(CompletableFuture::join)
                .toList();

        log.info("list-1 {}", list);
    }

    private static ProductDTO toProductDto(Future<ProductDTO> productDTOFuture) {
        try {
            return productDTOFuture.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
