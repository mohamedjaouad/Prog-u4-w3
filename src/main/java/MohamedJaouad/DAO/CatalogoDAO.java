package MohamedJaouad.DAO;

import MohamedJaouad.Exception.NotFoundException;
import MohamedJaouad.entities.ElementiCatalogo;
import MohamedJaouad.entities.Libro;
import MohamedJaouad.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.UUID;

public class CatalogoDAO {
    private final EntityManager em;

    public CatalogoDAO(EntityManager em) {
        this.em = em;
    }
    public void save(ElementiCatalogo nuovoElemento) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        em.persist(nuovoElemento);
        transaction.commit();
        System.out.println("lelemento " + nuovoElemento + " e stato correttamente salvato");
    }
//    find by id\isbn
    public ElementiCatalogo findById(String id) {
        ElementiCatalogo found = em.find(ElementiCatalogo.class, UUID.fromString(id));

        if (found == null) throw new NotFoundException(id);

        return found;
    }
//    delete by isbn
    public void deleteByISBN(String isbn) {
        EntityTransaction t = em.getTransaction();
        t.begin();
        try {
            ElementiCatalogo found = em.createQuery(
                    "SELECT e FROM ElementiCatalogo e WHERE e.isbn = :isbn",
                    ElementiCatalogo.class
            ).setParameter("isbn", isbn).getSingleResult();
            em.remove(found);
            System.out.println("\nelemento rimosso: " + found);
        } catch (Exception ex) {
            System.out.println("\nnessun elemento trovato con ISBN: " + isbn);
        }
        t.commit();
    }
//    Find by anno
    public List<ElementiCatalogo> findByAnno(int anno) {
            TypedQuery<ElementiCatalogo> query = em.createQuery(
                    "SELECT e FROM ElementiCatalogo e WHERE e.annoPubblicazione = :anno",
                    ElementiCatalogo.class
            );
            query.setParameter("anno", anno);
            List<ElementiCatalogo> results = query.getResultList();
            if (results.isEmpty()) {
                System.out.println("\nnessun elemento trovato per anno: " + anno);
            } else {
                System.out.println("\ntrovati " + results.size() + " elementi per l'anno: " + anno);
            }
            return results;
    }
//    find by autore
    public List<Libro> findByAutore(String autore) {
            TypedQuery<Libro> query = em.createQuery(
                    "SELECT l FROM Libro l WHERE l.autore = :autore", Libro.class);
            query.setParameter("autore", autore);
            List<Libro> results = query.getResultList();
            if (results.isEmpty()) {
                System.out.println("\nnessun libro trovato per autore " + autore);
            } else {
                System.out.println("\n i libri trovati per autore " + autore );
                results.forEach(libro ->
                        System.out.println("\n" + libro.getTitolo())
                );
            }
            return results;
    }
    public List<ElementiCatalogo> findByTitolo(String titolo) {
            TypedQuery<ElementiCatalogo> query = em.createQuery(
                    "SELECT e FROM ElementiCatalogo e WHERE LOWER(e.titolo) LIKE LOWER(:titolo)", ElementiCatalogo.class);
            query.setParameter("titolo", titolo);
            List<ElementiCatalogo> results = query.getResultList();
            if (results.isEmpty()) {
                System.out.println("\nnessun elemento trovato con titolo " + titolo );
            } else {
                System.out.println("\ni elementi trovati con titolo  " + titolo );
                results.forEach(e ->
                        System.out.println("\n" + e.getTitolo())
                );
            }
            return results;
        }
    }





