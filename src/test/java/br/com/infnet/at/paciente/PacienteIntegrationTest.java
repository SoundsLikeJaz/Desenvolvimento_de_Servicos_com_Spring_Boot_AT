package br.com.infnet.at.paciente;

import br.com.infnet.at.models.Paciente;
import br.com.infnet.at.repositories.PacienteRepository;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PacienteIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Test
    void deveCadastrarPaciente() throws Exception {

        long quantidadeAntes = pacienteRepository.count();

        Paciente paciente = new Paciente();
        paciente.setNome("João Silva");
        paciente.setCpf("11111111111");
        paciente.setTelefone("21999999999");

        mockMvc.perform(post("/pacientes/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(paciente)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("João Silva"))
                .andExpect(jsonPath("$.cpf").value("11111111111"));

        assertEquals(quantidadeAntes + 1, pacienteRepository.count());
    }

    @Test
    void deveEncontrarPaciente() throws Exception {
        Paciente paciente = pacienteRepository.findById(1L).orElseThrow();

        mockMvc.perform(get("/pacientes/" + paciente.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(paciente.getId()))
                .andExpect(jsonPath("$.nome").value(paciente.getNome()))
                .andExpect(jsonPath("$.cpf").value(paciente.getCpf()));
    }

    @Test
    void deveListarPacientes() throws Exception {
        mockMvc.perform(get("/pacientes/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void deveExcluirPaciente() throws Exception {
        Paciente paciente = new Paciente();
        paciente.setNome("Fulano D'tal");
        paciente.setCpf("11111111111");
        paciente.setTelefone("21999999999");
        paciente.setDataNascimento(LocalDate.now());

        paciente = pacienteRepository.saveAndFlush(paciente);

        mockMvc.perform(delete("/pacientes/" + paciente.getId()))
                .andExpect(status().isNoContent());

        assertFalse(
                pacienteRepository.findById(paciente.getId()).isPresent()
        );
    }
}
