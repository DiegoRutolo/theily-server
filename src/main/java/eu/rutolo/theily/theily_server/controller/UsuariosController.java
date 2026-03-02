package eu.rutolo.theily.theily_server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import eu.rutolo.theily.theily_server.model.Usuario;
import eu.rutolo.theily.theily_server.service.UsuarioService;



@RestController
public class UsuariosController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Crear un nuevo usuario
     */
    @PostMapping("/user/new")
    @ResponseStatus(HttpStatus.CREATED)
    public void crearUsuario(@RequestBody Usuario usuario) {
        usuarioService.createUsuario(usuario);
    }
    
    @GetMapping("/user/{username}")
    public Usuario getUsuario(@PathVariable String username) {
        return usuarioService.getUsuario(username);
    }

    @GetMapping("/user/all")
    public Iterable<Usuario> getAllUsuarios() {
        return usuarioService.getAllUsuarios();
    }

}
