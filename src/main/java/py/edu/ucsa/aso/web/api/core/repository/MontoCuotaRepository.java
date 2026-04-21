package py.edu.ucsa.aso.web.api.core.repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import py.edu.ucsa.aso.web.api.core.entities.MontoCuota;

public interface MontoCuotaRepository extends JpaRepository<MontoCuota, Integer> {

	List<MontoCuota> findByEstadoOrderByFechaInicioVigenciaDesc(String estado);

    Optional<MontoCuota> findFirstByEstadoOrderByFechaInicioVigenciaDesc(String estado);

    List<MontoCuota> findByFechaInicioVigenciaLessThanEqualAndFechaFinVigenciaGreaterThanEqual(Timestamp fechaInicio, Timestamp fechaFin);

    List<MontoCuota> findByUsuarioInactivacionIdOrderByFechaInactivacionDesc(Integer usuarioInactivacionId);

    List<MontoCuota> findByMontoGreaterThanEqualOrderByMontoAsc(Double monto);
	
}
