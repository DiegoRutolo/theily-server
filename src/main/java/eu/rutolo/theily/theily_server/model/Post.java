package eu.rutolo.theily.theily_server.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Un post relacionado con el tema del día.
 */
@Data
@Entity
@NoArgsConstructor
public class Post {

    @Id
    private UUID id;
    @ManyToOne
    private TemaDiario tema;
    private String contenido;
    @ManyToOne
    private Usuario autor;

    public Post(TemaDiario tema, String contenido) {
        this.id = UUID.randomUUID();
        this.tema = tema;
        this.contenido = contenido;
    }

}
