package vallegrande.edu.pe.Viajes.api.Service;

import vallegrande.edu.pe.Viajes.api.Model.Contacto;
import vallegrande.edu.pe.Viajes.api.DTO.ContactoDto;
import vallegrande.edu.pe.Viajes.api.Repository.ContactoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository contactoRepository;

    // Crear contacto
    public ContactoDto crearContacto(ContactoDto contactoDto) {
        Contacto contacto = new Contacto();
        contacto.setNombre(contactoDto.getNombre());
        contacto.setEmail(contactoDto.getEmail());
        contacto.setTelefono(contactoDto.getTelefono());
        contacto.setAsunto(contactoDto.getAsunto());
        contacto.setMensaje(contactoDto.getMensaje());
        contacto.setFechaEnvio(LocalDateTime.now());
        contacto.setEstado("Nuevo");

        Contacto contactoGuardado = contactoRepository.save(contacto);
        return mapearContactoADto(contactoGuardado);
    }

    // Listar todos los contactos (ordenados por fecha descendente)
    public List<ContactoDto> listarTodos() {
        return contactoRepository.findAll().stream()
                .sorted((c1, c2) -> c2.getFechaEnvio().compareTo(c1.getFechaEnvio()))
                .map(this::mapearContactoADto)
                .collect(Collectors.toList());
    }

    // Obtener contacto por ID
    public Optional<ContactoDto> obtenerPorId(Long id) {
        return contactoRepository.findById(id)
                .map(this::mapearContactoADto);
    }

    // Actualizar contacto
    public Optional<ContactoDto> actualizarContacto(Long id, ContactoDto contactoDto) {
        return contactoRepository.findById(id)
                .map(contacto -> {
                    contacto.setNombre(contactoDto.getNombre());
                    contacto.setEmail(contactoDto.getEmail());
                    contacto.setTelefono(contactoDto.getTelefono());
                    contacto.setAsunto(contactoDto.getAsunto());
                    contacto.setMensaje(contactoDto.getMensaje());
                    if (contactoDto.getEstado() != null) {
                        contacto.setEstado(contactoDto.getEstado());
                    }
                    Contacto contactoActualizado = contactoRepository.save(contacto);
                    return mapearContactoADto(contactoActualizado);
                });
    }

    // Eliminar contacto
    public boolean eliminarContacto(Long id) {
        if (contactoRepository.existsById(id)) {
            contactoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Mapear Contacto a ContactoDto
    private ContactoDto mapearContactoADto(Contacto contacto) {
        ContactoDto dto = new ContactoDto();
        dto.setNombre(contacto.getNombre());
        dto.setEmail(contacto.getEmail());
        dto.setTelefono(contacto.getTelefono());
        dto.setAsunto(contacto.getAsunto());
        dto.setMensaje(contacto.getMensaje());
        dto.setEstado(contacto.getEstado());
        return dto;
    }
}
