package hotelreservasra2.controller;

import hotelreservasra2.dto.HabitacionDTO;
import hotelreservasra2.servicio.HabitacionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habitaciones")
public class HabitacionController {

    private final HabitacionService service;

    public HabitacionController(HabitacionService service) {
        this.service = service;
    }

    // Listar habitaciones
    @GetMapping
    public ResponseEntity<List<HabitacionDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Buscar habitación por ID
    @GetMapping("/{id}")
    public ResponseEntity<HabitacionDTO> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    // Registrar habitación
    @PostMapping
    public ResponseEntity<HabitacionDTO> guardar(@Valid @RequestBody HabitacionDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.guardar(dto));
    }

    // Actualizar habitación
    @PutMapping("/{id}")
    public ResponseEntity<HabitacionDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody HabitacionDTO dto) {

        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    // Eliminar habitación
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}