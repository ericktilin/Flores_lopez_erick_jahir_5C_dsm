package com.example.examenu4_1.services;

import com.example.examenu4_1.entidades.*;
import com.example.examenu4_1.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class JuegoService {

    @Autowired
    private JugadorRepository jugadorRepo;

    @Autowired
    private PartidoRepository partidoRepo;

    @Autowired
    private TiroRepository tiroRepo;

    private final Random random = new Random();

    // 1. INICIAR PARTIDO
    public Partido iniciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorRepo.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (!jugador.isActivo()) throw new RuntimeException("El jugador no está activo");
        if (jugador.getSaldo() < apuesta) throw new RuntimeException("Saldo insuficiente");

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepo.save(jugador);

        Partido partido = new Partido();
        partido.setJugador(jugador);
        partido.setApuesta(apuesta);
        partido.setFecha(LocalDateTime.now());
        partido.setEstado(Partido.EstadoPartida.EN_JUEGO);

        return partidoRepo.save(partido);
    }

    // 2. HACER TIRO
    public Tiro realizarTiro(Long partidoId) {
        Partido partido = partidoRepo.findById(partidoId)
                .orElseThrow(() -> new RuntimeException("Partido no encontrado"));

        if (partido.getEstado() != Partido.EstadoPartida.EN_JUEGO) {
            throw new RuntimeException("El partido ya no está en juego");
        }

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        Tiro tiro = new Tiro();
        tiro.setPartida(partido);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partido.setEstado(Partido.EstadoPartida.FINALIZADA);
            Jugador j = partido.getJugador();
            j.setSaldo(j.getSaldo() + (partido.getApuesta() * 2));
            jugadorRepo.save(j);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partido.setEstado(Partido.EstadoPartida.FINALIZADA);
        }

        partidoRepo.save(partido);
        return tiroRepo.save(tiro);
    }

    // 3. FINALIZAR MANUAL
    public Partido finalizarManual(Long partidoId) {
        Partido p = partidoRepo.findById(partidoId)
                .orElseThrow(() -> new RuntimeException("No existe el partido"));
        p.setEstado(Partido.EstadoPartida.FINALIZADA);
        return partidoRepo.save(p);
    }

    // 4. RECARGAR SALDO
    public Jugador recargar(Long jugadorId, double monto) {
        Jugador j = jugadorRepo.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("No existe el jugador"));
        j.setSaldo(j.getSaldo() + monto);
        return jugadorRepo.save(j);
    }

    // 5. HISTORIAL
    public List<Partido> obtenerHistorial(Long jugadorId) {
        return partidoRepo.findByJugadorId(jugadorId); // Cambiado a O
    }
}