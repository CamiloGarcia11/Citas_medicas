package co.edu.ufps.citas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CrearCitaRequest(
		@NotNull Long medicoId,
		@NotBlank String documentoPaciente
) {
}
