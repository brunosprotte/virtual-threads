package com.example.sec07;

import com.example.sec07.client.Client;
import com.example.sec07.concurrencyLimit.ConcurrencyLimiter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;

public class Lec06ConcurrencyLimitWithSemaphore {

    public static final Logger log = LoggerFactory.getLogger(Lec06ConcurrencyLimitWithSemaphore.class);


    public static void main(String[] args) throws Exception {
        var factory = Thread.ofVirtual().name("virtual-", 1).factory();
        var limiter = new ConcurrencyLimiter(Executors.newThreadPerTaskExecutor(factory), 100);
        execute(limiter, 1000);
    }

    private static void execute(ConcurrencyLimiter concurrencyLimiter, int taskCount) throws Exception {
        try (concurrencyLimiter) {
            for (int i = 1; i < taskCount; i++) {
                int j = i;
                concurrencyLimiter.submit(() -> printProductInfo(j));
            }
            log.info("submitted");
        }
    }

    private static String printProductInfo(int id) {
        var product = Client.getProduct(id);
        log.info("{} => {}", id, product);
        return product;
    }
}
