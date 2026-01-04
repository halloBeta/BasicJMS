package org.example.java.jms.publisher;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.DeliveryMode;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.Topic;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.example.java.jms.config.JmsConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Publisher {

    private Connection connection;
    private Session session;
    private MessageProducer producer;

    private static final Logger log =
            LoggerFactory.getLogger(Publisher.class);

    public void initialize() throws JMSException {
        // create connection
        ConnectionFactory factory = new ActiveMQConnectionFactory(JmsConfig.BROKER_URL);
        connection = factory.createConnection();

        // create session from connection
        session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

        // create topic and producer
        Topic topic = session.createTopic(JmsConfig.TOPIC_NAME);
        producer = session.createProducer(topic);
        producer.setDeliveryMode(DeliveryMode.PERSISTENT);
        connection.start();
        log.info("Publisher started...");
    }

    public void publish(String text) throws JMSException {
        TextMessage message = session.createTextMessage(text);
        producer.send(message);
        log.info("Published: {}", text);
    }

    public void clean() throws JMSException {
        producer.close();
        session.close();
        connection.close();
    }   
}