package co.edu.ufps.citas.controller;

import co.edu.ufps.citas.client.MedicoClient;
import co.edu.ufps.citas.dto.CrearCitaRequest;
import co.edu.ufps.citas.dto.MedicoDto;
import co.edu.ufps.citas.model.Cita;
import co.edu.ufps.citas.repository.CitaRepository;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

@RestController
@RequestMapping("/citas")
public class CitaController {

	private final CitaRepository citaRepository;
	private final MedicoClient medicoClient;

	public CitaController(CitaRepository citaRepository, MedicoClient medicoClient) {
		this.citaRepository = citaRepository;
		this.medicoClient = medicoClient;
	}

	@GetMapping
	public List<Cita> listarTodas() {
		return citaRepository.findAll();
	}

	@PostMapping
	public ResponseEntity<Cita> crear(@Valid @RequestBody CrearCitaRequest request) {
		MedicoDto medico;
		try {
			medico = medicoClient.obtenerMedico(request.medicoId());
		} catch (HttpClientErrorException.NotFound ex) {
			return ResponseEntity.badRequest().build();
		} catch (RestClientException ex) {
			return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
		}

		if (medico == null) {
			return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
		}
		if (medico.cuposDisponibles() == null || medico.cuposDisponibles() <= 0) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}

		LocalDate hoy = LocalDate.now();
		Cita cita = new Cita(
				request.medicoId(),
				medico.nombre(),
				request.documentoPaciente(),
				hoy,
				hoy.plusDays(1),
				"AGENDADA"
		);
		Cita guardada = citaRepository.save(cita);
		return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
	}
}
