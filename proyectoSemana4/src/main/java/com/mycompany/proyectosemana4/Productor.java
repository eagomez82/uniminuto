package com.mycompany.proyectosemana4;

import javax.jms.*;
public class Productor {
    
    private static final String COLA = "COLA_TRANSACCIONES";
    
    public static void enviarCompra(Compra compra) {
    //public static void enviarMensaje(String texto) {
        try {
            Connection connection = ConexionActiveMQ.conectar();
            connection.start();

            Session session = connection.createSession(
                    false,
                    Session.AUTO_ACKNOWLEDGE
            );

            Queue queue = session.createQueue(COLA);

            MessageProducer producer = session.createProducer(queue);

            TextMessage message = session.createTextMessage(compra.toJson());
            producer.send(message);

            System.out.println("Compra enviada: " + compra.toJson());

            session.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void enviarVenta(Venta venta) {

    try {
        Connection connection = ConexionActiveMQ.conectar();
        connection.start();

        Session session = connection.createSession(
                false,
                Session.AUTO_ACKNOWLEDGE
        );

        Queue queue = session.createQueue("COLA_TRANSACCIONES");
        MessageProducer producer = session.createProducer(queue);

        TextMessage message = session.createTextMessage(venta.toJson());
        producer.send(message);

        System.out.println("Venta enviada: " + venta.toJson());

        session.close();
        connection.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
