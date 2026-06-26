package br.com.infnet.at.repositories;

import br.com.infnet.at.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
    @Query("""
       SELECT m
       FROM Medico m
       LEFT JOIN Consulta c ON c.medico = m
       GROUP BY m
       ORDER BY COUNT(c) DESC
       """)
    List<Medico> findMedicosOrdenadosPorQuantidadeConsultas();
}
