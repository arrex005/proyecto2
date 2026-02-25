package alejandro.arres.demo.controller;

import alejandro.arres.demo.dto.pago.PagoCreateDto;
import alejandro.arres.demo.dto.pago.PagoResponseDto;
import alejandro.arres.demo.service.PagoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {

    private final PagoService pagoService;

    @PostMapping
    public ResponseEntity<PagoResponseDto> registrar(@Valid @RequestBody PagoCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.registrarPago(dto));
    }
}
