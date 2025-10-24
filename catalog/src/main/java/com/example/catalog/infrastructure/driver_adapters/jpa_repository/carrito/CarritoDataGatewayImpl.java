package com.example.catalog.infrastructure.driver_adapters.jpa_repository.carrito;

import com.example.catalog.domain.model.Carrito;
import com.example.catalog.domain.model.gateway.CarritoGateway;
import com.example.catalog.infrastructure.mapper.MapperCarrito;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CarritoDataGatewayImpl implements CarritoGateway {

    private final CarritoDataJpaRepository repository;
    private final MapperCarrito mapper;

    @Override
    public Carrito guardar(Carrito carrito) {
        var entity = mapper.toData(carrito);
        return mapper.toDomain(repository.save(entity));
    }

    @Override
    public Carrito buscarPorUsuarioId(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public void eliminarCarrito(Long carritoId) {
        repository.deleteById(carritoId);
    }
}
