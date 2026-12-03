package monedas.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.Pais;
import monedas.api.repositorios.MonedaRepositorio;
import monedas.api.repositorios.PaisRepositorio;

@Service
public class PaisServicio {

    @Autowired
    private PaisRepositorio paisRepositorio;

    @Autowired
    private MonedaRepositorio monedaRepositorio;

    public List<Pais> listar() {
        return paisRepositorio.findAll();
    }

    public Pais get(int id) {
        return paisRepositorio.findById(id).orElse(null);
    }

    public Pais agregar(Pais pais) {
        pais.setId(0);
        if (!asignarMoneda(pais)) {
            return null;
        }
        return paisRepositorio.save(pais);
    }

    public Pais actualizar(Pais pais) {
        var paisModificar = get(pais.getId());
        if (paisModificar == null) {
            return null;
        }
        if (!asignarMoneda(pais)) {
            return null;
        }
        return paisRepositorio.save(pais);
    }

    public boolean eliminar(int id) {
        try {
            if (paisRepositorio.existsById(id)) {
                paisRepositorio.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception ex) {
            return false;
        }
    }

    private boolean asignarMoneda(Pais pais) {
        if (pais.getMoneda() == null) {
            return false;
        }
        var moneda = monedaRepositorio.findById(pais.getMoneda().getId()).orElse(null);
        if (moneda == null) {
            return false;
        }
        pais.setMoneda(moneda);
        return true;
    }
}
