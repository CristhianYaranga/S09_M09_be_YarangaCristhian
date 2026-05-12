package vallegrande.edu.pe.Viajes.api.Service;

import vallegrande.edu.pe.Viajes.api.Model.Reserva;
import vallegrande.edu.pe.Viajes.api.Repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    public Optional<Reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }

    public Reserva crear(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    public Reserva actualizar(Long id, Reserva datos) {
        return reservaRepository.findById(id).map(reserva -> {
            reserva.setNombreCliente(datos.getNombreCliente());
            reserva.setEmail(datos.getEmail());
            reserva.setDestino(datos.getDestino());
            reserva.setFechaViaje(datos.getFechaViaje());
            reserva.setFechaRegreso(datos.getFechaRegreso());
            reserva.setNumPersonas(datos.getNumPersonas());
            reserva.setPrecioTotal(datos.getPrecioTotal());
            reserva.setEstado(datos.getEstado());
            return reservaRepository.save(reserva);
        }).orElseThrow(() -> new RuntimeException("Reserva no encontrada con id: " + id));
    }

    public void eliminar(Long id) {
        reservaRepository.deleteById(id);
    }
}