package fr.demo.bibliotheque;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LivreTest {

    @Test
    void creationValide() {
        var livre = new Livre("978-2070368228", "L'Etranger", "Albert Camus", 1942);
        assertEquals("Albert Camus", livre.auteur());
    }

    @Test
    void anneeNegativeRefusee() {
        assertThrows(IllegalArgumentException.class, () -> new Livre("1", "T", "A", -1));
    }

    @Test
    void isbnNullRefuse() {
        assertThrows(NullPointerException.class, () -> new Livre(null, "T", "A", 2000));
    }
}
