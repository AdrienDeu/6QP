package jeu;
import java.util.Collections;
import java.util.ArrayList;
/** Sert à stocker l'ensemble des 104 cartes.
 *
 */
public class Paquet {
    static private final int NBR_CARTES_MAX = 104;
    private static ArrayList<Carte> paquet;

    /**
     * Constructeur du paquet
     */
    public Paquet() {
    	paquet = new ArrayList<>();
    	initialisation();
    }

    /** Initialise les 104 cartes et les ajoute au paquet.
     * Dans un second temps mélange le paquet
     */
    private void initialisation() {
        for (int j = 0; j<NBR_CARTES_MAX; ++j) {
            Carte c = new Carte();
        	paquet.add(c);
            Collections.shuffle(paquet);
        }
    }


    /** Permet de distribuer 10 cartes dans l'initialisation du main
     * @return une ArrayList de 10 cartes
     */
    public ArrayList<Carte> distribueDixCartes() {
    	ArrayList<Carte> arrayDeCartes = new ArrayList<>();
    	for (int i = 0; i<10; ++i) {
    		arrayDeCartes.add(paquet.get(0));
    		paquet.remove(0);
    	}
    	return arrayDeCartes;
    }

    /** Utile pour initialiser les séries
     * @param index de la carte à ajouter (souvent 0)
     * @return la carte piochée dans le paquet
     */
    public Carte ajouteCarte(int index) {
        Carte c = paquet.get(index);
        paquet.remove(index);
        return c;
    }

}


