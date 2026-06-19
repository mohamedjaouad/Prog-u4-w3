package MohamedJaouad.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "libro")
public class Libro extends ElementiCatalogo {

    @Column(name = "autore", nullable = false)
    private String autore;

    @Column(name = "genere")
    private String genere;

    public Libro(){}

    public Libro(String isbn, String titolo, Integer annoPubblicazione, Integer numeroPagine,
                 String autore, String genere) {
        super(isbn, titolo, annoPubblicazione, numeroPagine);
        this.autore = autore;
        this.genere = genere;
    }

    public String getAutore() {
        return autore;
    }

    public String getGenere() {
        return genere;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "autore='" + autore + '\'' +
                ", genere='" + genere + '\'' +
                '}';
    }
}
