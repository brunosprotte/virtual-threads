package com.example.sec07;

import com.example.sec07.aggregator.AggregatorService;
import com.example.sec07.aggregator.ProductDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

public class Lec04AggregatorDemo {

    public static final Logger log = LoggerFactory.getLogger(Lec04AggregatorDemo.class);

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        var executor = Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("virtual-", 1).factory());

        var aggregator = new AggregatorService(executor);

        var futures = IntStream.rangeClosed(1, 50)
                .mapToObj(id -> executor.submit(() -> aggregator.getProductDto(id)))
                .toList();

        List<ProductDTO> list = futures.stream()
                .map(Lec04AggregatorDemo::toProductDto)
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
