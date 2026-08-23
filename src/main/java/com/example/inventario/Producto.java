package com.example.inventario;

public class Producto {
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto(String nombre, int cantidad, double precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setPrecio(double precio) { this.precio = precio; }

    public double getValorTotal() {
        return cantidad * precio;
    }

    @Override
    public String toString() {
        return nombre + " | Cant: " + cantidad + " | $" + String.format("%.2f", precio) +
                " | Total: $" + String.format("%.2f", getValorTotal());
    }
}
