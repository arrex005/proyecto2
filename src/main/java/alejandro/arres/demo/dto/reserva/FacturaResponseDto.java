package alejandro.arres.demo.dto.reserva;

import java.time.LocalDate;
import java.util.List;

public record FacturaResponseDto(
        Long reservaId,
        String cliente,
        String habitacion,
        LocalDate entrada,
        LocalDate salida,
        long noches,
        double totalAlojamiento,
        List<ItemFacturaDto> servicios,
        double totalServicios,
        double totalPagado,
        double totalFactura,
        double pendiente
) {
    public record ItemFacturaDto(
            String nombre,
            int cantidad,
            double precioUnitario,
            double subtotal
    ) {}
}