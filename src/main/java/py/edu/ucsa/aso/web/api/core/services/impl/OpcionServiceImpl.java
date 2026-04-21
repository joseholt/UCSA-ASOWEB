package py.edu.ucsa.aso.web.api.core.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import py.edu.ucsa.aso.web.api.core.entities.Opcion;
import py.edu.ucsa.aso.web.api.core.repository.OpcionRepository;
import py.edu.ucsa.aso.web.api.core.services.OpcionService;

@Service
@Transactional
public class OpcionServiceImpl implements OpcionService {

	@Autowired
	private OpcionRepository opcionRepository;
	
	@Override
	@Transactional(readOnly = true)
	public List<Opcion> findAll() {
		return opcionRepository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Opcion> findById(Integer id) {
		return opcionRepository.findById(id);
	}

	@Override
	public Opcion save(Opcion opcion) {
		return opcionRepository.save(opcion);
	}

	@Override
	public Opcion update(Integer id, Opcion opcion) {
		Opcion actual = opcionRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Opcion no encontrada con id: " + id));
		BeanUtils.copyProperties(opcion, actual, "id");
		return opcionRepository.save(actual);
	}

	@Override
	public void deleteById(Integer id) {
		if (!opcionRepository.existsById(id)) {
			throw new RuntimeException("Opcion no encontrada con id: " + id);
		}
		opcionRepository.deleteById(id);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsById(Integer id) {
		return opcionRepository.existsById(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Opcion> findByCodigoAndDominioCodigo(String codigo, String dominioCodigo) {
		return opcionRepository.findByCodigoAndDominioCodigo(codigo, dominioCodigo);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Opcion> findByDominioIdAndEstadoOrderByDescripcionAsc(Integer dominioId, String estado) {
		return opcionRepository.findByDominioIdAndEstadoOrderByDescripcionAsc(dominioId, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Opcion> findByDominio_CodigoAndEstadoOrderByDescripcionAsc(String codigoDominio, String estado) {
		return opcionRepository.findByDominioCodigoAndEstadoOrderByDescripcionAsc(codigoDominio, estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Opcion> findByOpcionPadreIdOrderByDescripcionAsc(Integer opcionPadreId) {
		return opcionRepository.findByOpcionPadreIdOrderByDescripcionAsc(opcionPadreId);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Opcion> findByDescripcionContainingIgnoreCaseOrderByDescripcionAsc(String descripcion) {
		return opcionRepository.findByDescripcionContainingIgnoreCaseOrderByDescripcionAsc(descripcion);
	}

}
