package com.academic;


public class ProductoDigital extends Producto implements Descontable {

    private double tamanoMB;

    public ProductoDigital(String codigo, String nombre, double precio, int stock, double tamanoMB) {
        super(codigo, nombre, precio, stock);
        this.tamanoMB = tamanoMB;
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    @Override
    public String getTipo() {
        return "Digital";
    }

    @Override
    public double aplicarDescuento(double porcentajeDescuento) {
        // Los productos digitales no tienen costo logístico,
        // por lo que se les aplica un 5% adicional de descuento.
        double descuentoTotal = porcentajeDescuento + 5;
        return precio - (precio * descuentoTotal / 100);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tamaño: %.2f MB", tamanoMB);
    }
}