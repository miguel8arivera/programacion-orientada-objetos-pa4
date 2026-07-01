package com.academic;

public class ProductoFisico extends Producto implements Descontable {
    private double pesoKg;

    public ProductoFisico(String codigo, String nombre, double precio, int stock, double pesoKg) {
        super(codigo, nombre, precio, stock);
        this.pesoKg = pesoKg;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    @Override
    public String getTipo() {
        return "Físico";
    }

    @Override
    public double aplicarDescuento(double porcentajeDescuento) {
        return precio - (precio * porcentajeDescuento / 100);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Peso: %.2f kg", pesoKg);
    }
}
