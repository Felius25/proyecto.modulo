/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.proyecto.modulo.main;

/**
 *
 * @author ADMINCDM
 */
import com.proyecto.modulo.dao.ProductoDao;
import com.proyecto.modulo.model.Producto;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        ProductoDao productoDao = new ProductoDao();

        Producto nuevoProducto = new Producto("Elden Ring", "Acción RPG", 180000.00, 15);
        if (productoDao.registrarProducto(nuevoProducto)) {
            System.out.println("Registro exitoso.");
        }

        System.out.println("\n--- Lista actual de productos ---");
        List<Producto> productos = productoDao.listarProductos();
        for (Producto p : productos) {
            System.out.println(p);
        }

        if (!productos.isEmpty()) {
            Producto productoEditar = productos.get(0);
            productoEditar.setPrecio(165000.00);
            productoEditar.setStock(12);
            if (productoDao.actualizarProducto(productoEditar)) {
                System.out.println("\nActualización exitosa para ID: " + productoEditar.getIdProducto());
            }
        }
    }
}
