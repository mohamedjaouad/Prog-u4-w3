package MohamedJaouad.DAO;

import MohamedJaouad.Exception.NotFoundException;
import MohamedJaouad.entities.Prestito;
import MohamedJaouad.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.UUID;

public class PrestitoDAO {
    private final EntityManager em;

    public PrestitoDAO(EntityManager em) {
        this.em = em;
    }

    public void save(Prestito nuovoPrestito) {
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();

        em.persist(nuovoPrestito);

        transaction.commit();

        System.out.println("il prestito " + nuovoPrestito + " e stato salvato correttamente ");
    }
    public Prestito findById(String id) {
        Prestito found = em.find(Prestito.class, UUID.fromString(id));

        if (found == null) throw new NotFoundException(id);

        return found;
    }
}
