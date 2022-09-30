package appli;
import jeu.*;
import java.util.ArrayList;

/** Application est une classe à part entière qui se sert des autres classes afin de faire marcher le code, c'est le programme principal.
 * Elle contient un certain nombre d'attributs qui sont principalement des objets d'autres classes tel que Paquet, Plateau etc.
 */
public class Application {
	private static Paquet paquet;
	private static Plateau plateau;
	private static ArrayList<Joueur> joueursTries;
	private static ArrayList<Joueur> ensembleJoueurs;
	private static EnsembleJoueurs joueurs;
	static int nbrJoueurs;
	/** Sert à initialiser la partie les attributs de la classe Application.
	 *
	 *
	 */
	@SuppressWarnings("unchecked")
	public static void initialisation() {
		try {
			joueurs = new EnsembleJoueurs();
		} catch (Exception e) {
			e.printStackTrace();
		}
		paquet = new Paquet();
    	plateau = new Plateau(paquet);
		nbrJoueurs = joueurs.getNbrJoueurs();
		ensembleJoueurs = joueurs.getEnsembleJoueurs();
		for (int i = 0; i<nbrJoueurs; ++i) ensembleJoueurs.get(i).ajouterCarteMain(paquet.distribueDixCartes());
		joueursTries = (ArrayList<Joueur>)ensembleJoueurs.clone();
	}
	/** Lance la trame d'une partie classique :
	 * 1. Initialisation
	 * 2. Affichage d'un message de bienvenue aux joueurs.
	 * 3. Différents affichages ainsi qu'une invitation à chaque joueur à jouer une carte ou saisir une série sur les 10 tours que composement la partie.
	 * 4. Affichage des scores
	 *
	 */
    public static void main(String[] args) {
    	initialisation();
    	try {
			System.out.println(joueurs);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
    	for (int i = 0; i<10; ++i) {
			for (int j = 0; j<nbrJoueurs; ++j) {
				System.out.println("A " + ensembleJoueurs.get(j).getNom() + " de jouer.");
				Console.pause();
				System.out.print(plateau);
				System.out.println(ensembleJoueurs.get(j).afficherMain());
				System.out.print("Saisissez votre choix : ");
				ensembleJoueurs.get(j).saisieCarte(plateau);
				Console.clearScreen();
			}
			Joueur.triJoueurParCartePosee(joueursTries);
			boolean b = plateau.carteRentreDansAucuneSerie(joueursTries);
			System.out.println(plateau.CartesPoseesToString(nbrJoueurs, joueursTries, b));
			if (b) {
				plateau.getPlateau().get(0).echangeCarte(joueursTries, plateau);
				plateau.placerCartePosee(joueursTries);
				System.out.println(plateau.CartesPoseesToString(nbrJoueurs, joueursTries, false));
			}
			else {
				plateau.placerCartePosee(joueursTries);
			}
	    	System.out.print(plateau);
	    	System.out.print(plateau.getPlateau().get(0).penalitesToString());
			plateau.getPlateau().get(0).supprimerJoueursPenalisees();
	    	plateau.supprimeLesCartesPosees();
    	}
		System.out.println("** Score final");
		ensembleJoueurs.sort(Joueur::compareTetesDeBoeufFinal);
		for (int i = 0; i<nbrJoueurs; ++i) {
			System.out.println(ensembleJoueurs.get(i).getNom() + " a ramassé " + ensembleJoueurs.get(i).comptePenalites() + " têtes de boeufs");
		}
    }
}
