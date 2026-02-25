package alejandro.arres.demo.service;

import alejandro.arres.demo.dto.reserva.FacturaResponseDto;
import alejandro.arres.demo.dto.reserva.ReservaCreateDto;
import alejandro.arres.demo.dto.reserva.ReservaResponseDto;
import alejandro.arres.demo.entity.*;
import alejandro.arres.demo.exception.BadRequestException;
import alejandro.arres.demo.exception.NotFoundException;
import alejandro.arres.demo.exception.OperationNotAllowedException;
import alejandro.arres.demo.repository.ClienteRepository;
import alejandro.arres.demo.repository.HabitacionRepository;
import alejandro.arres.demo.repository.ReservaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final ReservaRepository reservaRepo;
    private final ClienteRepository clienteRepo;
    private final HabitacionRepository habitacionRepo;

    public ReservaResponseDto crearReserva(ReservaCreateDto dto) {
        if (!dto.fechaSalida().isAfter(dto.fechaEntrada())) {
            throw new BadRequestException("fechaSalida debe ser posterior a fechaEntrada");
        }

        Cliente cliente = clienteRepo.findById(dto.clienteId())
                .orElseThrow(() -> new NotFoundException("Cliente no existe: " + dto.clienteId()));

        Habitacion habitacion = habitacionRepo.findById(dto.habitacionId())
                .orElseThrow(() -> new NotFoundException("Habitación no existe: " + dto.habitacionId()));

        boolean disponible = habitacionRepo.findDisponibles(dto.fechaEntrada(), dto.fechaSalida())
                .stream().anyMatch(h -> h.getId().equals(habitacion.getId()));

        if (!disponible) {
            throw new OperationNotAllowedException("Habitación no disponible en esas fechas");
        }

        Reserva r = Reserva.builder()
                .cliente(cliente)
                .habitacion(habitacion)
                .fechaEntrada(dto.fechaEntrada())
                .fechaSalida(dto.fechaSalida())
                .estado(Reserva.Estado.ACTIVA)
                .build();

        r = reservaRepo.save(r);

        return new ReservaResponseDto(
                r.getId(),
                r.getCliente().getId(),
                r.getHabitacion().getId(),
                r.getFechaEntrada(),
                r.getFechaSalida(),
                r.getEstado().name()
        );
    }

    public ReservaResponseDto cancelarReserva(Long reservaId) {
        Reserva r = reservaRepo.findById(reservaId)
                .orElseThrow(() -> new NotFoundException("Reserva no existe: " + reservaId));

        if (r.getEstado() == Reserva.Estado.CANCELADA) {
            throw new OperationNotAllowedException("La reserva ya está cancelada");
        }

        r.setEstado(Reserva.Estado.CANCELADA);
        r = reservaRepo.save(r);

        return new ReservaResponseDto(
                r.getId(),
                r.getCliente().getId(),
                r.getHabitacion().getId(),
                r.getFechaEntrada(),
                r.getFechaSalida(),
                r.getEstado().name()
        );
    }

    public FacturaResponseDto generarFactura(Long reservaId) {
        Reserva r = reservaRepo.findById(reservaId)
                .orElseThrow(() -> new NotFoundException("Reserva no existe: " + reservaId));

        long noches = ChronoUnit.DAYS.between(r.getFechaEntrada(), r.getFechaSalida());
        if (noches < 0) noches = 0;

        double totalAlojamiento = noches * r.getHabitacion().getPrecioNoche();

        List<FacturaResponseDto.ItemFacturaDto> items = r.getServicios().stream().map(rs -> {
            double subtotal = rs.getCantidad() * rs.getServicio().getPrecio();
            return new FacturaResponseDto.ItemFacturaDto(
                    rs.getServicio().getNombre(),
                    rs.getCantidad(),
                    rs.getServicio().getPrecio(),
                    subtotal
            );
        }).toList();

        double totalServicios = items.stream().mapToDouble(FacturaResponseDto.ItemFacturaDto::subtotal).sum();
        double totalPagado = r.getPagos().stream().mapToDouble(Pago::getImporte).sum();
        double totalFactura = totalAlojamiento + totalServicios;
        double pendiente = totalFactura - totalPagado;

        return new FacturaResponseDto(
                r.getId(),
                r.getCliente().getNombre(),
                "Hab " + r.getHabitacion().getNumero() + " (" + r.getHabitacion().getTipo().name() + ")",
                r.getFechaEntrada(),
                r.getFechaSalida(),
                noches,
                totalAlojamiento,
                items,
                totalServicios,
                totalPagado,
                totalFactura,
                Math.max(pendiente, 0)
        );
    }
}