package com.example.sec07;

import com.example.sec07.client.Client;
import com.example.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class Lec07ScheduledExecutorWithVirtualThread {

    public static final Logger log = LoggerFactory.getLogger(Lec07ScheduledExecutorWithVirtualThread.class);


    public static void main(String[] args) throws Exception {
        scheduled();
    }

    private static void scheduled() {

        var scheduler = Executors.newSingleThreadScheduledExecutor();

        var factory = Thread.ofVirtual().name("virtual-", 1).factory();
        var executorService = Executors.newThreadPerTaskExecutor(factory);

        //schedule with a platform thread and execute the task with a virtual thread
        try (scheduler; executorService) {
            scheduler.scheduleAtFixedRate(() -> {
                executorService.submit(() -> printProductInfo(1));
                log.info("executing task");
            }, 0, 3, TimeUnit.SECONDS);
            CommonUtils.sleep(Duration.ofSeconds(15));
        }
    }

    private static void printProductInfo(int id) {
        log.info("{} => {}", id, Client.getProduct(id));
    }
}
