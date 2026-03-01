package eu.rutolo.theily.theily_server.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Los posibles temas del día.
 */
@Data
@Entity
@AllArgsConstructor
public class Tema {

    @Id
    private final UUID id;
    private final String nombre;
    private String descripcion;

    public Tema(String nombre) {
        this.id = UUID.randomUUID();
        this.nombre = nombre;
    }
}
