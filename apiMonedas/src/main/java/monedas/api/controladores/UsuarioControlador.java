package monedas.api.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import monedas.api.dominio.Usuario;
import monedas.api.servicios.UsuarioServicio;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio servicio;

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {
        return ResponseEntity.ok(servicio.listar());
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable int id) {
        var usuarioBuscado = servicio.get(id);
        if (usuarioBuscado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioBuscado);
    }

    @PostMapping
    public ResponseEntity<Usuario> agregar(@RequestBody Usuario usuario) {
        var usuarioCreado = servicio.agregar(usuario);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(usuarioCreado);
    }

    @PutMapping
    public ResponseEntity<Usuario> modificar(@RequestBody Usuario usuario) {
        var usuarioModificado = servicio.actualizar(usuario);
        if (usuarioModificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioModificado);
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
