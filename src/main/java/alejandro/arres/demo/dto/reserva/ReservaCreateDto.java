package alejandro.arres.demo.dto.reserva;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ReservaCreateDto(
        @NotNull(message = "clienteId es obligatorio") Long clienteId,
        @NotNull(message = "habitacionId es obligatorio") Long habitacionId,
        @NotNull(message = "fechaEntrada es obligatoria") LocalDate fechaEntrada,
        @NotNull(message = "fechaSalida es obligatoria") LocalDate fechaSalida
) {}