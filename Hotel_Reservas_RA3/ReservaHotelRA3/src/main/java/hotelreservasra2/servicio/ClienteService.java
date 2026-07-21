package hotelreservasra2.servicio;

import hotelreservasra2.dto.ClienteDTO;
import hotelreservasra2.entity.ClienteEntity;
import hotelreservasra2.exception.ResourceNotFoundException;
import hotelreservasra2.mapper.ClienteMapper;
import hotelreservasra2.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    // Listar todos los clientes
    public List<ClienteDTO> listar() {
        return repository.findAll()
                .stream()
                .map(ClienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Buscar un cliente por ID
    public ClienteDTO buscar(Integer id) {
        ClienteEntity entity = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Cliente no encontrado con ID: " + id));

        return ClienteMapper.toDTO(entity);
    }

    // Guardar un nuevo cliente
    public ClienteDTO guardar(ClienteDTO dto) {

        ClienteEntity entity = ClienteMapper.toEntity(dto);

        entity = repository.save(entity);

        return ClienteMapper.toDTO(entity);
    }

    // Actualizar un cliente existente
    public ClienteDTO actualizar(Integer id, ClienteDTO dto) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente no encontrado con ID: " + id);
        }

        ClienteEntity entity = ClienteMapper.toEntity(dto);

        entity.setId(id);

        entity = repository.save(entity);

        return ClienteMapper.toDTO(entity);
    }

    // Eliminar un cliente
    public void eliminar(Integer id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente no encontrado con ID: " + id);
        }

        repository.deleteById(id);
    }
}