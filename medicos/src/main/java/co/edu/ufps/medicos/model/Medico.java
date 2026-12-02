package co.edu.ufps.medicos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Medico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Column(nullable = false)
	private String nombre;

	@NotBlank
	@Column(nullable = false)
	private String especialidad;

	@NotNull
	@Min(0)
	@Column(name = "cupos_disponibles", nullable = false)
	private Integer cuposDisponibles;

	public Medico() {
	}

	public Medico(String nombre, String especialidad, Integer cuposDisponibles) {
		this.nombre = nombre;
		this.especialidad = especialidad;
		this.cuposDisponibles = cuposDisponibles;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	public Integer getCuposDisponibles() {
		return cuposDisponibles;
	}

	public void setCuposDisponibles(Integer cuposDisponibles) {
		this.cuposDisponibles = cuposDisponibles;
	}
}
