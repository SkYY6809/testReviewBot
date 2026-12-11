package fr.demo.bibliotheque;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PenaliteCalculateurTest {

    @Test
    void pasDeRetardPasDePenalite() {
        assertEquals(0.0, PenaliteCalculateur.penalite(0));
    }

    @Test
    void penaliteParJour() {
        assertEquals(2.5, PenaliteCalculateur.penalite(5));
    }

    @Test
    void penalitePlafonnee() {
        assertEquals(15.0, PenaliteCalculateur.penalite(100));
    }
}
