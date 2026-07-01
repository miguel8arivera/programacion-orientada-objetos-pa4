# 🛒 Sistema de Gestión de Productos — Tienda Académica (PA4)

Evaluación **PA4 - Programación Orientada a Objetos**. Sistema en Java que gestiona el registro, búsqueda y ordenamiento de productos, aplicando herencia, clase abstracta, interfaz y sobrescritura de métodos.

## 📋 Integrantes del equipo

| N°  | Nombre completo        |
| --- | ---------------------- |
| 1   | **********\_********** |
| 2   | **********\_********** |
| 3   | **********\_********** |
| 4   | **********\_********** |

## 🎯 Objetivo

Desarrollar una solución en Java para una tienda académica que permita registrar, listar, buscar y ordenar productos, garantizando la unicidad de sus códigos y demostrando el uso de una jerarquía de clases orientada a objetos.

## 🧩 Descripción de la solución

El sistema modela dos tipos de productos que comparten atributos comunes pero se comportan distinto:

- **`Producto`** (clase abstracta): define los atributos base (`código`, `nombre`, `precio`, `stock`) y obliga a cada subclase a implementar `getTipo()`.
- **`Descontable`** (interfaz): define el contrato `aplicarDescuento(double)`, que cada producto implementa con su propia lógica de negocio.
- **`ProductoFisico`** (hereda de `Producto`, implementa `Descontable`): agrega el atributo `pesoKg` y aplica el descuento tal cual se solicita.
- **`ProductoDigital`** (hereda de `Producto`, implementa `Descontable`): agrega el atributo `tamanoMB` y aplica un **5% adicional** de descuento, ya que no tiene costo logístico — esto demuestra sobrescritura real de comportamiento, no solo de datos.
- **`GestorProductos`**: administra dos colecciones:
  - `ArrayList<Producto>` → almacena todos los productos registrados.
  - `HashSet<String>` → controla la unicidad de los códigos, evitando duplicados.
- **`Main`**: expone un menú de consola para registrar, listar, buscar (por código y por nombre) y ordenar (por precio y por nombre) los productos, además de aplicar descuentos.

### 🤔 Decisiones tomadas por el equipo

- Se eligió **clase abstracta** en vez de interfaz para `Producto` porque todos los tipos comparten estado (atributos), no solo comportamiento.
- Se usó **`HashSet<String>`** con los códigos (en vez de validar recorriendo la lista) para aprovechar la búsqueda en tiempo O(1) y reforzar el uso de colecciones del temario.
- El descuento se modeló como **interfaz** (`Descontable`) porque es un comportamiento que podría aplicarse a otros tipos de objetos en el futuro sin obligarlos a heredar de `Producto`.
- Se aprovechó `instanceof` con _pattern matching_ (Java 16+) en el menú para verificar si un producto es `Descontable` antes de aplicar el descuento.

## 📂 Estructura del proyecto

```
src/main/java/com/academic/
├── Main.java
├── modelo/
│   ├── Producto.java          (clase abstracta)
│   ├── Descontable.java       (interfaz)
│   ├── ProductoFisico.java    (hereda de Producto)
│   └── ProductoDigital.java   (hereda de Producto)
└── gestion/
    └── GestorProductos.java   (ArrayList + HashSet, búsquedas y ordenamientos)
```

## ▶️ Instrucciones de ejecución

### Requisitos previos

- Java 17 o superior instalado
- Maven instalado (o usar el wrapper del IDE, ej. IntelliJ)

### Clonar el repositorio

```bash
git clone https://github.com/miguel8arivera/programacion-orientada-objetos-pa4.git
cd programacion-orientada-objetos-pa4
```

### Compilar y ejecutar con Maven

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.academic.Main"
```

### O ejecutar directamente desde el IDE

1. Abrir el proyecto en IntelliJ IDEA.
2. Ubicar la clase `Main.java` (`com.academic.Main`).
3. Click derecho → **Run 'Main.main()'**.

### Uso del menú

Al ejecutar, el sistema carga 4 productos de ejemplo y muestra un menú:

```
1. Registrar producto
2. Listar productos
3. Buscar producto por código
4. Buscar producto por nombre
5. Ordenar productos
6. Aplicar descuento a un producto
0. Salir
```

## 🎥 Video de sustentación

📺 **Enlace del video (YouTube, cámaras encendidas):** _[pegar aquí el enlace]_

En el video el equipo explica: cómo resolvió la evaluación, por qué llegó a esa solución y qué decisiones tomó durante el desarrollo.

## ✅ Checklist de entrega

- [ ] Repositorio GitHub actualizado con todos los commits del equipo
- [ ] README completo (este archivo)
- [ ] Video grabado y subido a YouTube con cámaras encendidas
- [ ] Enlace del video agregado en la sección de arriba
- [ ] Código probado y funcionando sin errores
