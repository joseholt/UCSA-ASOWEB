package py.edu.ucsa.aso.web.api.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import py.edu.ucsa.aso.web.api.core.entities.Dominio;

public interface DominioRepository extends JpaRepository<Dominio, Integer> {

	Optional<Dominio> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);

    List<Dominio> findByEstadoOrderByDescripcionAsc(String estado);

    List<Dominio> findByDominioPadreIdOrderByDescripcionAsc(Integer dominioPadreId);

    List<Dominio> findByDescripcionContainingIgnoreCaseOrderByDescripcionAsc(String descripcion);
	
}
