package com.example.examenu4_1.entidades;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Partido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fecha;
    private double apuesta;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    @ManyToOne
    private Jugador jugador;

    public enum EstadoPartida { CREADA, EN_JUEGO, FINALIZADA }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public double getApuesta() { return apuesta; }
    public void setApuesta(double apuesta) { this.apuesta = apuesta; }
    public EstadoPartida getEstado() { return estado; }
    public void setEstado(EstadoPartida estado) { this.estado = estado; }
    public Jugador getJugador() { return jugador; }
    public void setJugador(Jugador jugador) { this.jugador = jugador; }
}