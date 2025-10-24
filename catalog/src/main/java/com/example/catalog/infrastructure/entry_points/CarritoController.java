package com.example.catalog.infrastructure.entry_points;

import com.example.catalog.domain.exception.UsuarioNoEncontradoException;
import com.example.catalog.domain.model.Carrito;
import com.example.catalog.domain.model.ItemCarrito;
import com.example.catalog.domain.usecase.CarritoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ecommerce/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoUseCase carritoUseCase;

    @PostMapping("/agregar")
    public ResponseEntity<Carrito> agregarItem(@RequestParam Long usuarioId, @RequestBody ItemCarrito item) {
        try {
            return ResponseEntity.ok(carritoUseCase.agregarProductoAlCarrito(usuarioId, item));
        }catch (UsuarioNoEncontradoException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<Carrito> verCarrito(@RequestParam Long usuarioId) {
        return ResponseEntity.ok(carritoUseCase.verCarrito(usuarioId));
    }

    @DeleteMapping("/vaciar")
    public ResponseEntity<String> vaciar(@RequestParam Long carritoId) {
        carritoUseCase.vaciarCarrito(carritoId);
        return ResponseEntity.ok("Carrito vaciado correctamente");
    }

    @DeleteMapping("/eliminar/{productoId}")
    public ResponseEntity<Carrito> eliminarItemDelCarrito(
            @RequestParam Long usuarioId,
            @PathVariable Long productoId
    ) {
        Carrito carritoActualizado = carritoUseCase.eliminarProductoDelCarrito(usuarioId, productoId);
        return ResponseEntity.ok(carritoActualizado);
    }
}
