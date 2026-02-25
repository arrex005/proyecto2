package alejandro.arres.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ReservaServicio {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Reserva reserva;

    @ManyToOne(optional = false)
    private Servicio servicio;

    @Column(nullable = false)
    private Integer cantidad;
}