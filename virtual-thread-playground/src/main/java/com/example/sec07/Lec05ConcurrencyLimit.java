package com.example.sec07;

import com.example.sec07.client.Client;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Lec05ConcurrencyLimit {

    public static final Logger log = LoggerFactory.getLogger(Lec05ConcurrencyLimit.class);


    public static void main(String[] args) throws ExecutionException, InterruptedException {
        var factory = Thread.ofVirtual().name("virtual-", 1).factory();
        execute(Executors.newFixedThreadPool(3), 20);
    }

    private static void execute(ExecutorService executorService, int taskCount) {
        try (executorService) {
            for (int i = 1; i < taskCount; i++) {
                int j = i;
                executorService.submit(() -> printProductInfo(j));
            }
            log.info("submitted");
        }
    }

    private static void printProductInfo(int id) {
        log.info("{} => {}", id, Client.getProduct(id));
    }
}
