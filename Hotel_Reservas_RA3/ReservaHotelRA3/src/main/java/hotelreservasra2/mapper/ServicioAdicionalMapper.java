package hotelreservasra2.mapper;

import hotelreservasra2.dto.ServicioAdicionalDTO;
import hotelreservasra2.entity.ServicioAdicionalEntity;

public class ServicioAdicionalMapper {


    // Entity -> DTO
    public static ServicioAdicionalDTO toDTO(ServicioAdicionalEntity entity) {

        if (entity == null) {
            return null;
        }

        ServicioAdicionalDTO dto = new ServicioAdicionalDTO();

        dto.setId(entity.getId());
        dto.setCodigo(entity.getCodigo());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        dto.setPrecioVenta(entity.getPrecioVenta());

        return dto;
    }


    // DTO -> Entity
    public static ServicioAdicionalEntity toEntity(ServicioAdicionalDTO dto) {

        if (dto == null) {
            return null;
        }

        ServicioAdicionalEntity entity = new ServicioAdicionalEntity();

        entity.setId(dto.getId());
        entity.setCodigo(dto.getCodigo());
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        entity.setPrecioVenta(dto.getPrecioVenta());

        return entity;
    }

}
