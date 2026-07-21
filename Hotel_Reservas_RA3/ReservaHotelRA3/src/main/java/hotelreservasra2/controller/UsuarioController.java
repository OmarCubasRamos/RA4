package hotelreservasra2.controller;

import hotelreservasra2.dto.UsuarioDTO;
import hotelreservasra2.servicio.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {


    private final UsuarioService service;


    public UsuarioController(UsuarioService service) {
        this.service = service;
    }


    // Listar usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listar() {

        return ResponseEntity.ok(service.listar());
    }


    // Buscar usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscar(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.buscar(id));
    }


    // Registrar usuario
    @PostMapping
    public ResponseEntity<UsuarioDTO> guardar(
            @Valid @RequestBody UsuarioDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.guardar(dto));
    }


    // Actualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody UsuarioDTO dto) {

        return ResponseEntity.ok(
                service.actualizar(id, dto)
        );
    }


    // Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Integer id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

}