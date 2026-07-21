package hotelreservasra2.servicio;

import hotelreservasra2.dto.HabitacionDTO;
import hotelreservasra2.entity.HabitacionEntity;
import hotelreservasra2.exception.ResourceNotFoundException;
import hotelreservasra2.mapper.HabitacionMapper;
import hotelreservasra2.repository.HabitacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HabitacionService {

    private final HabitacionRepository repository;

    public HabitacionService(HabitacionRepository repository) {
        this.repository = repository;
    }

    // Listar habitaciones
    public List<HabitacionDTO> listar() {
        return repository.findAll()
                .stream()
                .map(HabitacionMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Buscar habitación por ID
    public HabitacionDTO buscar(Integer id) {
        HabitacionEntity entity = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Habitación no encontrada con ID: " + id));

        return HabitacionMapper.toDTO(entity);
    }

    // Guardar habitación
    public HabitacionDTO guardar(HabitacionDTO dto) {

        HabitacionEntity entity = HabitacionMapper.toEntity(dto);

        entity = repository.save(entity);

        return HabitacionMapper.toDTO(entity);
    }

    // Actualizar habitación
    public HabitacionDTO actualizar(Integer id, HabitacionDTO dto) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Habitación no encontrada con ID: " + id);
        }

        HabitacionEntity entity = HabitacionMapper.toEntity(dto);

        entity.setId(id);

        entity = repository.save(entity);

        return HabitacionMapper.toDTO(entity);
    }

    // Eliminar habitación
    public void eliminar(Integer id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Habitación no encontrada con ID: " + id);
        }

        repository.deleteById(id);
    }
}