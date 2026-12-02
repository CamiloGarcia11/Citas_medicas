package co.edu.ufps.citas.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Cita {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private Long medicoId;

	@Column(nullable = false)
	private String nombreMedico;

	@Column(nullable = false)
	private String documentoPaciente;

	@Column(nullable = false)
	private LocalDate fechaRegistro;

	@Column(nullable = false)
	private LocalDate fechaCita;

	@Column(nullable = false)
	private String estado;

	public Cita() {
	}

	public Cita(
			Long medicoId,
			String nombreMedico,
			String documentoPaciente,
			LocalDate fechaRegistro,
			LocalDate fechaCita,
			String estado) {
		this.medicoId = medicoId;
		this.nombreMedico = nombreMedico;
		this.documentoPaciente = documentoPaciente;
		this.fechaRegistro = fechaRegistro;
		this.fechaCita = fechaCita;
		this.estado = estado;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getMedicoId() {
		return medicoId;
	}

	public void setMedicoId(Long medicoId) {
		this.medicoId = medicoId;
	}

	public String getNombreMedico() {
		return nombreMedico;
	}

	public void setNombreMedico(String nombreMedico) {
		this.nombreMedico = nombreMedico;
	}

	public String getDocumentoPaciente() {
		return documentoPaciente;
	}

	public void setDocumentoPaciente(String documentoPaciente) {
		this.documentoPaciente = documentoPaciente;
	}

	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public LocalDate getFechaCita() {
		return fechaCita;
	}

	public void setFechaCita(LocalDate fechaCita) {
		this.fechaCita = fechaCita;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
}
