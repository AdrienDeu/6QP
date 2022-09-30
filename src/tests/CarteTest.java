package tests;
import static org.junit.Assert.*;
import jeu.Carte;
import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
public class CarteTest {
    private static final int NBR_CARTES = 104;
    private final ArrayList<Carte> paquet = new ArrayList<>();

    @Before
    public void initPaquet() {
        for (int i = 0; i<NBR_CARTES; ++i) {
            Carte c = new Carte();
            paquet.add(c);
        }
    }
    @Test
    public void testCarteIteree() {
        for (int i = 0; i<NBR_CARTES; ++i) {
            for (int j = 0; j<i; ++j) {
                assertNotEquals(paquet.get(j).getValeurNumerique(), paquet.get(i).getValeurNumerique());
            }
        }
    }

    @Test
    public void calculTetesDeBoeufs() {
        assertEquals(paquet.get(0).getNombreTetesDeBoeuf(), 1);
        assertEquals(paquet.get(4).getNombreTetesDeBoeuf(), 2);
        assertEquals(paquet.get(54).getNombreTetesDeBoeuf(), 7);
        assertEquals(paquet.get(44).getNombreTetesDeBoeuf(), 2);
        assertEquals(paquet.get(39).getNombreTetesDeBoeuf(), 3);
        assertEquals(paquet.get(43).getNombreTetesDeBoeuf(), 5);
        assertEquals(paquet.get(42).getNombreTetesDeBoeuf(), 1);
        assertEquals(paquet.get(99).getNombreTetesDeBoeuf(), 3);
        assertEquals(paquet.get(103).getNombreTetesDeBoeuf(), 1);
    }
}