package com.mycompany.proyectosemana4.Cache;

import java.util.HashMap;
import java.util.Map;
import com.mycompany.proyectosemana4.modelo.Producto;

public class CacheProduct {
    private static final Map<Integer, Producto> cacheProductos = new HashMap<>();

    // Guardar producto en caché
    public static void put(Producto producto) {
        cacheProductos.put(producto.getIdProducto(), producto);
        System.out.println("[CACHE] Producto guardado: " + producto.getIdProducto());
    }

    // Obtener producto desde caché
    public static Producto get(int idProducto) {
        System.out.println("[CACHE] Producto recuperado: " + idProducto);
        return cacheProductos.get(idProducto);
    }

    // Verificar si existe en caché
    public static boolean contains(int idProducto) {
        return cacheProductos.containsKey(idProducto);
    }

    // Limpiar caché
    public static void clear() {
        cacheProductos.clear();
    }
    
    public static void invalidate(int idProducto) {
    if (cacheProductos.containsKey(idProducto)) {
        cacheProductos.remove(idProducto);
        System.out.println("[CACHE] Producto invalidado: " + idProducto);
    }
}
    
}
