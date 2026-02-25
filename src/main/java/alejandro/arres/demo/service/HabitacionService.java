package alejandro.arres.demo.service;

import alejandro.arres.demo.dto.habitacion.HabitacionResponseDto;
import alejandro.arres.demo.repository.HabitacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitacionService {

    private final HabitacionRepository habitacionRepo;

    public List<HabitacionResponseDto> consultarDisponibles(LocalDate entrada, LocalDate salida) {
        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("entrada y salida son obligatorias");
        }
        return habitacionRepo.findDisponibles(entrada, salida).stream()
                .map(h -> new HabitacionResponseDto(
                        h.getId(),
                        h.getNumero(),
                        h.getTipo().name(),
                        h.getPrecioNoche(),
                        h.isActiva(),
                        h.getHotel().getId()
                ))
                .toList();
    }
}