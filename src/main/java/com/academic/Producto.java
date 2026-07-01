package com.academic;

public abstract class Producto {

    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("[%s] %-25s | Tipo: %-8s | Precio: S/ %6.2f | Stock: %d",
                codigo, nombre, getTipo(), precio, stock);
    }
}
