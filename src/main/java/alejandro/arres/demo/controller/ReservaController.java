package alejandro.arres.demo.controller;

import alejandro.arres.demo.dto.reserva.FacturaResponseDto;
import alejandro.arres.demo.dto.reserva.ReservaCreateDto;
import alejandro.arres.demo.dto.reserva.ReservaResponseDto;
import alejandro.arres.demo.service.ReservaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
public class ReservaController {

    private final ReservaService reservaService;

    @PostMapping
    public ResponseEntity<ReservaResponseDto> crear(@Valid @RequestBody ReservaCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservaService.crearReserva(dto));
    }

    @PutMapping("/{id}/cancelar")
    public ReservaResponseDto cancelar(@PathVariable Long id) {
        return reservaService.cancelarReserva(id);
    }

    @GetMapping("/{id}/factura")
    public FacturaResponseDto factura(@PathVariable Long id) {
        return reservaService.generarFactura(id);
    }
}
