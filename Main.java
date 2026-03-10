package com.example;

public class Main {
    
    public static void main(String[] args) {

        // Crear dos objetos Producto
        Product producto1 = new Product("teclado", "SKU001", 25000.0, 10);
        Product producto2 = new Product("Mouse", "SKU002", 15000.0, 10);

        // Modificar un atributo de cada objeto usando setters
        producto1.setPrice(23000.0);  // cambiar precio
        producto2.setStock(20);       // cambiar stock

        // Mostrar en consola dos atributos de cada objeto usando getters
        System.out.println("Producto 1:");
        System.out.println("Nombre: " + producto1.getName());
        System.out.println("Precio: " + producto1.getPrice());

        System.out.println("\nProducto 2:");
        System.out.println("Nombre: " + producto2.getName());
        System.out.println("Stock: " + producto2.getStock());
    }
}
    
