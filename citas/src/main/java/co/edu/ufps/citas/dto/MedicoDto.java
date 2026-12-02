package co.edu.ufps.citas.dto;

public record MedicoDto(
		Long id,
		String nombre,
		String especialidad,
		Integer cuposDisponibles
) {
}
