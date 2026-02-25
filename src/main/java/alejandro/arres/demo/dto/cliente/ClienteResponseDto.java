package alejandro.arres.demo.dto.cliente;

public record ClienteResponseDto(
        Long id, String nombre, String email, String telefono
) {}