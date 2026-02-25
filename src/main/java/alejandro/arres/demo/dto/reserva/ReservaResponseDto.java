package alejandro.arres.demo.dto.reserva;

import java.time.LocalDate;

public record ReservaResponseDto(
        Long id,
        Long clienteId,
        Long habitacionId,
        LocalDate fechaEntrada,
        LocalDate fechaSalida,
        String estado
) {}