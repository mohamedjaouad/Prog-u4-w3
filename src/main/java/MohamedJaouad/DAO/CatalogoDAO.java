package MohamedJaouad.DAO;

import MohamedJaouad.Exception.NotFoundException;
import MohamedJaouad.entities.ElementiCatalogo;
import MohamedJaouad.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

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
    public ElementiCatalogo findById(String id) {
        ElementiCatalogo found = em.find(ElementiCatalogo.class, UUID.fromString(id));

        if (found == null) throw new NotFoundException(id);

        return found;
    }
}
