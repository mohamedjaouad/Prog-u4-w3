package MohamedJaouad.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name="prestito")
public class Prestito {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "data_inizio", nullable = false)
    private LocalDate dataInizio;

    @Column(name = "data_restituzione_prevista", nullable = false)
    private LocalDate dataRestituzionePrevista;

    @Column(name = "data_restituzione_effettiva")
    private LocalDate dataRestituzioneEffettiva;

    @ManyToOne()
    @JoinColumn(name = "utente_id", nullable = false)
    private Utente utente;

    @ManyToOne()
    @JoinColumn(name = "catalogo_id", nullable = false)
    private ElementiCatalogo elemento;

    public Prestito(){}

    public Prestito(Utente utente, ElementiCatalogo elemento, LocalDate dataInizio) {
        this.utente = utente;
        this.elemento = elemento;
        this.dataInizio = dataInizio;
        this.dataRestituzionePrevista = dataInizio.plusDays(30);
    }



    public UUID getId() {
        return id;
    }

    public Utente getUtente() {
        return utente;
    }
    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public ElementiCatalogo getElemento() {
        return elemento;
    }
    public LocalDate getDataRestituzionePrevista() {
        return dataRestituzionePrevista;
    }
    public LocalDate getDataRestituzioneEffettiva() {
        return dataRestituzioneEffettiva;
    }



    @Override
    public String toString() {
        return "Prestito{" +
                "id=" + id +
                ", dataInizio=" + dataInizio +
                ", dataRestituzionePrevista=" + dataRestituzionePrevista +
                ", dataRestituzioneEffettiva=" + dataRestituzioneEffettiva +
                ", utente=" + utente +
                ", elemento=" + elemento +
                '}';
    }


}
