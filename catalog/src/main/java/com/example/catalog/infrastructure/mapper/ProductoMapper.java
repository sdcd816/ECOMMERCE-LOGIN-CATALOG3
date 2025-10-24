package com.example.catalog.infrastructure.mapper;

import com.example.catalog.domain.model.Producto;
import com.example.catalog.infrastructure.driver_adapters.jpa_repository.producto.ProductoData;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto toProducto(ProductoData productoData) {
        return new Producto(
                productoData.getId(),
                productoData.getNombre(),
                productoData.getDescripcion(),
                productoData.getPrecio(),
                productoData.getStock(),
                productoData.getUrl_img()
        );
    }

    public ProductoData toProductoData(Producto producto) {
        return new ProductoData(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getUrl_img()
        );
    }
}
