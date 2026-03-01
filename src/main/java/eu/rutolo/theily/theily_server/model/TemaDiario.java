package eu.rutolo.theily.theily_server.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Clase que define el tema diario.
 */
@Data
@Entity
@AllArgsConstructor  // Creo que le hace falta al hibernate
public class TemaDiario {

    @Id
    private final LocalDate fecha;
    @ManyToOne
    private Tema tema;

    public TemaDiario(Tema tema) {
        this.tema = tema;
        this.fecha = LocalDate.now();
    }

    public TemaDiario(Tema tema, LocalDate fecha) {
        this.tema = tema;
        this.fecha = fecha;
    }

}
