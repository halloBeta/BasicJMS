package org.example.java.jms.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PublisherDriver {

    private static final Logger log =
            LoggerFactory.getLogger(PublisherDriver.class);

    public static void main(String[] args) {
        Publisher publisher = new Publisher();
        log.info("Sending messages using publisher...");
        try {
            publisher.initialize();
            for (int i = 1; i <= 5; i++) {
                publisher.publish("Message " + i);
            }
            publisher.clean();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
