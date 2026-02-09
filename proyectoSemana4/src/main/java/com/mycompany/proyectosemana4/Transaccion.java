package com.mycompany.proyectosemana4;
import java.time.LocalDateTime;

public class Transaccion {

    private int idTransaccion;
    private LocalDateTime fechaTransaccion;
    private int idSucursal;
    
    public Transaccion(int idTransaccion, LocalDateTime fechaTransaccion, int idSucursal) {
        this.idTransaccion = idTransaccion;
        this.fechaTransaccion = fechaTransaccion;
        this.idSucursal = idSucursal;
    }

    public int getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(int idTransaccion) {
        this.idTransaccion = idTransaccion;
    }
    public LocalDateTime getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(LocalDateTime fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    public int getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(int idSucursal) {
        this.idSucursal = idSucursal;
    }

    
}
