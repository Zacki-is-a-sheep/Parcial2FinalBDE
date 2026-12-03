package monedas.api.controladores;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import monedas.api.dominio.CambioMoneda;
import monedas.api.servicios.CambioMonedaServicio;

@RestController
@RequestMapping("/api/cambiosmoneda")
public class CambioMonedaControlador {

    @Autowired
    private CambioMonedaServicio servicio;

    @GetMapping
    public ResponseEntity<List<CambioMoneda>> listar() {
        return ResponseEntity.ok(servicio.listar());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CambioMoneda> obtener(@PathVariable int id) {
        var cambioBuscado = servicio.get(id);
        if (cambioBuscado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cambioBuscado);
    }

    @GetMapping("/pormoneda/{idMoneda}")
    public ResponseEntity<List<CambioMoneda>> obtenerPorMonedaYFechas(
            @PathVariable int idMoneda,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return ResponseEntity.ok(servicio.obtenerPorMonedaYFechas(idMoneda, fechaInicio, fechaFin));
    }

    @PostMapping
    public ResponseEntity<CambioMoneda> agregar(@RequestBody CambioMoneda cambioMoneda) {
        var cambioCreado = servicio.agregar(cambioMoneda);
        if (cambioCreado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cambioCreado);
    }

    @PutMapping
    public ResponseEntity<CambioMoneda> modificar(@RequestBody CambioMoneda cambioMoneda) {
        var cambioModificado = servicio.actualizar(cambioMoneda);
        if (cambioModificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cambioModificado);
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
