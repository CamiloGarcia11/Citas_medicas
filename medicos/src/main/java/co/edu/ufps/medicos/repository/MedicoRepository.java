package co.edu.ufps.medicos.repository;

import co.edu.ufps.medicos.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
}
