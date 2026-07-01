package com.academic;

import com.academic.GestorProductos;
import com.academic.Descontable;
import com.academic.Producto;
import com.academic.ProductoDigital;
import com.academic.ProductoFisico;

import java.util.List;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    private static final GestorProductos gestor = new GestorProductos();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        cargarDatosIniciales();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> listarProductos();
                case 3 -> buscarPorCodigo();
                case 4 -> buscarPorNombre();
                case 5 -> ordenarProductos();
                case 6 -> aplicarDescuento();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void cargarDatosIniciales() {
        gestor.registrarProducto(new ProductoFisico("F001", "Cuaderno A4", 8.50, 100, 0.30));
        gestor.registrarProducto(new ProductoFisico("F002", "Mochila Escolar", 65.00, 20, 0.80));
        gestor.registrarProducto(new ProductoDigital("D001", "Curso de Java Online", 49.90, 999, 1200));
        gestor.registrarProducto(new ProductoDigital("D002", "E-book de Programación", 19.90, 999, 15));
    }

    private static void mostrarMenu() {
        System.out.println("\n===== TIENDA ACADÉMICA =====");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Buscar producto por código");
        System.out.println("4. Buscar producto por nombre");
        System.out.println("5. Ordenar productos");
        System.out.println("6. Aplicar descuento a un producto");
        System.out.println("0. Salir");
    }

    private static void registrarProducto() {
        System.out.println("Tipo de producto: 1) Físico   2) Digital");
        int tipo = leerEntero("Seleccione tipo: ");

        System.out.print("Código: ");
        String codigo = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        double precio = leerDouble("Precio: ");
        int stock = leerEntero("Stock: ");

        Producto producto;
        if (tipo == 1) {
            double peso = leerDouble("Peso (kg): ");
            producto = new ProductoFisico(codigo, nombre, precio, stock, peso);
        } else {
            double tamano = leerDouble("Tamaño (MB): ");
            producto = new ProductoDigital(codigo, nombre, precio, stock, tamano);
        }

        boolean registrado = gestor.registrarProducto(producto);
        if (registrado) {
            System.out.println("Producto registrado correctamente.");
        } else {
            System.out.println("Error: ya existe un producto con ese código (HashSet detectó duplicado).");
        }
    }

    private static void listarProductos() {
        List<Producto> productos = gestor.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        productos.forEach(System.out::println);
    }

    private static void buscarPorCodigo() {
        System.out.print("Ingrese código a buscar: ");
        String codigo = sc.nextLine();
        Producto p = gestor.buscarPorCodigo(codigo);
        System.out.println(p != null ? p : "Producto no encontrado.");
    }

    private static void buscarPorNombre() {
        System.out.print("Ingrese texto del nombre a buscar: ");
        String nombre = sc.nextLine();
        List<Producto> resultados = gestor.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            resultados.forEach(System.out::println);
        }
    }

    private static void ordenarProductos() {
        System.out.println("Ordenar por: 1) Precio   2) Nombre");
        int op = leerEntero("Seleccione: ");
        if (op == 1) {
            gestor.ordenarPorPrecio();
        } else {
            gestor.ordenarPorNombre();
        }
        System.out.println("Productos ordenados:");
        listarProductos();
    }

    private static void aplicarDescuento() {
        System.out.print("Ingrese código del producto: ");
        String codigo = sc.nextLine();
        Producto p = gestor.buscarPorCodigo(codigo);

        if (p == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        if (p instanceof Descontable descontable) {
            double porcentaje = leerDouble("Porcentaje de descuento: ");
            double nuevoPrecio = descontable.aplicarDescuento(porcentaje);
            System.out.printf("Precio con descuento aplicado: S/ %.2f%n", nuevoPrecio);
        } else {
            System.out.println("Este producto no admite descuentos.");
        }
    }

    private static int leerEntero(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    private static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }
}
