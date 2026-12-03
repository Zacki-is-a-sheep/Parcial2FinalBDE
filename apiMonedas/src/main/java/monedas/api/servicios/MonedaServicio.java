package monedas.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.Moneda;
import monedas.api.repositorios.MonedaRepositorio;

@Service
public class MonedaServicio {

    @Autowired
    private MonedaRepositorio monedaRepositorio;

    public List<Moneda> listar() {
        return monedaRepositorio.findAll();
    }

    public Moneda get(int id) {
        return monedaRepositorio.findById(id).orElse(null);
    }

    public Moneda agregar(Moneda moneda) {
        moneda.setId(0);
        return monedaRepositorio.save(moneda);
    }

    public Moneda actualizar(Moneda moneda) {
        var monedaModificar = get(moneda.getId());
        if (monedaModificar == null) {
            return null;
        }
        return monedaRepositorio.save(moneda);
    }

    public boolean eliminar(int id) {
        try {
            if (monedaRepositorio.existsById(id)) {
                monedaRepositorio.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception ex) {
            return false;
        }
    }
}
