package com.inventario.modelo;

/**
 * Clase Modelo Producto
 * Evidencia: GA7-220501096-AA2-EV02
 * Aprendiz: Cristian Duvan Silva Montenegro
 */
public class Producto {
    private int id;
    private String codigo;
    private String nombre;
    private String categoria;
    private int cantidad;
    private double precioUnitario;

    public Producto() {
    }

    public Producto(int id, String codigo, String nombre, String categoria, int cantidad, double precioUnitario) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
