package monedas.api.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import monedas.api.dominio.Pais;
import monedas.api.servicios.PaisServicio;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
public class PaisControlador {

    @Autowired
    private PaisServicio servicio;

    @GetMapping
    public ResponseEntity<List<Pais>> listar() {
        return ResponseEntity.ok(servicio.listar());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Pais> obtener(@PathVariable int id) {
        var paisBuscado = servicio.get(id);
        if (paisBuscado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(paisBuscado);
    }

    @PostMapping
    public ResponseEntity<Pais> agregar(@RequestBody Pais pais) {
        var paisCreado = servicio.agregar(pais);
        if (paisCreado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paisCreado);
    }

    @PutMapping
    public ResponseEntity<Pais> modificar(@RequestBody Pais pais) {
        var paisModificado = servicio.actualizar(pais);
        if (paisModificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(paisModificado);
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
