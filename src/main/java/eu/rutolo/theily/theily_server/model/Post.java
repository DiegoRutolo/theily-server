package eu.rutolo.theily.theily_server.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Un post relacionado con el tema del día.
 */
@Data
@Entity
@AllArgsConstructor // Creo que le hace falta al hibernate
public class Post {

    @Id
    private final UUID id;
    @ManyToOne
    private final TemaDiario tema;
    private String contenido;
    @ManyToOne
    private Usuario autor;

    public Post(TemaDiario tema, String contenido) {
        this.id = UUID.randomUUID();
        this.tema = tema;
        this.contenido = contenido;
    }

}
