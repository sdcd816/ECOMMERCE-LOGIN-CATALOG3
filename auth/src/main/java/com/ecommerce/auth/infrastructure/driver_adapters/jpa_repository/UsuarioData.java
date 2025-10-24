package com.ecommerce.auth.infrastructure.driver_adapters.jpa_repository;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuarios")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioData {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

//    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @Column(length = 20, nullable = false)
//    @Email(message = "El correo no es válido")
    private String email;

//    @NotBlank(message = "La contraseña no puede estar vacía")
//    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;

    private String role;
    private Integer edad;

}
