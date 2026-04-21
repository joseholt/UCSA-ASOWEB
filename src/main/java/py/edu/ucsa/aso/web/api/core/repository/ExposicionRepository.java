package py.edu.ucsa.aso.web.api.core.repository;

import java.sql.Timestamp;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import py.edu.ucsa.aso.web.api.core.entities.Exposicion;

public interface ExposicionRepository extends JpaRepository<Exposicion, Integer>, JpaSpecificationExecutor<Exposicion> {

    List<Exposicion> findAllByOrderByFechaExpoDesc();

    List<Exposicion> findByNombreContainingIgnoreCaseOrderByFechaExpoDesc(String nombre);

    List<Exposicion> findByOrganizaContainingIgnoreCaseOrderByFechaExpoDesc(String organiza);

    List<Exposicion> findByFechaExpoBetweenOrderByFechaExpoAsc(Timestamp desde, Timestamp hasta);

    List<Exposicion> findByUsuarioCreacionIdOrderByFechaCreacionDesc(Integer usuarioCreacionId);
    
    List<Exposicion> findAllByOrderByFechaExpoAsc();
}