package hotelreservasra2.servicio;

import hotelreservasra2.dto.UsuarioDTO;
import hotelreservasra2.entity.UsuarioEntity;
import hotelreservasra2.exception.ResourceNotFoundException;
import hotelreservasra2.mapper.UsuarioMapper;
import hotelreservasra2.repository.UsuarioRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;


    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }


    // Listar usuarios
    public List<UsuarioDTO> listar() {

        return repository.findAll()
                .stream()
                .map(UsuarioMapper::toDTO)
                .collect(Collectors.toList());
    }


    // Buscar usuario por ID
    public UsuarioDTO buscar(Integer id) {

        UsuarioEntity entity = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado con ID: " + id
                        )
                );

        return UsuarioMapper.toDTO(entity);
    }


    // Guardar usuario
    public UsuarioDTO guardar(UsuarioDTO dto) {

        UsuarioEntity entity = UsuarioMapper.toEntity(dto);

        entity = repository.save(entity);

        return UsuarioMapper.toDTO(entity);
    }


    // Actualizar usuario
    public UsuarioDTO actualizar(Integer id, UsuarioDTO dto) {

        if (!repository.existsById(id)) {

            throw new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + id
            );
        }


        UsuarioEntity entity = UsuarioMapper.toEntity(dto);

        entity.setId(id);

        entity = repository.save(entity);

        return UsuarioMapper.toDTO(entity);
    }


    // Eliminar usuario
    public void eliminar(Integer id) {

        if (!repository.existsById(id)) {

            throw new ResourceNotFoundException(
                    "Usuario no encontrado con ID: " + id
            );
        }

        repository.deleteById(id);
    }

}