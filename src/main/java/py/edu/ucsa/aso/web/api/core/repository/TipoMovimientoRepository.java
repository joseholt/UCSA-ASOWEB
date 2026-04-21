package py.edu.ucsa.aso.web.api.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import py.edu.ucsa.aso.web.api.core.entities.TipoMovimiento;

public interface TipoMovimientoRepository extends JpaRepository<TipoMovimiento, Integer>, JpaSpecificationExecutor<TipoMovimiento> {

    Optional<TipoMovimiento> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);

    List<TipoMovimiento> findByEstadoOrderByDescripcionAsc(String estado);

    List<TipoMovimiento> findByTipoDebCredOrderByDescripcionAsc(String tipoDebCred);

    List<TipoMovimiento> findByDescripcionContainingIgnoreCaseOrderByDescripcionAsc(String descripcion);
}
