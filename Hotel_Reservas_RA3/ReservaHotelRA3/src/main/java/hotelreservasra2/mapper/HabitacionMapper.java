package hotelreservasra2.mapper;

import hotelreservasra2.dto.HabitacionDTO;
import hotelreservasra2.entity.HabitacionEntity;

public class HabitacionMapper {

    // Convierte Entity -> DTO
    public static HabitacionDTO toDTO(HabitacionEntity entity) {

        if (entity == null) {
            return null;
        }

        HabitacionDTO dto = new HabitacionDTO();

        dto.setId(entity.getId());
        dto.setNumero(entity.getNumero());
        dto.setTipo(entity.getTipo());
        dto.setDescripcion(entity.getDescripcion());
        dto.setPrecioNoche(entity.getPrecioNoche());
        dto.setActiva(entity.getActiva());

        return dto;
    }

    // Convierte DTO -> Entity
    public static HabitacionEntity toEntity(HabitacionDTO dto) {

        if (dto == null) {
            return null;
        }

        HabitacionEntity entity = new HabitacionEntity();

        entity.setId(dto.getId());
        entity.setNumero(dto.getNumero());
        entity.setTipo(dto.getTipo());
        entity.setDescripcion(dto.getDescripcion());
        entity.setPrecioNoche(dto.getPrecioNoche());
        entity.setActiva(dto.getActiva());

        return entity;
    }
}