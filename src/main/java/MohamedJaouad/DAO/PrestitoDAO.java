package MohamedJaouad.DAO;

import MohamedJaouad.entities.Prestito;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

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
}
