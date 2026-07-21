package hotelreservasra2.controller;

import hotelreservasra2.dto.ServicioAdicionalDTO;
import hotelreservasra2.servicio.ServicioAdicionalService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/servicios-adicionales")
public class ServicioAdicionalController {


    private final ServicioAdicionalService service;


    public ServicioAdicionalController(ServicioAdicionalService service) {
        this.service = service;
    }


    // Listar servicios adicionales
    @GetMapping
    public ResponseEntity<List<ServicioAdicionalDTO>> listar() {

        return ResponseEntity.ok(service.listar());
    }


    // Buscar servicio por ID
    @GetMapping("/{id}")
    public ResponseEntity<ServicioAdicionalDTO> buscar(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.buscar(id));
    }


    // Registrar servicio
    @PostMapping
    public ResponseEntity<ServicioAdicionalDTO> guardar(
            @Valid @RequestBody ServicioAdicionalDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.guardar(dto));
    }


    // Actualizar servicio
    @PutMapping("/{id}")
    public ResponseEntity<ServicioAdicionalDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody ServicioAdicionalDTO dto) {

        return ResponseEntity.ok(
                service.actualizar(id, dto)
        );
    }


    // Eliminar servicio
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Integer id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

}