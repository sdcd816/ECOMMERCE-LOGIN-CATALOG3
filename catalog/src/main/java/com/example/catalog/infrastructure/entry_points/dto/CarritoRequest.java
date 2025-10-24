package com.example.catalog.infrastructure.entry_points.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarritoRequest {

    private String nombre;
    private Integer stock;
    private Double precio;
}
