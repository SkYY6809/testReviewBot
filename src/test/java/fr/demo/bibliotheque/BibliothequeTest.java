package fr.demo.bibliotheque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BibliothequeTest {

    private static final LocalDate DEBUT = LocalDate.of(2026, 1, 5);

    private Bibliotheque bibliotheque;

    @BeforeEach
    void setUp() {
        bibliotheque = new Bibliotheque();
        bibliotheque.ajouterLivre(new Livre("A", "Germinal", "Emile Zola", 1885));
        bibliotheque.ajouterLivre(new Livre("B", "Nana", "Emile Zola", 1880));
        bibliotheque.ajouterLivre(new Livre("C", "Le Horla", "Guy de Maupassant", 1887));
        bibliotheque.ajouterLivre(new Livre("D", "Bel-Ami", "Guy de Maupassant", 1885));
        bibliotheque.inscrire(new Membre(1, "Alice"));
    }

    @Test
    void emprunterUnLivreDisponible() {
        var emprunt = bibliotheque.emprunter(1, "A", DEBUT);
        assertEquals(DEBUT.plusDays(Emprunt.DUREE_JOURS), emprunt.dateRetour());
        assertTrue(bibliotheque.estEmprunte("A"));
    }

    @Test
    void emprunterUnLivreDejaEmprunteEchoue() {
        bibliotheque.emprunter(1, "A", DEBUT);
        assertThrows(IllegalStateException.class, () -> bibliotheque.emprunter(1, "A", DEBUT));
    }

    @Test
    void emprunterAuDelaDeLaLimiteEchoue() {
        bibliotheque.emprunter(1, "A", DEBUT);
        bibliotheque.emprunter(1, "B", DEBUT);
        bibliotheque.emprunter(1, "C", DEBUT);
        assertThrows(IllegalStateException.class, () -> bibliotheque.emprunter(1, "D", DEBUT));
    }

    @Test
    void rendreALHeureNeCoutteRien() {
        bibliotheque.emprunter(1, "A", DEBUT);
        assertEquals(0.0, bibliotheque.rendre("A", DEBUT.plusDays(10)));
        assertFalse(bibliotheque.estEmprunte("A"));
    }

    @Test
    void rendreEnRetardCoute() {
        bibliotheque.emprunter(1, "A", DEBUT);
        var retour = DEBUT.plusDays(Emprunt.DUREE_JOURS + 4);
        assertEquals(2.0, bibliotheque.rendre("A", retour));
    }

    @Test
    void rechercherParAuteur() {
        assertEquals(2, bibliotheque.rechercherParAuteur("zola").size());
    }

    @Test
    void titreLePlusAncien() {
        assertEquals("Nana", bibliotheque.titreLePlusAncien());
    }

    @Test
    void nombreDeLivres() {
        assertEquals(4, bibliotheque.nombreDeLivres());
    }
}
