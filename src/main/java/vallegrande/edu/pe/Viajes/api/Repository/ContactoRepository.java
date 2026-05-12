package vallegrande.edu.pe.Viajes.api.Repository;

import vallegrande.edu.pe.Viajes.api.Model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Long> {
}
