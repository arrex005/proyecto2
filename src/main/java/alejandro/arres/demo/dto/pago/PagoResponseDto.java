package alejandro.arres.demo.dto.pago;

import java.time.LocalDateTime;

public record PagoResponseDto(
        Long id,
        Long reservaId,
        Double importe,
        String metodo,
        LocalDateTime fecha
) {}