package com.example.sec06;

import com.example.util.CommonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.concurrent.ThreadFactory;

public class Lec01ThreadFactory {

    public static final Logger log = LoggerFactory.getLogger(Lec01ThreadFactory.class);

    public static void main(String[] args) {
        demo(Thread.ofVirtual().name("virutal-", 1).factory());
        CommonUtils.sleep(Duration.ofSeconds(3));
    }


    public static void demo(ThreadFactory factory) {
        for (int i = 0; i < 3; i++) {

            var t = factory.newThread(() -> {
                log.info("Task started. {}", Thread.currentThread());

                var ct = factory.newThread(() -> {
                    log.info("Child Task started. {}", Thread.currentThread());
                    CommonUtils.sleep(Duration.ofSeconds(2));
                    log.info("Child Task ended. {}", Thread.currentThread());
                });

                ct.start();

                log.info("Task ended. {}", Thread.currentThread());
            });
            t.start();
        }
    }

}
