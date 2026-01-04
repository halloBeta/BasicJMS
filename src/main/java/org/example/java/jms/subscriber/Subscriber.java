package org.example.java.jms.subscriber;
import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.MessageConsumer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.example.java.jms.config.JmsConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Subscriber {
    private Connection connection;
    private Session session;
    private MessageConsumer consumer;

    private static final Logger log =
            LoggerFactory.getLogger(Subscriber.class);

    public void initialize() throws JMSException {
        // create connection
        ConnectionFactory factory = new ActiveMQConnectionFactory(JmsConfig.BROKER_URL);
        connection = factory.createConnection();
        connection.setClientID("subscriber-client-1"); // needed for durable subscribers
        
        // create session from connection
        session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        // create topic
        Topic topic = session.createTopic(JmsConfig.TOPIC_NAME);
        // create durable subscriber
        consumer = session.createDurableSubscriber(topic, "durable-subscription-1");
        consumer.setMessageListener(message -> {
            try {
                log.info("Received message: " + ((TextMessage) message).getText());
            } catch (JMSException e) {
                e.printStackTrace();
            }
        });
        connection.start();
        log.info("Subscriber started with durable subscription...");
    }

    public void clean() throws JMSException {
        consumer.close();
        session.close();
        connection.close();
    }
}