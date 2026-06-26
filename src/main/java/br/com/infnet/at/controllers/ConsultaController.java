package br.com.infnet.at.controllers;

import br.com.infnet.at.models.Consulta;
import br.com.infnet.at.services.ConsultaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consulta")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PutMapping("/")
    public ResponseEntity<Consulta> salvarConsulta(@RequestBody Consulta consulta) {
        return ResponseEntity.ok(this.consultaService.salvar(consulta));
    }
}
