package br.com.infnet.at.services;

import br.com.infnet.at.models.Paciente;
import br.com.infnet.at.repositories.PacienteRepository;
import br.com.infnet.at.utils.ApiExceptions;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public Paciente save(Paciente paciente) {
        return this.pacienteRepository.save(paciente);
    }

    public List<Paciente> findAll() {
        return this.pacienteRepository.findAll();
    }

    public Paciente findById(Long id) {
        return this.pacienteRepository.findById(id)
                .orElseThrow(ApiExceptions::notFound);
    }

    public void delete(Long id) {
        this.pacienteRepository.deleteById(id);
    }
}
