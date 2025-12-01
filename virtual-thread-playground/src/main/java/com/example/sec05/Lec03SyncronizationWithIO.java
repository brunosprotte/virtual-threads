package com.example.sec05;

import com.example.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Lec03SyncronizationWithIO {

    public static final Logger log = LoggerFactory.getLogger(Lec03SyncronizationWithIO.class);

    public static final List<Integer> list = new ArrayList<>();

    static {
        System.setProperty("jdk.tracePinnedThreads", "short");
    }

    public static void main(String[] args) {
        Runnable runnable = () -> log.info("*** Test message ***");

//        demo(Thread.ofPlatform());
//        Thread.ofPlatform().start(runnable);

        demo(Thread.ofVirtual());
        Thread.ofVirtual().start(runnable);

        CommonUtils.sleep(Duration.ofSeconds(15));
    }

    private static void demo(Thread.Builder builder) {
        for (int i = 0; i < 50; i++) {
            builder.start(() -> {
                log.info("Thread started. {}", Thread.currentThread());

                ioTask();

                log.info("Thread ended. {}", Thread.currentThread());
            });
        }
    }

    private static synchronized void ioTask() {
        CommonUtils.sleep(Duration.ofSeconds(10));
    }

}
