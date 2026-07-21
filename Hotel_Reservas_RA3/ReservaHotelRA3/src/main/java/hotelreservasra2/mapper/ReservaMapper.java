package hotelreservasra2.mapper;

import hotelreservasra2.dto.ReservaDTO;
import hotelreservasra2.entity.ClienteEntity;
import hotelreservasra2.entity.HabitacionEntity;
import hotelreservasra2.entity.ReservaEntity;

public class ReservaMapper {

    // Entity -> DTO
    public static ReservaDTO toDTO(ReservaEntity entity) {

        if (entity == null) {
            return null;
        }

        ReservaDTO dto = new ReservaDTO();

        dto.setId(entity.getId());
        dto.setClienteId(entity.getCliente().getId());
        dto.setHabitacionId(entity.getHabitacion().getId());
        dto.setFechaIngreso(entity.getFechaIngreso());
        dto.setFechaSalida(entity.getFechaSalida());
        dto.setNoches(entity.getNoches());
        dto.setMetodoPago(entity.getMetodoPago());
        dto.setTotal(entity.getTotal());
        dto.setEstado(entity.getEstado());

        return dto;
    }

    // DTO -> Entity
    public static ReservaEntity toEntity(
            ReservaDTO dto,
            ClienteEntity cliente,
            HabitacionEntity habitacion) {

        if (dto == null) {
            return null;
        }

        ReservaEntity entity = new ReservaEntity();

        entity.setId(dto.getId());
        entity.setCliente(cliente);
        entity.setHabitacion(habitacion);
        entity.setFechaIngreso(dto.getFechaIngreso());
        entity.setFechaSalida(dto.getFechaSalida());
        entity.setNoches(dto.getNoches());
        entity.setMetodoPago(dto.getMetodoPago());
        entity.setTotal(dto.getTotal());
        entity.setEstado(dto.getEstado());

        return entity;
    }
}