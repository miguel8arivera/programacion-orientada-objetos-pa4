package com.academic;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GestorProductos {
    private final List<Producto> productos;
    private final Set<String> codigosRegistrados;

    public GestorProductos() {
        this.productos = new ArrayList<>();
        this.codigosRegistrados = new HashSet<>();
    }

    /**
     * Registra un producto solo si su código aún no existe.
     *
     * @return true si se registró, false si el código ya existía.
     */
    public boolean registrarProducto(Producto producto) {
        if (codigosRegistrados.contains(producto.getCodigo())) {
            return false;
        }
        productos.add(producto);
        codigosRegistrados.add(producto.getCodigo());
        return true;
    }

    public List<Producto> listarProductos() {
        return productos;
    }

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public List<Producto> buscarPorNombre(String textoBusqueda) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(textoBusqueda.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public void ordenarPorPrecio() {
        productos.sort(Comparator.comparingDouble(Producto::getPrecio));
    }

    public void ordenarPorNombre() {
        productos.sort(Comparator.comparing(Producto::getNombre));
    }
}
