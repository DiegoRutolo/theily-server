package eu.rutolo.theily.theily_server.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eu.rutolo.theily.theily_server.model.Usuario;
import eu.rutolo.theily.theily_server.model.repo.UsuarioRepo;
import eu.rutolo.theily.theily_server.service.exception.NotFoundException;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepo usuarioRepo;

    public void createUsuario(Usuario usuario) {
        if (usuarioRepo.existsById(usuario.getUsername())) {
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }
        usuarioRepo.save(usuario);
    }

    public Usuario getUsuario(String username) {
        return usuarioRepo.findById(username)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
    }

    public Iterable<Usuario> getAllUsuarios() {
        return usuarioRepo.findAll();
    }
}
