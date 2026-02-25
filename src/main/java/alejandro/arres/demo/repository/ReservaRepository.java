package alejandro.arres.demo.repository;

import alejandro.arres.demo.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {}
