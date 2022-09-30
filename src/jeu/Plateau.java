package jeu;
import java.util.ArrayList;

/** Sert à stocker les séries, les cartes posées, et effectuer toutes les actions relatives au plateau.
 *
 */
public class Plateau {
	private static final int NBR_SERIES = 4;
	private static ArrayList<Serie> plateau;
	private static ArrayList<Carte> cartePosee;

	/** Constructeur servant à initialiser les ArrayLists contenues dans la classe
	 *
	 */
	public Plateau(Paquet paquet) {
		plateau = new ArrayList<>();
		cartePosee = new ArrayList<>();
		initialisation(paquet);
	}

	/**
	 * @return l'ArrayList plateau
	 */
	public ArrayList<Serie> getPlateau() {
		return plateau;
	}

	/** Sert à initialiser les séries dans le constructuer.
	 */
	public void initialisation(Paquet paquet) {
		for (int i =0; i<NBR_SERIES; ++i) {
			Serie s = new Serie(paquet);
			plateau.add(s);
		}
	}

	/**
	 * supprime les cartes posées
	 */
	public void supprimeLesCartesPosees() {
		cartePosee.clear();
	}

	/** Ajoute la carte jouée aux cartes posées sur le plateau
	 * @param c carte entrée par l'utilisateur
	 */
	public void ajouteCartePosee(Carte c) {
		cartePosee.add(c);
	}

	/**
	 * tri les cartes posées en fonction de leur valeur numérique.
	 */
	public static void triCartePosee() {
		cartePosee.sort(Carte::compareValeurNumerique);
	}

	/** supprime la carte parmis les cartes posées
	 * @param index de la carte à supprimer
	 */
	public void supprimeUneCartePosee(int index) {
		cartePosee.remove(index);
	}



	/** Sert à créer un StringBuilder des cartes posées
	 * @param nbrJoueurs permet de connaitre les itérations afin d'afficher toutes les cartes posées
	 * @param ensembleDeJoueurs permet de connaitre la carte jouée pour chaque joueur
	 * @return une string des cartes posées pour chaque joueur
	 */
    public String CartesPoseesToString(int nbrJoueurs, ArrayList<Joueur> ensembleDeJoueurs, boolean b) {
    	StringBuilder cartesPosees = new StringBuilder();
    	cartesPosees.append("Les cartes ");
    	for (int i = 0; i<nbrJoueurs; ++i) {
    		if (i != nbrJoueurs-1) {
    			cartesPosees.append(ensembleDeJoueurs.get(i).getCarteJouee().getValeurNumerique()).append(" (").append(ensembleDeJoueurs.get(i).getNom()).append("), ");
    		}
    		else {
    			cartesPosees.append(ensembleDeJoueurs.get(i).getCarteJouee().getValeurNumerique()).append(" (").append(ensembleDeJoueurs.get(i).getNom()).append(")");
    		}
    	}
    	if (!b) {
    		cartesPosees.append(" ont été posées.");
    	}
    	else {
    		cartesPosees.append(" vont être posées.");
    	}
    	return cartesPosees.toString();
    }

	/** Sert à créer une représentation de l'objet.
	 * @return La chaîne de caractères permettant l'affichage du plateau.
	 */
	public String toString() {
		StringBuilder ensembleSerie = new StringBuilder();
    	for (int i = 0; i<NBR_SERIES; ++i) {
			ensembleSerie.append("- série n° ").append(i + 1).append(" : ");
    		for (int j = 0; j< plateau.get(i).size(); ++j) {
				if (j != plateau.get(i).size()-1) {
					ensembleSerie.append(plateau.get(i).get(j)).append(", ");
				}
				else {
					ensembleSerie.append(plateau.get(i).get(j)).append("\n");
				}
    		}
    	}
    	return ensembleSerie.toString();
	}

	/** Cherche si la carte de valeur la plus faible rentre dans une série ou non
	 * @param ensembleDeJoueurs l'ensemble des joueurs déjà triés par la valeur numérique de la carte jouée
	 * @return un booléen
	 */
	public boolean carteRentreDansAucuneSerie(ArrayList<Joueur> ensembleDeJoueurs) {
		for (int j = 0; j<NBR_SERIES; ++j) {
			if (ensembleDeJoueurs.get(0).getCarteJouee().getValeurNumerique()>plateau.get(j).get(plateau.get(j).size()-1).getValeurNumerique()) {
				return false;
			}
		}
		return true;
	}

	/** Trouve la bonne série dans laquelle placer une carte
	 * @param index carte parmis l'ArrayList de cartes posées triée
	 * @return l'index de l'ArrayList de série
	 */
    private int trouveBonneSerie(int index) {
    	int difference;
		int saveDifference = 104;
		int minIndex = -1;
		for (int j = 0; j<NBR_SERIES; ++j) {
			difference = cartePosee.get(index).getValeurNumerique() - plateau.get(j).get(plateau.get(j).size()-1).getValeurNumerique();
			if (difference<saveDifference && 0 < difference) {
				saveDifference = difference;
				minIndex = j;
			}
		}
		return minIndex;
    }

	/** Place toutes les cartes posées dans la bonne série et vérifie que la série dans laquelle la carte a été placée a une taille inférieure à 5
	 * @param ensembleDeJoueurs permet d'appeler la fonction rétablir taille séries.
	 */
	public void placerCartePosee(ArrayList<Joueur> ensembleDeJoueurs) {
		int nbrIterations = cartePosee.size();
		triCartePosee();
		int index;
		for (int i = 0; i<nbrIterations; i++) {
			index = trouveBonneSerie(i);
			plateau.get(index).add(cartePosee.get(i));
			if (plateau.get(index).size()>5) {
				retablirTailleSeries(ensembleDeJoueurs, index);
			}
		}
	}

	/** Retire les 5 premières cartes de la série et ajoute les bonnes pénalités au joueur ayant posée la 6eme sur le plateau
	 * @param ensembleJoueurs permet d'appeler la fonction dépassement
	 * @param index de l'ArrayList de Serie qui a un nombre de cartes de 6 ou plus.
	 */
	public void retablirTailleSeries(ArrayList<Joueur> ensembleJoueurs, int index) {
		int nbrIterations = cartePosee.size();
		for (int j = 0; j<nbrIterations; ++j) {
			if (plateau.get(index).get(5).getValeurNumerique() == ensembleJoueurs.get(j).getCarteJouee().getValeurNumerique()) {
				plateau.get(index).depassement(ensembleJoueurs.get(j), index, ensembleJoueurs, this);
				break;
			}
		}
	}
}
