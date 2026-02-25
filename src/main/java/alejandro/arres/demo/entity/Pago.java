package alejandro.arres.demo.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pago {

    public enum Metodo { TARJETA, EFECTIVO, TRANSFERENCIA }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Reserva reserva;

    @Column(nullable = false)
    private Double importe;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Metodo metodo;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();
}