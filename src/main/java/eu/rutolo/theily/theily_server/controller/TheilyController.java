package eu.rutolo.theily.theily_server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import eu.rutolo.theily.theily_server.service.TemasService;



@RestController
public class TheilyController {

    @Autowired
    private TemasService temasService;
    
    @GetMapping("/tema")
    public String tema() {
        return temasService.getTemaDelDia().toString();
    }
    
}
