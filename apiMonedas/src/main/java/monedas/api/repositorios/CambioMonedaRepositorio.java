package monedas.api.repositorios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import monedas.api.dominio.CambioMoneda;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Integer> {

    @Query("SELECT c FROM CambioMoneda c WHERE c.moneda.id = :idMoneda AND c.fecha >= :fechaInicio AND c.fecha <= :fechaFin ORDER BY c.fecha ASC")
    List<CambioMoneda> obtenerPorMonedaYFechas(int idMoneda, LocalDate fechaInicio, LocalDate fechaFin);
}
