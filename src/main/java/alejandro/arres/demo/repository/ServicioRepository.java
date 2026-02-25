package alejandro.arres.demo.repository;

import alejandro.arres.demo.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicioRepository extends JpaRepository<Servicio, Long> {}