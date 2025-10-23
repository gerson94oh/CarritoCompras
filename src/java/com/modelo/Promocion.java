
package com.modelo;



public class Promocion {
    private int id;
    private String nombre;
    private double precioOriginal;
    private double precioDescuento;
    private String descripcion;

    public Promocion() {}

    public Promocion(int id, String nombre, double precioOriginal, double precioDescuento, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.precioOriginal = precioOriginal;
        this.precioDescuento = precioDescuento;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioOriginal() {
        return precioOriginal;
    }

    public void setPrecioOriginal(double precioOriginal) {
        this.precioOriginal = precioOriginal;
    }

    public double getPrecioDescuento() {
        return precioDescuento;
    }

    public void setPrecioDescuento(double precioDescuento) {
        this.precioDescuento = precioDescuento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}