/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectosemana4.Cache;

import java.util.HashMap;
import java.util.Map;
import com.mycompany.proyectosemana4.modelo.Sucursal;

public class CacheBranch {
    private static final Map<Integer, Sucursal> cacheSucursales = new HashMap<>();

    public static void put(Sucursal sucursal) {
        cacheSucursales.put(sucursal.getIdSucursal(), sucursal);
    }

    public static Sucursal get(int idSucursal) {
        return cacheSucursales.get(idSucursal);
    }

    public static boolean contains(int idSucursal) {
        return cacheSucursales.containsKey(idSucursal);
    }

    public static void clear() {
        cacheSucursales.clear();
    }
}
