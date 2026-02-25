package alejandro.arres.demo.repository;

import alejandro.arres.demo.entity.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {

    @Query("""
    select h from Habitacion h
    where h.activa = true
    and h.id not in (
      select r.habitacion.id from Reserva r
      where r.estado = alejandro.arres.demo.entity.Reserva.Estado.ACTIVA
      and (r.fechaEntrada < :salida and r.fechaSalida > :entrada)
    )
  """)
    List<Habitacion> findDisponibles(@Param("entrada") LocalDate entrada,
                                     @Param("salida") LocalDate salida);
}
