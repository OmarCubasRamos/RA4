package hotelreservasra2.mapper;

import hotelreservasra2.dto.UsuarioDTO;
import hotelreservasra2.entity.UsuarioEntity;

public class UsuarioMapper {


    // Entity -> DTO
    public static UsuarioDTO toDTO(UsuarioEntity entity) {

        if (entity == null) {
            return null;
        }

        UsuarioDTO dto = new UsuarioDTO();

        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDocumento(entity.getDocumento());
        dto.setTelefono(entity.getTelefono());
        dto.setDireccion(entity.getDireccion());
        dto.setEmail(entity.getEmail());
        dto.setPassword(entity.getPassword());
        dto.setActivo(entity.getActivo());

        return dto;
    }


    // DTO -> Entity
    public static UsuarioEntity toEntity(UsuarioDTO dto) {

        if (dto == null) {
            return null;
        }

        UsuarioEntity entity = new UsuarioEntity();

        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDocumento(dto.getDocumento());
        entity.setTelefono(dto.getTelefono());
        entity.setDireccion(dto.getDireccion());
        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());
        entity.setActivo(dto.getActivo());

        return entity;
    }

}