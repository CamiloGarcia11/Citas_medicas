package co.edu.ufps.citas.client;

import co.edu.ufps.citas.dto.MedicoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MedicoClient {

	private final RestClient restClient;

	public MedicoClient(@Value("${medicos.url}") String medicosUrl) {
		this.restClient = RestClient.builder()
				.baseUrl(medicosUrl)
				.build();
	}

	public MedicoDto obtenerMedico(Long medicoId) {
		return restClient.get()
				.uri("/medicos/{id}", medicoId)
				.retrieve()
				.body(MedicoDto.class);
	}
}
