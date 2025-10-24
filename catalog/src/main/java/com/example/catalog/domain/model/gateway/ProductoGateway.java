package com.example.catalog.domain.model.gateway;

import com.example.catalog.domain.model.Producto;

import java.util.List;

public interface ProductoGateway {

    Producto guardarProducto(Producto producto);
    Producto buscarProductoPorId (Long id);
    Producto actualizarProducto(Producto producto);
    void eliminarProducto (Long id);
    Producto buscarProductoPorNombre (String nombre);
    List<Producto> obtenerProductos(int page, int size);




}
