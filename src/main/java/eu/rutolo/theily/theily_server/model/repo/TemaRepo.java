package eu.rutolo.theily.theily_server.model.repo;

import java.util.List;
import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import eu.rutolo.theily.theily_server.model.Tema;

public interface TemaRepo extends CrudRepository<Tema, UUID> {

    List<Tema> findAll();
}
