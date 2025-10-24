package com.example.catalog.application.config;

import com.example.catalog.domain.model.gateway.CarritoGateway;
import com.example.catalog.domain.model.gateway.ProductoGateway;
import com.example.catalog.domain.model.gateway.UsuarioGateway;
import com.example.catalog.domain.usecase.CarritoUseCase;
import com.example.catalog.domain.usecase.ProductoUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public ProductoUseCase productoUseCase(ProductoGateway productoGateway) {
        return new ProductoUseCase(productoGateway);
    }

    @Bean
    public CarritoUseCase carritoUseCase(CarritoGateway carritoGateway,
                                         ProductoUseCase productoUseCase,
                                         UsuarioGateway usuarioGateway) {
        return new CarritoUseCase(carritoGateway, productoUseCase, usuarioGateway);
    }
}
