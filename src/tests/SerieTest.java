package tests;
import static org.junit.Assert.*;

import jeu.Joueur;
import jeu.Paquet;
import jeu.Plateau;
import jeu.Serie;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
public class SerieTest {
    public Paquet q;
    @Before
    public void initSerieTest() {
        q = new Paquet();
    }
    @Test
    public void testConstructeurSerie() {
        Serie s = new Serie(q);
        assertNotEquals(s.size(), 0);
    }
}