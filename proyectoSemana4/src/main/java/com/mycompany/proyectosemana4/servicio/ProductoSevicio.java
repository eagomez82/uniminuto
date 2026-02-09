/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectosemana4.servicio;
import com.mycompany.proyectosemana4.Cache.CacheProduct;
import com.mycompany.proyectosemana4.DB.ProductoDAO;
import com.mycompany.proyectosemana4.modelo.Producto;

public class ProductoSevicio {
    private final ProductoDAO productoDAO = new ProductoDAO();

    public Producto obtenerProducto(int idProducto) {

        // 1️⃣ Buscar en caché
        if (CacheProduct.contains(idProducto)) {
            System.out.println("Producto obtenido desde CACHE");
            return CacheProduct.get(idProducto);
        }

        // 2️⃣ Buscar en BD
        Producto producto = productoDAO.buscarPorId(idProducto);

        // 3️⃣ Guardar en caché
        if (producto != null) {
            CacheProduct.put(producto);
        }

        return producto;
    }
}
