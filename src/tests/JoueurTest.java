//package tests;
//import static org.junit.Assert.*;
//
//import jeu.Joueur;
//import jeu.Paquet;
//import jeu.Plateau;
//import org.junit.Before;
//import org.junit.Test;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//
//
//public class JoueurTest {
//    Joueur j;
//    @Before
//    public void initJoueur() throws Exception {
//        for (int i = 0; i<4; ++i) {
//            j = new Joueur();
//            j.initialiseNom();
//        }
//    }
//    @Test
//    public void testCompterJoueurs() throws Exception {
//        int nbrJoueurs = Joueur.compterJoueurs();
//        assertEquals(4, nbrJoueurs);
//    }
//    @Test
//    public void testListeJoueur() throws Exception {
//        ArrayList<String> listeJoueur = new ArrayList<>(Arrays.asList("John", "Paul", "George", "Ringo"));
//        assertEquals(listeJoueur, Joueur.listeJoueurs());
//    }
//
//    @Test
//    public void testPenalites() {
//        j.addPenalites(3);
//        j.addPenalites(6);
//        j.addPenalites(5);
//        j.addPenalites(4);
//        assertEquals(18, j.comptePenalites());
//        assertEquals(4, j.getPenalites());
//    }
//}
