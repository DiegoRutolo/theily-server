package eu.rutolo.theily.theily_server.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase que define el tema diario.
 */
@Data
@Entity
@NoArgsConstructor
public class TemaDiario {

    @Id
    private LocalDate fecha;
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
