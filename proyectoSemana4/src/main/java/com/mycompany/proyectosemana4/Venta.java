package com.mycompany.proyectosemana4;

import java.time.LocalDateTime;

public class Venta extends Transaccion{
    
    private int idProducto;
    private int cantVenta;
    private int precioUnitarioVenta;
    
    public Venta(int idTransaccion, LocalDateTime fechaTransaccion, int idSucursal,int idProducto, int cantVenta, int precioUnitarioVenta){
        super(idTransaccion, fechaTransaccion,idSucursal);
        this.cantVenta = cantVenta; 
        this.idProducto = idProducto;
        this.precioUnitarioVenta = precioUnitarioVenta;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantVenta() {
        return cantVenta;
    }

    public void setCantVenta(int cantVenta) {
        this.cantVenta = cantVenta;
    }

    public int getPrecioUnitarioVenta() {
        return precioUnitarioVenta;
    }

    public void setPrecioUnitarioVenta(int precioUnitarioVenta) {
        this.precioUnitarioVenta = precioUnitarioVenta;
    }
    
    public String toJson() {
        return "{"
            + "\"tipo\":\"VENTA\","
            + "\"idTransaccion\":" + getIdTransaccion() + ","
            + "\"fechaTransaccion\":\"" + getFechaTransaccion() + "\","
            + "\"idSucursal\":" + getIdSucursal() + ","
            + "\"idProducto\":" + this.idProducto + ","
            + "\"cantidad\":" + this.cantVenta + ","
            + "\"precioUnitario\":" + this.precioUnitarioVenta
            + "}";
    }
    
}
