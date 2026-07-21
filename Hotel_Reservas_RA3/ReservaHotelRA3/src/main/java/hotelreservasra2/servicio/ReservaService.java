package hotelreservasra2.servicio;

import hotelreservasra2.dto.ReservaDTO;
import hotelreservasra2.entity.ReservaEntity;
import hotelreservasra2.mapper.ReservaMapper;
import hotelreservasra2.repository.ClienteRepository;
import hotelreservasra2.repository.HabitacionRepository;
import hotelreservasra2.repository.ReservaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import hotelreservasra2.entity.ClienteEntity;
import hotelreservasra2.entity.HabitacionEntity;
import hotelreservasra2.exception.ResourceNotFoundException;


@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final HabitacionRepository habitacionRepository;


    public ReservaService(
            ReservaRepository reservaRepository,
            ClienteRepository clienteRepository,
            HabitacionRepository habitacionRepository
    ) {
        this.reservaRepository = reservaRepository;
        this.clienteRepository = clienteRepository;
        this.habitacionRepository = habitacionRepository;
    }


   // Buscar reserva por ID
public ReservaDTO buscarPorId(Integer id) {

    ReservaEntity reserva = reservaRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Reserva no encontrada con ID: " + id
                    )
            );

    return ReservaMapper.toDTO(reserva);
}


    // Listar todas las reservas
    public List<ReservaDTO> listarReservas() {

        return reservaRepository.findAll()
                .stream()
                .map(ReservaMapper::toDTO)
                .collect(Collectors.toList());
    }
    
// Crear nueva reserva
    public ReservaDTO crearReserva(ReservaDTO dto) {


    ClienteEntity cliente = clienteRepository.findById(dto.getClienteId())
            .orElseThrow(() ->
                    new RuntimeException("Cliente no encontrado")
            );


    HabitacionEntity habitacion = habitacionRepository.findById(dto.getHabitacionId())
            .orElseThrow(() ->
                    new RuntimeException("Habitación no encontrada")
            );


    ReservaEntity reserva = ReservaMapper.toEntity(
            dto,
            cliente,
            habitacion
    );

    ReservaEntity guardada = reservaRepository.save(reserva);
    return ReservaMapper.toDTO(guardada);
}
    
// Actualizar reserva
public ReservaDTO actualizarReserva(Integer id, ReservaDTO dto) {

    ReservaEntity reserva = reservaRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Reserva no encontrada con ID: " + id
                    )
            );


    ClienteEntity cliente = clienteRepository.findById(dto.getClienteId())
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Cliente no encontrado con ID: " + dto.getClienteId()
                    )
            );


    HabitacionEntity habitacion = habitacionRepository.findById(dto.getHabitacionId())
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Habitación no encontrada con ID: " + dto.getHabitacionId()
                    )
            );
    
    reserva.setCliente(cliente);
    reserva.setHabitacion(habitacion);
    reserva.setFechaIngreso(dto.getFechaIngreso());
    reserva.setFechaSalida(dto.getFechaSalida());
    reserva.setNoches(dto.getNoches());
    reserva.setMetodoPago(dto.getMetodoPago());
    reserva.setTotal(dto.getTotal());
    reserva.setEstado(dto.getEstado());
    ReservaEntity actualizada = reservaRepository.save(reserva);
    return ReservaMapper.toDTO(actualizada);
}
// Eliminar reserva
public void eliminarReserva(Integer id) {

    if (!reservaRepository.existsById(id)) {
        throw new ResourceNotFoundException(
                "Reserva no encontrada con ID: " + id
        );
    }

    reservaRepository.deleteById(id);
}
}
