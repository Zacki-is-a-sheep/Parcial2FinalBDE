package monedas.api.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import monedas.api.dominio.Moneda;
import monedas.api.servicios.MonedaServicio;

import java.util.List;

@RestController
@RequestMapping("/api/monedas")
public class MonedaControlador {

    @Autowired
    private MonedaServicio servicio;

    @GetMapping
    public ResponseEntity<List<Moneda>> listar() {
        return ResponseEntity.ok(servicio.listar());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Moneda> obtener(@PathVariable int id) {
        var monedaBuscada = servicio.get(id);
        if (monedaBuscada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(monedaBuscada);
    }

    @PostMapping
    public ResponseEntity<Moneda> agregar(@RequestBody Moneda moneda) {
        var monedaCreada = servicio.agregar(moneda);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(monedaCreada);
    }

    @PutMapping
    public ResponseEntity<Moneda> modificar(@RequestBody Moneda moneda) {
        var monedaModificada = servicio.actualizar(moneda);
        if (monedaModificada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(monedaModificada);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        boolean respuesta = servicio.eliminar(id);
        if (!respuesta) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.noContent().build();
    }
}
