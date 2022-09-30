package tests;
import static org.junit.Assert.*;

import jeu.Carte;
import jeu.Paquet;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;

public class PaquetTest {
    Paquet q;
    @Before
    public void init() {
        q = new Paquet();
    }
    @Test
    public void testDistribueDixCartes() {
        ArrayList<Carte> distribution;
        distribution = q.distribueDixCartes();
        assertEquals(10, distribution.size());
    }
    @Test
    public void testDistribueCartesDifferentes() {
        ArrayList<Carte> distribution;
        distribution = q.distribueDixCartes();
        for (int i = 0; i<10; ++i) {
            for (int j = 0; j<i; ++j) {
                assertNotSame(distribution.get(i), distribution.get(j));
            }
        }
    }
    @Test
    public void testAjouteCarte() {
        Carte c = q.ajouteCarte(0);
        assertNotEquals(c, null);
    }
}

