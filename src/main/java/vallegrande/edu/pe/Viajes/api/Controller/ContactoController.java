package vallegrande.edu.pe.Viajes.api.Controller;

import vallegrande.edu.pe.Viajes.api.Model.Contacto;
import vallegrande.edu.pe.Viajes.api.DTO.ContactoDto;
import vallegrande.edu.pe.Viajes.api.Service.ContactoService;
import vallegrande.edu.pe.Viajes.api.Repository.ContactoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.*;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "http://localhost:4200")
public class ContactoController {

    @Autowired
    private ContactoService contactoService;

    @Autowired
    private ContactoRepository contactoRepository;

    /**
     * ENDPOINT 1: POST - Crear nuevo contacto
     * POST /api/contactos
     */
    @PostMapping
    public ResponseEntity<?> crearContacto(@Valid @RequestBody ContactoDto contactoDto, BindingResult bindingResult) {
        // Validar que los datos cumplan con las anotaciones de @Valid
        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("errores", errores));
        }

        try {
            ContactoDto contactoGuardado = contactoService.crearContacto(contactoDto);
            // Recuperar el contacto completo con ID para devolver la respuesta correcta
            List<Contacto> contactos = contactoRepository.findAll();
            Contacto contactoCompleto = contactos.get(contactos.size() - 1);

            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("id", contactoCompleto.getId());
            respuesta.put("nombre", contactoCompleto.getNombre());
            respuesta.put("email", contactoCompleto.getEmail());
            respuesta.put("telefono", contactoCompleto.getTelefono());
            respuesta.put("asunto", contactoCompleto.getAsunto());
            respuesta.put("mensaje", contactoCompleto.getMensaje());
            respuesta.put("fechaEnvio", contactoCompleto.getFechaEnvio());
            respuesta.put("estado", contactoCompleto.getEstado());

            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al crear contacto: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    /**
     * ENDPOINT 2: GET - Listar todos los contactos
     * GET /api/contactos
     */
    @GetMapping
    public ResponseEntity<?> listarTodos() {
        try {
            List<Contacto> contactos = contactoRepository.findAll();
            // Ordenar por fecha descendente
            contactos.sort((c1, c2) -> c2.getFechaEnvio().compareTo(c1.getFechaEnvio()));

            List<Map<String, Object>> respuesta = new ArrayList<>();
            for (Contacto contacto : contactos) {
                Map<String, Object> item = new HashMap<>();
                item.put("id", contacto.getId());
                item.put("nombre", contacto.getNombre());
                item.put("email", contacto.getEmail());
                item.put("telefono", contacto.getTelefono());
                item.put("asunto", contacto.getAsunto());
                item.put("mensaje", contacto.getMensaje());
                item.put("fechaEnvio", contacto.getFechaEnvio());
                item.put("estado", contacto.getEstado());
                respuesta.add(item);
            }

            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al listar contactos: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * ENDPOINT 3: GET - Obtener contacto por ID
     * GET /api/contactos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        try {
            Optional<Contacto> contactoOpt = contactoRepository.findById(id);
            if (contactoOpt.isPresent()) {
                Contacto contacto = contactoOpt.get();
                Map<String, Object> respuesta = new HashMap<>();
                respuesta.put("id", contacto.getId());
                respuesta.put("nombre", contacto.getNombre());
                respuesta.put("email", contacto.getEmail());
                respuesta.put("telefono", contacto.getTelefono());
                respuesta.put("asunto", contacto.getAsunto());
                respuesta.put("mensaje", contacto.getMensaje());
                respuesta.put("fechaEnvio", contacto.getFechaEnvio());
                respuesta.put("estado", contacto.getEstado());
                return ResponseEntity.ok(respuesta);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensaje", "Contacto no encontrado"));
            }
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al obtener contacto: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * ENDPOINT 4: PUT - Actualizar contacto
     * PUT /api/contactos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarContacto(@PathVariable Long id,
                                               @Valid @RequestBody ContactoDto contactoDto,
                                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage())
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("errores", errores));
        }

        try {
            Optional<Contacto> contactoOpt = contactoRepository.findById(id);
            if (contactoOpt.isPresent()) {
                Contacto contacto = contactoOpt.get();
                contacto.setNombre(contactoDto.getNombre());
                contacto.setEmail(contactoDto.getEmail());
                contacto.setTelefono(contactoDto.getTelefono());
                contacto.setAsunto(contactoDto.getAsunto());
                contacto.setMensaje(contactoDto.getMensaje());
                if (contactoDto.getEstado() != null && !contactoDto.getEstado().isEmpty()) {
                    contacto.setEstado(contactoDto.getEstado());
                }

                Contacto contactoActualizado = contactoRepository.save(contacto);

                Map<String, Object> respuesta = new HashMap<>();
                respuesta.put("id", contactoActualizado.getId());
                respuesta.put("nombre", contactoActualizado.getNombre());
                respuesta.put("email", contactoActualizado.getEmail());
                respuesta.put("telefono", contactoActualizado.getTelefono());
                respuesta.put("asunto", contactoActualizado.getAsunto());
                respuesta.put("mensaje", contactoActualizado.getMensaje());
                respuesta.put("fechaEnvio", contactoActualizado.getFechaEnvio());
                respuesta.put("estado", contactoActualizado.getEstado());

                return ResponseEntity.ok(respuesta);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensaje", "Contacto no encontrado"));
            }
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al actualizar contacto: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    /**
     * ENDPOINT 5: DELETE - Eliminar contacto
     * DELETE /api/contactos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarContacto(@PathVariable Long id) {
        try {
            if (contactoRepository.existsById(id)) {
                contactoRepository.deleteById(id);
                return ResponseEntity.noContent().build();  // 204 No Content
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensaje", "Contacto no encontrado"));
            }
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Error al eliminar contacto: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
