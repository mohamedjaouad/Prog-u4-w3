package MohamedJaouad.entities;

import jakarta.persistence.*;
import java.util.UUID;
@Entity
@Table(name = "catalogo")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class ElementiCatalogo {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "isbn", nullable = false, unique = true)
    private String isbn;

    @Column(name = "titolo", nullable = false)
    private String titolo;

    @Column(name = "anno_pubblicazione", nullable = false)
    private Integer annoPubblicazione;

    @Column(name = "numero_pagine", nullable = false)
    private Integer numeroPagine;

    public ElementiCatalogo(){}

    public ElementiCatalogo(String isbn, String titolo, Integer annoPubblicazione, Integer numeroPagine) {
        this.isbn = isbn;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.numeroPagine = numeroPagine;
    }
    public UUID getId() {
        return id;
    }
    public String getTitolo() {
        return titolo;
    }
    public String getIsbn() {
        return isbn;
    }
    public Integer getAnnoPubblicazione() {
        return annoPubblicazione;
    }
    public Integer getNumeroPagine() {
        return numeroPagine;
    }

    @Override
    public String toString() {
        return "ElementiCatalogo{" +
                "id=" + id +
                ", isbn='" + isbn + '\'' +
                ", titolo='" + titolo + '\'' +
                ", annoPubblicazione=" + annoPubblicazione +
                ", numeroPagine=" + numeroPagine +
                '}';
    }
}
