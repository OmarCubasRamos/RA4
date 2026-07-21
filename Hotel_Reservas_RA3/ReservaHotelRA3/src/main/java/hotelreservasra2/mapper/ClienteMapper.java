package hotelreservasra2.mapper;

import hotelreservasra2.dto.ClienteDTO;
import hotelreservasra2.entity.ClienteEntity;

public class ClienteMapper {

    // Convierte Entity -> DTO
    public static ClienteDTO toDTO(ClienteEntity entity) {

        if (entity == null) {
            return null;
        }

        ClienteDTO dto = new ClienteDTO();

        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDocumento(entity.getDocumento());
        dto.setTelefono(entity.getTelefono());
        dto.setDireccion(entity.getDireccion());

        return dto;
    }

    // Convierte DTO -> Entity
    public static ClienteEntity toEntity(ClienteDTO dto) {

        if (dto == null) {
            return null;
        }

        ClienteEntity entity = new ClienteEntity();

        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDocumento(dto.getDocumento());
        entity.setTelefono(dto.getTelefono());
        entity.setDireccion(dto.getDireccion());

        return entity;
    }

}