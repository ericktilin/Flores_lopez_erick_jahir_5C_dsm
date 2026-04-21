package com.example.examenu4_1.repositories;
import com.example.examenu4_1.entidades.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface PartidoRepository extends JpaRepository<Partido, Long> {

    List<Partido> findByJugadorId(Long jugadorId);
}