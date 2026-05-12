package vallegrande.edu.pe.Viajes.api.DTO;

import jakarta.validation.constraints.*;

public class ContactoDto {

    @NotBlank(message = "Nombre es obligatorio")
    @Size(min = 3, max = 100, message = "Nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "Email es obligatorio")
    @Email(message = "Email inválido")
    @Size(max = 100, message = "Email debe tener máximo 100 caracteres")
    private String email;

    @NotBlank(message = "Teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{9,20}$", message = "Teléfono debe contener solo números, mínimo 9 dígitos")
    private String telefono;

    @NotBlank(message = "Asunto es obligatorio")
    @Size(max = 100, message = "Asunto debe tener máximo 100 caracteres")
    private String asunto;

    @NotBlank(message = "Mensaje es obligatorio")
    @Size(min = 10, max = 500, message = "Mensaje debe tener entre 10 y 500 caracteres")
    private String mensaje;

    private String estado;

    // Constructor vacío
    public ContactoDto() {
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
