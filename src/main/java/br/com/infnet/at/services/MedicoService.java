package br.com.infnet.at.services;

import br.com.infnet.at.models.Medico;
import br.com.infnet.at.repositories.MedicoRepository;
import br.com.infnet.at.utils.ApiExceptions;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public Medico save(Medico medico) {
        return this.medicoRepository.save(medico);
    }

    public List<Medico> findAll() {
        return this.medicoRepository.findAll();
    }

    public Medico findById(Long id) {
        return this.medicoRepository.findById(id)
                .orElseThrow(ApiExceptions::notFound);
    }

    public List<Medico> ranking() {
        return this.medicoRepository.findMedicosOrdenadosPorQuantidadeConsultas();
    }
}
