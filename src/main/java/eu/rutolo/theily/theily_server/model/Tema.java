package eu.rutolo.theily.theily_server.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Los posibles temas del día.
 */
@Data
@Entity
@NoArgsConstructor
public class Tema {

    @Id
    private UUID id;
    private String nombre;
    private String descripcion;

    public Tema(String nombre) {
        this(nombre, "");
    }

    public Tema(String nombre, String descripcion) {
        this.id = UUID.randomUUID();
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public void validar() throws IllegalArgumentException {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del tema es obligatorio");
        }
    }
}
