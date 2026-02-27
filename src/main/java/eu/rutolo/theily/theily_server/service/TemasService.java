package eu.rutolo.theily.theily_server.service;

import org.springframework.stereotype.Service;

import eu.rutolo.theily.theily_server.model.Tema;

@Service
public class TemasService {

    public Tema getTemaDelDia() {
        return new Tema("Comidas");
    }
}
