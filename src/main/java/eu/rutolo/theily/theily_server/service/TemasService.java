package eu.rutolo.theily.theily_server.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eu.rutolo.theily.theily_server.model.Tema;
import eu.rutolo.theily.theily_server.model.TemaDiario;
import eu.rutolo.theily.theily_server.model.repo.TemaDiarioRepo;
import eu.rutolo.theily.theily_server.model.repo.TemaRepo;
import eu.rutolo.theily.theily_server.service.exception.NoDataException;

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
        List<Tema> temas = getAllTemas();
        if (temas.isEmpty()) {
            throw new NoDataException("No hay temas disponibles");
        }
        Tema t = temas.get(new Random().nextInt(temas.size()));
        return temaDiarioRepo.save(new TemaDiario(t, LocalDate.now()));
    }

    public void saveTemas(List<Tema> temas) {
        for (Tema t : temas) {
            t.validar();
            t.setId(UUID.randomUUID());
            temaRepo.save(t);
        }
    }

    public List<Tema> getAllTemas() {
        return temaRepo.findAll();
    }

    public List<TemaDiario> getAllTemasDiarios() {
        ArrayList<TemaDiario> result = new ArrayList<>();
        temaDiarioRepo.findAllByOrderByFecha().forEach(result::add);
        return result;
    }

    public TemaDiario saveTemaDiario(TemaDiario temaDiario) {
        if (!temaRepo.existsById(temaDiario.getTema().getId())) {
            throw new NoDataException("El tema especificado no existe");
        }
        return temaDiarioRepo.save(temaDiario);
    }
}
