package com.example.catalog.domain.model.gateway;

import com.example.catalog.domain.model.Carrito;

public interface CarritoGateway {

    Carrito guardar(Carrito carrito);
    Carrito buscarPorUsuarioId(Long usuarioId);
    void eliminarCarrito(Long carritoId);
}
