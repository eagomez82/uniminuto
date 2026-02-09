/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectosemana4.DB;

import com.mycompany.proyectosemana4.modelo.Producto;

public class ProductoDAO {
    // consulta JDBC
       public Producto buscarPorId(int idProducto) {

        // Simulación de BD
        return new Producto(idProducto, "Laptop", 2500.0);
    }
}
