package com.example.catalog.infrastructure.entry_points;


import com.example.catalog.domain.model.Producto;
import com.example.catalog.domain.usecase.ProductoUseCase;
import com.example.catalog.infrastructure.driver_adapters.jpa_repository.producto.ProductoData;
import com.example.catalog.infrastructure.mapper.ProductoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ecommerce/producto")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoMapper productoMapper;
    private final ProductoUseCase productoUseCase;

    @PostMapping("/save")
    public ResponseEntity<Producto> saveProducto(@Valid @RequestBody ProductoData productoData) {

        Producto productoConvertido = productoMapper.toProducto(productoData);
        Producto producto = productoUseCase.guardarProducto(productoConvertido);

        if (producto.getId() != null) {
            return new ResponseEntity<>(producto, HttpStatus.OK);
        }
        return new ResponseEntity<>(producto, HttpStatus.NOT_FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> findByIdProductos(@PathVariable Long id) {

        Producto producto = productoUseCase.buscarProductoPorId(id);

        if (producto.getId() != null) {
            return new ResponseEntity<>(producto, HttpStatus.OK); //200//
        }

        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update")
    public ResponseEntity<Producto> actualizarProducto(@RequestBody ProductoData productoData) {
        try {
            Producto producto = productoMapper.toProducto(productoData);
            Producto productoValidadoActualizado = productoUseCase.actualizarProducto(producto);
            return new ResponseEntity<>(productoValidadoActualizado, HttpStatus.OK);

        } catch (Exception error) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductoById(@PathVariable Long id) {
        try {
            productoUseCase.eliminarProducto(id);
            return new ResponseEntity<>("Producto Eliminado correctamente", HttpStatus.OK);
        } catch (Exception error) {
            return new ResponseEntity<>("Hubo un error", HttpStatus.NOT_FOUND);
        }
    }

//    @PostMapping("/carrito")
//    public ResponseEntity<String> carrito(@RequestBody CarritoRequest request) {
//        try {
//            String result = productoUseCase.carrito(
//                    request.getNombre(),
//                    request.getStock(),
//                    request.getPrecio()
//            );
//            return ResponseEntity.ok(result);
//
//        } catch (RuntimeException e) {
//            // Errores de negocio
//            if (e.getMessage().equals("Producto no puede ser nulo") ||
//                    e.getMessage().equals("Producto no encontrado")) {
//                return ResponseEntity.ok(e.getMessage());
//            }
//
//            // Errores inesperados
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Error interno: " + e.getMessage());
//        }
//    }

    @GetMapping("/productos")
    public ResponseEntity<List<Producto>> obtenerUsuarios(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        List<Producto> productos = productoUseCase.obtenerProductos(page, size);
        return ResponseEntity.ok(productos);
    }


}
