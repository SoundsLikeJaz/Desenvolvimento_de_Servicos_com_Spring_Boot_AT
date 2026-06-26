package br.com.infnet.at.controllers;

import br.com.infnet.at.models.Medico;
import br.com.infnet.at.services.MedicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping("/")
    public ResponseEntity<Medico> cadastrarMedico(@RequestBody Medico medico) {
        return ResponseEntity.ok(this.medicoService.save(medico));
    }

    @GetMapping("/")
    public ResponseEntity<List<Medico>> listarMedicos() {
        return ResponseEntity.ok(this.medicoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> buscarMedico(@PathVariable Long id) {
        return ResponseEntity.ok(this.medicoService.findById(id));
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<Medico>> listarRankingMedicos() {
        return ResponseEntity.ok(this.medicoService.ranking());
    }
}
