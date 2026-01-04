package org.example.java.jms.subscriber;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SubscriberDriver {

    private static final Logger log =
            LoggerFactory.getLogger(SubscriberDriver.class);

    public static void main(String[] args) throws Exception {
        Subscriber subscriber = new Subscriber();
        subscriber.initialize();

        log.info("Subscriber driver running...");
        Thread.sleep(Long.MAX_VALUE);
    }
}
