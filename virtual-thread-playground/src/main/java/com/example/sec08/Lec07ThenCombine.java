package com.example.sec08;

import com.example.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.*;

public class Lec07ThenCombine {

    public static final Logger log = LoggerFactory.getLogger(Lec07ThenCombine.class);

    record Airfare(String arline, int amount) {
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var cf1 = getDeltaAirfare(executor);
            var cf2 = getFrontierAirfare(executor);

            var bestDeal = cf1.thenCombine(cf2, (a, b) -> a.amount() <= b.amount() ? a : b)
                    .thenApply(af -> new Airfare(af.arline, (int) (af.amount() * 0.9)))
                    .join();

            log.info("best deal = {}", bestDeal);
        }

    }

    private static CompletableFuture<Airfare> getDeltaAirfare(ExecutorService executorService) {
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100, 1000);
            CommonUtils.sleep(Duration.ofMillis(random));
            log.info("Delta {}", random);
            return new Airfare("Delta", random);
        }, executorService);
    }

    private static CompletableFuture<Airfare> getFrontierAirfare(ExecutorService executorService) {
        return CompletableFuture.supplyAsync(() -> {
            var random = ThreadLocalRandom.current().nextInt(100, 1000);
            CommonUtils.sleep(Duration.ofMillis(random));
            log.info("Frontier {}", random);
            return new Airfare("Frontier", random);
        }, executorService);
    }

}
