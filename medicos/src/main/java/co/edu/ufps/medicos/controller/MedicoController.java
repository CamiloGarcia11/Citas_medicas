package co.edu.ufps.medicos.controller;

import co.edu.ufps.medicos.model.Medico;
import co.edu.ufps.medicos.repository.MedicoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

	private final MedicoRepository medicoRepository;

	public MedicoController(MedicoRepository medicoRepository) {
		this.medicoRepository = medicoRepository;
	}

	@GetMapping
	public List<Medico> listarTodos() {
		return medicoRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Medico> obtenerPorId(@PathVariable Long id) {
		return medicoRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Medico> crear(@Valid @RequestBody Medico medico) {
		Medico guardado = medicoRepository.save(medico);
		return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
	}
}
