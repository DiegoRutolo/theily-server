package eu.rutolo.theily.theily_server.model.repo;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

import eu.rutolo.theily.theily_server.model.Post;

public interface PostRepo extends CrudRepository<Post, UUID> {

}
