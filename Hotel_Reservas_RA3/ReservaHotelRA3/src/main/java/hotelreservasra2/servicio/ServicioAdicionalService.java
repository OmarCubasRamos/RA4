package hotelreservasra2.servicio;

import hotelreservasra2.dto.ServicioAdicionalDTO;
import hotelreservasra2.entity.ServicioAdicionalEntity;
import hotelreservasra2.exception.ResourceNotFoundException;
import hotelreservasra2.mapper.ServicioAdicionalMapper;
import hotelreservasra2.repository.ServicioAdicionalRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ServicioAdicionalService {


    private final ServicioAdicionalRepository repository;


    public ServicioAdicionalService(ServicioAdicionalRepository repository) {
        this.repository = repository;
    }


    // Listar servicios adicionales
    public List<ServicioAdicionalDTO> listar() {

        return repository.findAll()
                .stream()
                .map(ServicioAdicionalMapper::toDTO)
                .collect(Collectors.toList());
    }


    // Buscar servicio por ID
    public ServicioAdicionalDTO buscar(Integer id) {

        ServicioAdicionalEntity entity = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Servicio adicional no encontrado con ID: " + id
                        )
                );

        return ServicioAdicionalMapper.toDTO(entity);
    }


    // Guardar servicio adicional
    public ServicioAdicionalDTO guardar(ServicioAdicionalDTO dto) {

        ServicioAdicionalEntity entity =
                ServicioAdicionalMapper.toEntity(dto);

        entity = repository.save(entity);

        return ServicioAdicionalMapper.toDTO(entity);
    }


    // Actualizar servicio adicional
    public ServicioAdicionalDTO actualizar(
            Integer id,
            ServicioAdicionalDTO dto) {


        if (!repository.existsById(id)) {

            throw new ResourceNotFoundException(
                    "Servicio adicional no encontrado con ID: " + id
            );
        }


        ServicioAdicionalEntity entity =
                ServicioAdicionalMapper.toEntity(dto);


        entity.setId(id);


        entity = repository.save(entity);


        return ServicioAdicionalMapper.toDTO(entity);
    }


    // Eliminar servicio adicional
    public void eliminar(Integer id) {


        if (!repository.existsById(id)) {

            throw new ResourceNotFoundException(
                    "Servicio adicional no encontrado con ID: " + id
            );
        }


        repository.deleteById(id);
    }

}