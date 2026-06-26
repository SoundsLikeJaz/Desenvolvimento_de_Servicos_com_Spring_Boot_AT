package br.com.infnet.at.services;

import br.com.infnet.at.models.Consulta;
import br.com.infnet.at.repositories.ConsultaRepository;
import org.springframework.stereotype.Service;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public Consulta salvar(Consulta consulta) {
        return this.consultaRepository.save(consulta);
    }
}
