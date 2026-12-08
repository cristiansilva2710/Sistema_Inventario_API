package com.sena.inventario;

import java.math.BigDecimal;

public class Producto {
    private int id;
    private String nombre;
    private int cantidad;
    private BigDecimal precio;

    public Producto(int id, String nombre, int cantidad, BigDecimal precio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecio() { return precio; }
}
