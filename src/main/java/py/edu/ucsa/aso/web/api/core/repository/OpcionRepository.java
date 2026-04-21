package py.edu.ucsa.aso.web.api.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import py.edu.ucsa.aso.web.api.core.entities.Opcion;

public interface OpcionRepository extends JpaRepository<Opcion, Integer>, JpaSpecificationExecutor<Opcion>{
	
	Optional<Opcion> findByCodigoAndDominioId(String codigo, Integer dominioId);

	List<Opcion> findByDominioIdAndEstadoOrderByDescripcionAsc(Integer dominioId, String estado);

	List<Opcion> findByDominioCodigoAndEstadoOrderByDescripcionAsc(String codigoDominio, String estado);

	List<Opcion> findByOpcionPadreIdOrderByDescripcionAsc(Integer opcionPadreId);

	List<Opcion> findByDescripcionContainingIgnoreCaseOrderByDescripcionAsc(String descripcion);
	
	@Query("SELECT o FROM Opcion o WHERE o.codigo = :codOpcion AND o.dominio.codigo = :codDominio")
	Optional<Opcion> findByCodigoAndDominioCodigo(@Param("codDominio") String codigoDominio, @Param("codOpcion") String codigoOpcion);
	
}
