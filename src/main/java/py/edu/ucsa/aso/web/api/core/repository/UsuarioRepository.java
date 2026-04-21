package py.edu.ucsa.aso.web.api.core.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import py.edu.ucsa.aso.web.api.core.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>, JpaSpecificationExecutor<Usuario> {

    Optional<Usuario> findByUsuario(String usuario);

    Optional<Usuario> findByEmail(String email);

    boolean existsByUsuario(String usuario);

    boolean existsByEmail(String email);

    List<Usuario> findByHabilitadoTrueOrderByUsuarioAsc();

    List<Usuario> findByCuentaBloqueadaFalseAndCuentaExpiradaFalseOrderByUsuarioAsc();

    List<Usuario> findBySocioId(Integer socioId);
}
