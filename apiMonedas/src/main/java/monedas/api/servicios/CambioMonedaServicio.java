package monedas.api.servicios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.CambioMoneda;
import monedas.api.repositorios.CambioMonedaRepositorio;
import monedas.api.repositorios.MonedaRepositorio;

@Service
public class CambioMonedaServicio {

    @Autowired
    private CambioMonedaRepositorio repositorio;

    @Autowired
    private MonedaRepositorio monedaRepositorio;

    public List<CambioMoneda> listar() {
        return repositorio.findAll();
    }

    public CambioMoneda get(int id) {
        return repositorio.findById(id).orElse(null);
    }

    public List<CambioMoneda> obtenerPorMonedaYFechas(int idMoneda, LocalDate fechaInicio, LocalDate fechaFin) {
        return repositorio.obtenerPorMonedaYFechas(idMoneda, fechaInicio, fechaFin);
    }

    public CambioMoneda agregar(CambioMoneda cambioMoneda) {
        cambioMoneda.setId(0);
        if (!asignarMoneda(cambioMoneda)) {
            return null;
        }
        return repositorio.save(cambioMoneda);
    }

    public CambioMoneda actualizar(CambioMoneda cambioMoneda) {
        var cambioModificar = get(cambioMoneda.getId());
        if (cambioModificar == null) {
            return null;
        }
        if (!asignarMoneda(cambioMoneda)) {
            return null;
        }
        return repositorio.save(cambioMoneda);
    }

    public boolean eliminar(int id) {
        try {
            if (repositorio.existsById(id)) {
                repositorio.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception ex) {
            return false;
        }
    }

    private boolean asignarMoneda(CambioMoneda cambioMoneda) {
        if (cambioMoneda.getMoneda() == null) {
            return false;
        }
        var moneda = monedaRepositorio.findById(cambioMoneda.getMoneda().getId()).orElse(null);
        if (moneda == null) {
            return false;
        }
        cambioMoneda.setMoneda(moneda);
        return true;
    }
}
