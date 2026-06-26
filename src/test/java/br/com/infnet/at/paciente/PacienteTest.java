package br.com.infnet.at.paciente;

import br.com.infnet.at.models.Paciente;
import br.com.infnet.at.repositories.PacienteRepository;
import br.com.infnet.at.services.PacienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PacienteTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void deveCadastrarPaciente() {

        Paciente paciente = new Paciente();
        paciente.setNome("João");

        when(pacienteRepository.save(paciente))
                .thenReturn(paciente);

        Paciente resultado = pacienteService.save(paciente);

        assertEquals("João", resultado.getNome());

        verify(pacienteRepository).save(paciente);
    }

    @Test
    void deveBuscarPacientePorId() {

        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNome("João");

        when(pacienteRepository.findById(1L))
                .thenReturn(Optional.of(paciente));

        Paciente resultado = pacienteService.findById(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("João", resultado.getNome());

        verify(pacienteRepository).findById(1L);
    }

    @Test
    void deveExcluirPaciente() {

        pacienteService.delete(1L);

        verify(pacienteRepository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoPacienteNaoExiste() {

        when(pacienteRepository.findById(1L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception =
            assertThrows(
                    ResponseStatusException.class,
                    () -> pacienteService.findById(1L)
            );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
