package com.example.catalog.domain.usecase;

import com.example.catalog.domain.model.Producto;
import com.example.catalog.domain.model.gateway.ProductoGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class ProductoUseCase {

    private final ProductoGateway productoGateway;

    public Producto guardarProducto(Producto producto) {
        if (producto.getNombre() == null) {
            throw new NullPointerException("Nombre del producto nulo");
        }

        if (producto.getStock() < 0) {
            System.out.print("Ojooo");
        }

        return productoGateway.guardarProducto(producto);
    }

    public Producto buscarProductoPorId(Long id) {

        try {
            return productoGateway.buscarProductoPorId(id);
        } catch (Exception error) {
            System.out.println(error.getMessage());
            return new Producto();
        }
    }

    public Producto actualizarProducto(Producto producto) {

        if (producto.getId() == null) {
            throw new IllegalArgumentException("El id es obligatorio");
        }
        return productoGateway.actualizarProducto(producto);
    }

    public Producto eliminarProducto(Long id) {
        try {
            productoGateway.eliminarProducto(id);
        } catch (Exception error) {
            System.out.println(error.getMessage());
        }
        return null;
    }

//    public String carrito (String nombre, Integer stock, Double precio) {
//
//        if (nombre == null || nombre.isBlank()) {
//            throw new RuntimeException("Producto no puede ser nulo");
//        }
//
//        Producto producto = productoGateway.buscarProductoPorNombre(nombre);
//
//        if (producto == null) {
//            throw new RuntimeException("Producto no encontrado");
//        }
//
//        if (stock > producto.getStock()) {
//            return "No hay stock";
//        }
//
//        double totalCompra = producto.getPrecio() * stock;
//
//        if (precio < totalCompra) {
//            return "Saldo insuficiente. Necesita " + totalCompra + " pesos para comprar " + stock + " " +nombre;
//        }
//
//        double saldoRestante = precio - totalCompra;
//        return "Producto almacenado. Le sobran: " + saldoRestante + " pesos.";
//
//    }


    public List<Producto> obtenerProductos(int page, int size) {
        return productoGateway.obtenerProductos(page, size);
    }



}
