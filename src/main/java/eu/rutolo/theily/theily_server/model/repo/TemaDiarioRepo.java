package eu.rutolo.theily.theily_server.model.repo;

import java.time.LocalDate;

import org.springframework.data.repository.CrudRepository;

import eu.rutolo.theily.theily_server.model.TemaDiario;


public interface TemaDiarioRepo extends CrudRepository<TemaDiario, LocalDate> {

    TemaDiario findByFecha(LocalDate fecha);

    Iterable<TemaDiario> findAllByOrderByFecha();

}
