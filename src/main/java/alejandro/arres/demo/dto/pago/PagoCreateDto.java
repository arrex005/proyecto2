package alejandro.arres.demo.dto.pago;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PagoCreateDto(
        @NotNull(message = "reservaId es obligatorio") Long reservaId,
        @NotNull(message = "importe es obligatorio") @Positive(message = "importe debe ser > 0") Double importe,
        @NotBlank(message = "metodo es obligatorio") String metodo
) {}
