package MohamedJaouad.DAO;

import MohamedJaouad.Exception.NotFoundException;
import MohamedJaouad.entities.Prestito;
import MohamedJaouad.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;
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
    public List<Prestito> findPrestitiAttiviByTessera(String numeroTessera) {
        TypedQuery<Prestito> query = em.createQuery(
                "SELECT p FROM Prestito p " +
                        "WHERE p.utente.numeroTessera = :tessera AND p.dataRestituzioneEffettiva IS NULL", Prestito.class);
        query.setParameter("tessera", numeroTessera);
        List<Prestito> results = query.getResultList();

        if (results.isEmpty()) {
            System.out.println("\nnessun prestito attivo trovato per tessera: " + numeroTessera);
        } else {
            System.out.println("\nprestiti attivi per tessera " + numeroTessera);
            results.forEach(p ->
                    System.out.println("titolo "+ p.getElemento().getTitolo() + "\nInizio: " + p.getDataInizio() +
                            "  \nrestituzione prevista: " + p.getDataRestituzionePrevista())
            );
        }

        return results;
    }
    public List<Prestito> findPrestitiScaduti() {
            TypedQuery<Prestito> query = em.createQuery("SELECT p FROM Prestito p WHERE p.dataRestituzionePrevista < CURRENT_DATE AND p.dataRestituzioneEffettiva IS NULL", Prestito.class);
            List<Prestito> results = query.getResultList();
            if (results.isEmpty()) {
                System.out.println("\nnessun prestito scaduto trovato");
            } else {
                System.out.println("\nprestiti scaduti e non restituiti:");
                results.forEach(p ->
                        System.out.println("titolo" + p.getElemento().getTitolo() + " \nutente: " + p.getUtente().getNome() + " " + p.getUtente().getCognome() +
                                " \nscadenza: " + p.getDataRestituzionePrevista())
                );
            }
            return results;
    }

}
