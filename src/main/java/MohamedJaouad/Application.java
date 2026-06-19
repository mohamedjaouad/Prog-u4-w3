package MohamedJaouad;

import MohamedJaouad.DAO.CatalogoDAO;
import MohamedJaouad.DAO.PrestitoDAO;
import MohamedJaouad.DAO.UtenteDAO;
import MohamedJaouad.Enums.Periodicita;
import MohamedJaouad.Exception.NotFoundException;
import MohamedJaouad.entities.Libro;
import MohamedJaouad.entities.Prestito;
import MohamedJaouad.entities.Rivista;
import MohamedJaouad.entities.Utente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;
import java.util.List;


public class Application {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("Prog-u4-w3");
    public static void main(String[] args) {
        EntityManager em = entityManagerFactory.createEntityManager();

        UtenteDAO utenteDAO = new UtenteDAO(em);
        CatalogoDAO catalogoDAO = new CatalogoDAO(em);
        PrestitoDAO prestitoDAO = new PrestitoDAO(em);

        Utente u1 = new Utente("Marco", "Gentili",
                LocalDate.of(1992, 4, 10), "T2001");

        Utente u2 = new Utente("Elena", "Riva",
                LocalDate.of(1985, 12, 1), "T2002");

        Libro l1 = new Libro(
                "9780441172719",
                "Dune",
                1965,
                688,
                "Frank Herbert",
                "Fantascienza"
        );

        Rivista r1 = new Rivista(
                "9779876543210",
                "Wired Italia",
                2024,
                110,
                Periodicita.MENSILE
        );
//        utenteDAO.save(u1);
//         utenteDAO.save(u2);
//        catalogoDAO.save(l1);
//        catalogoDAO.save(r1);

        Utente u1DB = null;
        Utente u2DB = null;
        Libro l1DB = null;
        Rivista r1DB = null;
        try {
            u1DB = utenteDAO.findById("49c2fbf0-55ae-4a6f-a234-cc57edf2eb87");
            u2DB = utenteDAO.findById("e267a5b6-f39b-4528-9c8a-bfe41a440c6b");

            l1DB = (Libro) catalogoDAO.findById("7788c04b-a74d-450a-9cc6-e9025484738c");
            r1DB = (Rivista) catalogoDAO.findById("4d15d965-c802-458e-85d6-adeeeaa96622");

        } catch (NotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        Prestito pr1 = new Prestito(
                u1DB,
                l1DB,
                LocalDate.now()
        );

        Prestito pr2 = new Prestito(
                u2DB,
                r1DB,
                LocalDate.now()
        );
//        prestitoDAO.save(pr1);
//        prestitoDAO.save(pr2);
        try {
            Prestito test = prestitoDAO.findById("9a1661cd-867f-4deb-ab9f-9018cf307cb3");

            Utente u = test.getUtente();
            System.out.println("utente: " + u.getNome() + " " + u.getCognome());

            System.out.println("ha preso in prestito: " + test.getElemento().getTitolo());
            System.out.println("data inizio: " + test.getDataInizio());
            System.out.println("Restituzione prevista: " + test.getDataRestituzionePrevista());

        } catch (NotFoundException ex) {
            System.out.println(ex.getMessage());
        }
        catalogoDAO.deleteByISBN("\n978044117271");

        catalogoDAO.findByAnno(2024);

        catalogoDAO.findByAutore("Frank Herbert");

        catalogoDAO.findByTitolo("wired italia");

        List<Prestito> prestitiAttivi = prestitoDAO.findPrestitiAttiviByTessera("T2001");

        List<Prestito> prestitiScaduti = prestitoDAO.findPrestitiScaduti();
    }

}
