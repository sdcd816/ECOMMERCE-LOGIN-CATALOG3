package com.example.catalog.domain.usecase;

import com.example.catalog.domain.exception.UsuarioNoEncontradoException;
import com.example.catalog.domain.model.Carrito;
import com.example.catalog.domain.model.ItemCarrito;
import com.example.catalog.domain.model.Producto;
import com.example.catalog.domain.model.gateway.CarritoGateway;
import com.example.catalog.domain.model.gateway.UsuarioGateway;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CarritoUseCase {

    private final CarritoGateway carritoGateway;
    private final ProductoUseCase productoUseCase;
    private final UsuarioGateway usuarioGateway;


    public Carrito agregarProductoAlCarrito(Long usuarioId, ItemCarrito itemCarrito) {

        if (!usuarioGateway.usuarioExiste(usuarioId)) {
            throw new UsuarioNoEncontradoException("Usuario no encontrado con ID: " + usuarioId);
        }

        Producto producto = productoUseCase.buscarProductoPorId(itemCarrito.getProductoId());

        itemCarrito.setNombreProducto(producto.getNombre());
        itemCarrito.setPrecioUnitario(producto.getPrecio());
        itemCarrito.setSubtotal(producto.getPrecio() * itemCarrito.getCantidad());

        Carrito carrito = carritoGateway.buscarPorUsuarioId(usuarioId);


        if (carrito == null) {
            carrito = new Carrito();
            carrito.setUsuarioId(usuarioId);
            carrito.setItems(new ArrayList<>());
        }

        Optional<ItemCarrito> existente = carrito.getItems()
                .stream()
                .filter(itemCarrito1 -> itemCarrito1.getProductoId().equals(itemCarrito.getProductoId()))
                .findFirst();

        if (existente.isPresent()) {
            ItemCarrito itemExistente = existente.get();
            itemExistente.setCantidad(itemExistente.getCantidad() + itemCarrito.getCantidad());
            itemExistente.setSubtotal(itemExistente.getPrecioUnitario() * itemExistente.getCantidad());
        } else {
            carrito.getItems().add(itemCarrito);
        }

        double total = carrito.getItems().stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();

        carrito.setPrecioTotal(total);

        return carritoGateway.guardar(carrito);
    }

    public Carrito verCarrito(Long usuarioId) {
        return carritoGateway.buscarPorUsuarioId(usuarioId);
    }

    public void vaciarCarrito(Long carritoId) {
        carritoGateway.eliminarCarrito(carritoId);
    }

    public Carrito eliminarProductoDelCarrito(Long usuarioId, Long productoId) {
        Carrito carrito = carritoGateway.buscarPorUsuarioId(usuarioId);

        if (carrito == null) {
            throw new RuntimeException("Carrito no encontrado para el usuario ID: " + usuarioId);
        }

        List<ItemCarrito> itemsFiltrados = carrito.getItems()
                .stream()
                .filter(item -> !item.getProductoId().equals(productoId))
                .collect(Collectors.toList());

        carrito.setItems(itemsFiltrados);

        double total = itemsFiltrados.stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();

        carrito.setPrecioTotal(total);

        return carritoGateway.guardar(carrito);
    }
}
