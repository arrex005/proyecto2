package alejandro.arres.demo.service;

import alejandro.arres.demo.dto.pago.PagoCreateDto;
import alejandro.arres.demo.dto.pago.PagoResponseDto;
import alejandro.arres.demo.entity.Pago;
import alejandro.arres.demo.entity.Reserva;
import alejandro.arres.demo.exception.BadRequestException;
import alejandro.arres.demo.exception.NotFoundException;
import alejandro.arres.demo.exception.OperationNotAllowedException;
import alejandro.arres.demo.repository.PagoRepository;
import alejandro.arres.demo.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepo;
    private final ReservaRepository reservaRepo;

    public PagoResponseDto registrarPago(PagoCreateDto dto) {
        Reserva r = reservaRepo.findById(dto.reservaId())
                .orElseThrow(() -> new NotFoundException("Reserva no existe: " + dto.reservaId()));

        if (r.getEstado() == Reserva.Estado.CANCELADA) {
            throw new OperationNotAllowedException("No se puede pagar una reserva cancelada");
        }

        Pago.Metodo metodo;
        try {
            metodo = Pago.Metodo.valueOf(dto.metodo().toUpperCase());
        } catch (Exception e) {
            throw new BadRequestException("Método inválido. Usa: TARJETA, EFECTIVO o TRANSFERENCIA");
        }

        Pago p = Pago.builder()
                .reserva(r)
                .importe(dto.importe())
                .metodo(metodo)
                .build();

        p = pagoRepo.save(p);

        return new PagoResponseDto(p.getId(), r.getId(), p.getImporte(), p.getMetodo().name(), p.getFecha());
    }
}