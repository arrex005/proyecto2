package alejandro.arres.demo.controller;

import alejandro.arres.demo.dto.cliente.ClienteCreateDto;
import alejandro.arres.demo.dto.cliente.ClienteResponseDto;
import alejandro.arres.demo.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponseDto> registrar(@Valid @RequestBody ClienteCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.registrar(dto));
    }
}
