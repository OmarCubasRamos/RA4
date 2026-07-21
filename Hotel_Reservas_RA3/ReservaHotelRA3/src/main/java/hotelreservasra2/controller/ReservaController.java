package hotelreservasra2.controller;

import hotelreservasra2.dto.ReservaDTO;
import hotelreservasra2.servicio.ReservaService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final ReservaService service;


    public ReservaController(ReservaService service) {
        this.service = service;
    }


    // Listar reservas
    @GetMapping
    public List<ReservaDTO> listar() {
        return service.listarReservas();
    }


    // Buscar reserva por ID
    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> buscar(@PathVariable Integer id) {

        try {

            return ResponseEntity.ok(
                    service.buscarPorId(id)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.notFound().build();

        }
    }


    // Crear reserva
    @PostMapping
    public ReservaDTO guardar(@RequestBody ReservaDTO dto) {

        return service.crearReserva(dto);
    }


    // Actualizar reserva
    @PutMapping("/{id}")
    public ReservaDTO actualizar(
            @PathVariable Integer id,
            @RequestBody ReservaDTO dto
    ) {

        return service.actualizarReserva(id, dto);
    }


    // Eliminar reserva
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Integer id
    ) {

        service.eliminarReserva(id);

        return ResponseEntity.noContent().build();
    }

}
