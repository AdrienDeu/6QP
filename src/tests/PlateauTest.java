package tests;
import static org.junit.Assert.*;

import jeu.Carte;
import jeu.Paquet;
import jeu.Plateau;
import org.junit.Before;
import org.junit.Test;
public class PlateauTest {
    Paquet q;
    Plateau p;
    @Before
    public void initialisation() {
        q = new Paquet();
        p = new Plateau(q);
    }
    @Test
    public void testNbrSeries() {
        assertEquals(4, p.getPlateau().size());
    }
}
