package eu.rutolo.theily.theily_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import eu.rutolo.theily.theily_server.model.Tema;
import eu.rutolo.theily.theily_server.model.TemaDiario;
import eu.rutolo.theily.theily_server.service.TemasService;






@RestController
public class TheilyController {

    @Autowired
    private TemasService temasService;
    
    @GetMapping("/tema/all")
    public List<Tema> getAllTemas() {
        return temasService.getAllTemas();
    }
    
    @PostMapping("/tema/new")
    public String postTema(@RequestBody List<Tema> tema) {
        temasService.saveTemas(tema);
        return "OK";
    }

    @PostMapping("/tema/fecha")
    public TemaDiario postTemaParaFecha(@RequestBody TemaDiario temaDiario) {
        return temasService.saveTemaDiario(temaDiario);
    }

    @GetMapping("/tema/diario")
    public String tema() {
        return temasService.getTemaDelDia().toString();
    }
    @GetMapping("/tema/diario/all")
    public List<TemaDiario> getMethodName() {
        return temasService.getAllTemasDiarios();
    }
    
    
}
