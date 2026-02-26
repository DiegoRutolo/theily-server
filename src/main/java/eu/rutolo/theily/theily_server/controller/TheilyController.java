package eu.rutolo.theily.theily_server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TheilyController {

    @GetMapping("/hola")
    public String getMethodName(@RequestParam(required = false) String nombre) {
        System.out.println("Saludo recibido: " + nombre);
        return nombre != null && !nombre.isEmpty() ? "Hola " + nombre : "Hola Mundo";
    }
    
}
