package alejandro.arres.demo.dto.habitacion;

public record HabitacionResponseDto(
        Long id,
        String numero,
        String tipo,
        Double precioNoche,
        boolean activa,
        Long hotelId
) {}