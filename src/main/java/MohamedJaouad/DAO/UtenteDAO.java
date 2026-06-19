package MohamedJaouad.DAO;

import MohamedJaouad.Exception.NotFoundException;
import MohamedJaouad.entities.ElementiCatalogo;
import MohamedJaouad.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class UtenteDAO {
    private final EntityManager em;

    public UtenteDAO(EntityManager em) {
        this.em = em;
    }
    public void save(Utente nuovoUtente) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        em.persist(nuovoUtente);
        transaction.commit();
        System.out.println("lutente " + nuovoUtente + " e stato salvato correttamente ");
    }
    public Utente findById(String id) {
        Utente found = em.find(Utente.class, UUID.fromString(id));

        if (found == null) throw new NotFoundException(id);

        return found;
    }
}
