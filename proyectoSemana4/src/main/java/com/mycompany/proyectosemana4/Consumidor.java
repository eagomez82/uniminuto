package com.mycompany.proyectosemana4;

import javax.jms.Message;
import javax.jms.MessageConsumer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mycompany.proyectosemana4.DB.ConexionDB;
import com.mycompany.proyectosemana4.Cache.CacheProduct;


public class Consumidor {

    public static void recibirMensaje() {

        javax.jms.Connection jmsConnection = null;
        Session jmsSession = null;
        java.sql.Connection dbConnection  = null;

        try {
            // Conexion ActiveMQ
            jmsConnection = ConexionActiveMQ.conectar();
            jmsConnection.start();

            jmsSession = jmsConnection.createSession(
                    true,
                    Session.SESSION_TRANSACTED
            );

            Queue queue = jmsSession.createQueue("COLA_TRANSACCIONES");
            MessageConsumer consumer = jmsSession.createConsumer(queue);

            // Recibir mensaje
            Message message = consumer.receive(5000);

            if (!(message instanceof TextMessage)) {
                jmsSession.rollback();
                return;
            }

            String texto = ((TextMessage) message).getText();
            System.out.println("Mensaje recibido: " + texto);

            // Extraer datos
            String json = ((TextMessage) message).getText();
            
            String tipo = extraerTipo(json);
            int idProducto = extraerIdProducto(json);
            int idSucursal = extraerIdSucursal(json);

            // Conexion DB
            dbConnection  = ConexionDB.conectar();
            dbConnection .setAutoCommit(false);

            // Validaciones
            validarProducto(dbConnection , idProducto);
            validarSucursal(dbConnection , idSucursal);

            // Insertar transacción
            PreparedStatement ps = dbConnection.prepareStatement(
                "INSERT INTO transacciones (tipo, descripcion, idProducto, idSucursal) " +
                "VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, tipo);
            ps.setString(2, json);
            ps.setInt(3, idProducto);
            ps.setInt(4, idSucursal);

            ps.executeUpdate();

            // Commit

            dbConnection.commit();
            jmsSession.commit();

            // Caché
            CacheProduct.invalidate(idProducto);

            System.out.println("Commit exitoso (" + tipo + ") y cache invalidado");

        } catch (Exception e) {
            try {
                if (dbConnection  != null) dbConnection .rollback();
                if (jmsSession != null) jmsSession.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            System.out.println("Rollback ejecutado");
            e.printStackTrace();

        } finally {
            try {
                if (dbConnection != null) dbConnection.close();
                if (jmsSession != null) jmsSession.close();
                if (jmsConnection != null) jmsConnection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Métodos auxiliares

    private static int extraerIdProducto(String json) {
        int index = json.indexOf("\"idProducto\":");
        if (index == -1) return -1;
        int inicio = index + 13;
        int fin = json.indexOf(",", inicio);
        return Integer.parseInt(json.substring(inicio, fin));
    }

    private static int extraerIdSucursal(String json) {
        int index = json.indexOf("\"idSucursal\":");
        if (index == -1) return -1;
        int inicio = index + 13;
        int fin = json.indexOf(",", inicio);
        return Integer.parseInt(json.substring(inicio, fin));
    }

    private static String extraerTipo(String json) {
        int index = json.indexOf("\"tipo\":\"");
        if (index == -1) return "";
        int inicio = index + 8;
        int fin = json.indexOf("\"", inicio);
        return json.substring(inicio, fin);
    }

    private static void validarProducto(Connection dbConn, int idProducto) throws SQLException {
        PreparedStatement ps = dbConn.prepareStatement(
            "SELECT 1 FROM Productos WHERE idProducto = ?"
        );
        ps.setInt(1, idProducto);
        ResultSet rs = ps.executeQuery();
        if (!rs.next()) {
            throw new SQLException("Producto no existe "+ idProducto);
        }
    }

    private static void validarSucursal(java.sql.Connection conn, int idSucursal) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
            "SELECT 1 FROM Sucursales WHERE idSucrusal = ?"
        );
        ps.setInt(1, idSucursal);
        ResultSet rs = ps.executeQuery();
        if (!rs.next()) {
            throw new SQLException("Sucursal no existe");
        }
    }
}

