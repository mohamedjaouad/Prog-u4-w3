package MohamedJaouad.DAO;

import MohamedJaouad.entities.ElementiCatalogo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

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
}
