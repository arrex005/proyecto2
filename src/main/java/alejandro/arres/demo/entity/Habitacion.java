package alejandro.arres.demo.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Habitacion {

    public enum Tipo { SIMPLE, DOBLE, SUITE }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Tipo tipo;

    @Column(nullable = false)
    private Double precioNoche;

    @Column(nullable = false)
    private boolean activa = true;

    @ManyToOne(optional = false)
    private Hotel hotel;
}
