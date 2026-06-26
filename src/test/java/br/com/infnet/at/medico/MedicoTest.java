package br.com.infnet.at.medico;

import br.com.infnet.at.models.Medico;
import br.com.infnet.at.repositories.MedicoRepository;
import br.com.infnet.at.services.MedicoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MedicoTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    void deveCadastrarMedico() {

        Medico medico = new Medico();
        medico.setNome("Carlos");

        when(medicoRepository.save(medico))
                .thenReturn(medico);

        Medico resultado = medicoService.save(medico);

        assertEquals("Carlos", resultado.getNome());

        verify(medicoRepository).save(medico);
    }
}
