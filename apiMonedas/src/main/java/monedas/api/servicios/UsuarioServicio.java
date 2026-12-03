package monedas.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.Usuario;
import monedas.api.repositorios.UsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public List<Usuario> listar() {
        return usuarioRepositorio.findAll();
    }

    public Usuario get(int id) {
        return usuarioRepositorio.findById(id).orElse(null);
    }

    public Usuario agregar(Usuario usuario) {
        usuario.setId(0);
        return usuarioRepositorio.save(usuario);
    }

    public Usuario actualizar(Usuario usuario) {
        var usuarioModificar = get(usuario.getId());
        if (usuarioModificar == null) {
            return null;
        }
        return usuarioRepositorio.save(usuario);
    }

    public boolean eliminar(int id) {
        try {
            if (usuarioRepositorio.existsById(id)) {
                usuarioRepositorio.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception ex) {
            return false;
        }
    }
}
