package MohamedJaouad.entities;

import MohamedJaouad.Enums.Periodicita;
import jakarta.persistence.*;

@Entity
@Table(name = "rivista")
public class Rivista extends ElementiCatalogo{

    @Enumerated(EnumType.STRING)
    @Column(name = "periodicita", nullable = false)
    private Periodicita periodicita;

    public Rivista(){}

    public Rivista(String isbn, String titolo, Integer annoPubblicazione, Integer numeroPagine,
                   Periodicita periodicita) {
        super(isbn, titolo, annoPubblicazione, numeroPagine);
        this.periodicita = periodicita;
    }
    public Periodicita getPeriodicita() {
        return periodicita;
    }

    @Override
    public String toString() {
        return "Rivista{" +
                "periodicita=" + periodicita +
                '}';
    }
}
