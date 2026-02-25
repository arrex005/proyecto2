package alejandro.arres.demo.dto.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClienteCreateDto(
        @NotBlank(message = "nombre es obligatorio") String nombre,
        @Email(message = "email inválido") @NotBlank(message = "email es obligatorio") String email,
        @Size(min = 6, max = 20, message = "telefono debe tener entre 6 y 20 caracteres") String telefono
) {}