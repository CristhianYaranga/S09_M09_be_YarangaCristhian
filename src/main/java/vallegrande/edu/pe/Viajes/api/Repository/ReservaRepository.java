package vallegrande.edu.pe.Viajes.api.Repository;

import vallegrande.edu.pe.Viajes.api.Model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
}