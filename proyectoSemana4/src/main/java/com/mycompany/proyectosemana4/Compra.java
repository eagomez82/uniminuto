package com.mycompany.proyectosemana4;

import java.time.LocalDateTime;


public class Compra extends Transaccion {
        
    private int idProducto;
    private int cantCompra;
    private int precioUnitarioCompra;
    
    public Compra (int idTransaccion, LocalDateTime fechaTransaccion, int idSucursal,int idProducto, int cantCompra, int precioUnitarioCompra){
        
        super(idTransaccion, fechaTransaccion,idSucursal);
        this.cantCompra = cantCompra;
        this.idProducto = idProducto;
        this.precioUnitarioCompra = precioUnitarioCompra; 
        
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantCompra() {
        return cantCompra;
    }

    public void setCantCompra(int cantCompra) {
        this.cantCompra = cantCompra;
    }

    public int getPrecioUnitarioCompra() {
        return precioUnitarioCompra;
    }

    public void setPrecioUnitarioCompra(int precioUnitarioCompra) {
        this.precioUnitarioCompra = precioUnitarioCompra;
    }
    
    public String toJson() {
    return "{"
        + "\"tipo\":\"COMPRA\","
        + "\"idTransaccion\":" + getIdTransaccion() + ","
        + "\"fechaTransaccion\":\"" + getFechaTransaccion() + "\","
        + "\"idSucursal\":" + getIdSucursal() + ","
        + "\"idProducto\":" + idProducto + ","
        + "\"cantidad\":" + cantCompra + ","
        + "\"precio\":" + precioUnitarioCompra
        + "}";
}
}
