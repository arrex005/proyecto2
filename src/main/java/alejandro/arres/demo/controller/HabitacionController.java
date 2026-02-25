package alejandro.arres.demo.controller;

import alejandro.arres.demo.dto.habitacion.HabitacionResponseDto;
import alejandro.arres.demo.service.HabitacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
@RequiredArgsConstructor
public class HabitacionController {

    private final HabitacionService habitacionService;

    // Ej: /api/habitaciones/disponibles?entrada=2026-03-01&salida=2026-03-05
    @GetMapping("/disponibles")
    public List<HabitacionResponseDto> disponibles(@RequestParam LocalDate entrada,
                                                   @RequestParam LocalDate salida) {
        return habitacionService.consultarDisponibles(entrada, salida);
    }
}