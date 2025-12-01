package com.example.sec08;

import com.example.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public class Lec01SimpleCompletableFuture {

    public static final Logger log = LoggerFactory.getLogger(Lec01SimpleCompletableFuture.class);


    public static void main(String[] args) throws Exception {
        log.info("main start");
        var cf = slowTask();
        cf.thenAccept(v -> log.info("value={}", v));

        log.info("main end");
        CommonUtils.sleep(Duration.ofSeconds(2));
    }

    private static CompletableFuture<String> fastTask() {
        log.info("method start");
        var cf = new CompletableFuture<String>();
        cf.complete("hi");
        log.info("method end");
        return cf;
    }

    private static CompletableFuture<String> slowTask() {
        log.info("method start");
        var cf = new CompletableFuture<String>();

        Thread.ofVirtual().start(() -> {
            CommonUtils.sleep(Duration.ofSeconds(1));
            cf.complete("hi");
        });

        log.info("method end");
        return cf;
    }
}
