package br.com.infnet.at.utils;

import br.com.infnet.at.models.Medico;
import br.com.infnet.at.models.Paciente;
import br.com.infnet.at.repositories.MedicoRepository;
import br.com.infnet.at.repositories.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public DataLoader(MedicoRepository medicoRepository,
                      PacienteRepository pacienteRepository) {
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Override
    public void run(String... args) {

        if (medicoRepository.count() == 0) {

            Medico cardiologista = new Medico();
            cardiologista.setNome("Dr. Carlos");
            cardiologista.setEspecialidade("Cardiologista");

            Medico ortopedista = new Medico();
            ortopedista.setNome("Dr. Pedro");
            ortopedista.setEspecialidade("Ortopedista");

            medicoRepository.save(cardiologista);
            medicoRepository.save(ortopedista);
        }

        if (pacienteRepository.count() == 0) {

            Paciente joao = new Paciente();
            joao.setNome("João Silva");

            Paciente maria = new Paciente();
            maria.setNome("Maria Oliveira");

            pacienteRepository.save(joao);
            pacienteRepository.save(maria);
        }
    }
}
