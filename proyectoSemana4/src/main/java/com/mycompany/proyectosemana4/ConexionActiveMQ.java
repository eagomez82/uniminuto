package com.mycompany.proyectosemana4;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import org.apache.activemq.ActiveMQConnectionFactory;


public class ConexionActiveMQ {
    private static final String URL = "tcp://localhost:61616";
    private static final String USER = "admin";
    private static final String PASSWORD = "admin";
    
    public static Connection conectar() {
        try {
            ConnectionFactory factory =
                    new ActiveMQConnectionFactory(USER, PASSWORD, URL);

            Connection connection = factory.createConnection();
            connection.start();

            System.out.println("Conectado a ActiveMQ");
            return connection;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
