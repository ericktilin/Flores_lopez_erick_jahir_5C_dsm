package com.example.examenu4_1.controllers;


import com.example.examenu4_1.dtos.*;
import com.example.examenu4_1.entidades.*;
import com.example.examenu4_1.services.JuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/juego")
public class JuegoController {

    @Autowired
    private JuegoService juegoService;

    // 1. Inicia la  partida
    @PostMapping("/iniciar")
    public Partido iniciar(@RequestBody PartidoDTO dto) {
        return juegoService.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    // 2. realizamos tiro
    @PostMapping("/tirar/{partidaId}")
    public Tiro tirar(@PathVariable Long partidaId) {
        return juegoService.realizarTiro(partidaId);
    }

    // 3. Finaliza
    @PutMapping("/finalizar/{partidaId}")
    public Partido finalizar(@PathVariable Long partidaId) {
        return juegoService.finalizarManual(partidaId);
    }

    // 4. Recargar saldo
    @PostMapping("/recargar")
    public Jugador recargar(@RequestBody RecargaDTO dto) {
        return juegoService.recargar(dto.getJugadorId(), dto.getMonto());
    }

    // 5. Historial
    @GetMapping("/historial/{jugadorId}")
    public List<Partido> historial(@PathVariable Long jugadorId) {
        return juegoService.obtenerHistorial(jugadorId);
    }
}
