package eu.rutolo.theily.theily_server.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eu.rutolo.theily.theily_server.model.Tema;
import eu.rutolo.theily.theily_server.model.TemaDiario;
import eu.rutolo.theily.theily_server.model.repo.TemaDiarioRepo;
import eu.rutolo.theily.theily_server.model.repo.TemaRepo;

@Service
public class TemasService {

    @Autowired
    private TemaRepo temaRepo;

    @Autowired
    private TemaDiarioRepo temaDiarioRepo;

    public TemaDiario getTemaDelDia() {
        TemaDiario tema = temaDiarioRepo.findByFecha(LocalDate.now());
        if (tema == null) {
            return generarTemaDiario();
        }
        return tema;
    }

    private TemaDiario generarTemaDiario() {
        List<Tema> temas = temaRepo.findAll();
        if (temas.isEmpty()) {
            throw new RuntimeException("No hay temas disponibles");
        }
        Tema t = temas.get(new Random().nextInt(temas.size()));  
        return temaDiarioRepo.save(new TemaDiario(t, LocalDate.now()));
    }
}
