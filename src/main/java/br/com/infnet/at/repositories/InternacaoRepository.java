package br.com.infnet.at.repositories;

import br.com.infnet.at.models.Internacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternacaoRepository extends JpaRepository<Internacao, Integer> {
}
