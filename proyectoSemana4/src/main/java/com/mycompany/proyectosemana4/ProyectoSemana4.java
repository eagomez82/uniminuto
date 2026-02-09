/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectosemana4;

import java.time.LocalDateTime;
import com.mycompany.proyectosemana4.DB.ConexionDB;
import com.mycompany.proyectosemana4.servicio.ProductoSevicio;

/**
 *
 * @author eagom
 */
public class ProyectoSemana4 {

    public static void main(String[] args) {
        ConexionDB.conectar();

        //Productor.enviarMensaje("Hola desde ActiveMQ");
        Compra compra = new Compra(
            6,                          // idTransaccion
            LocalDateTime.now(),        // fecha
            1,                          // idSucursal
            2,                          // idProducto
            21,                         // cantidad
            3500                        // precio unitario
        );


        Venta venta = new Venta(
            7,                          // idTrasaccion
            LocalDateTime.now(),        // fecha
            2,                          // idSucursal
            1,                          // idProducto
            1,                          // cantida
            3500                        // Precio unitario
        );
        
        Productor.enviarCompra(compra);
        Consumidor.recibirMensaje();
        Productor.enviarVenta(venta);
        Consumidor.recibirMensaje();
        //Consumidor.recibirMensaje();
        
        //ProductoSevicio Sevicio = new ProductoSevicio();

        //Sevicio.obtenerProducto(1);
        //Sevicio.obtenerProducto(1); // sale del cache

        //System.out.println("ID Transacción: " + compra.getIdTransaccion());
        //System.out.println("Fecha: " + compra.getFechaTransaccion());
        //System.out.println("Sucursal: " + compra.getIdSucursal());
        
    }
}
