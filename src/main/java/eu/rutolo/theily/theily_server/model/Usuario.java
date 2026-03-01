package eu.rutolo.theily.theily_server.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Entity
@AllArgsConstructor // Creo que le hace falta al hibernate
public class Usuario {

    @Id
    private UUID id;
    private String nombre;
}
