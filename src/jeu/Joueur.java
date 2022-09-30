package jeu;
import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

/**Permet de stocker toutes les informations relatives au joueur.
 *
 */
public class Joueur {
    private String nom;
    private Carte carteJouee;
    private final ArrayList<Carte> main;
    private final ArrayList<Integer> penalites;
    private static int cptNom = -1;

    /**Constructeur
     *
     */
    public Joueur() {
    	main = new ArrayList<>();
        penalites = new ArrayList<>();
        ++cptNom;
    }

    /**initialise le nom du Joueur en appelant
     * la méthode listeJoueurs
     */
    public void initialiseNom(EnsembleJoueurs es) throws Exception {
        nom = es.listeJoueurs().get(cptNom);
    }

    /** crée un StringBuilder en fonction des cartes en main d'un joueur
     * @return une String de la main du joueur
     */
    public String afficherMain() {
    	StringBuilder main = new StringBuilder();
    	int nbrIterations = this.main.size();
    	main.append("- Vos cartes : ");
    	for (int i = 0; i<nbrIterations; ++i) {
    		if (i != nbrIterations - 1) {
                main.append(this.main.get(i)).append(", ");
    		}
    		else {
                main.append(this.main.get(i));
    		}
    	}
    	return main.toString();
    }

    /** getter du nom
     * @return le nom
     */
    public String getNom() {
        return nom;
    }

    /** getter de la carte jouée
     * @return la carte jouée à un tour donnée
     */
    public Carte getCarteJouee() {
        return carteJouee;
    }

    /** Cherche la valeur d'une carte
     * @param valeurCarte valeur d'une carte saisie par l'utilisateur
     * @return l'indice de la carte dans la main ou -1 dans le cas ou la carte n'est pas en main
     */
    public int chercheDansMain(int valeurCarte) {
        int nbrCartes = main.size();
        for (int i = 0; i<nbrCartes; ++i) {
            if (main.get(i).getValeurNumerique() == valeurCarte) {
                return i;
            }
        }
        return -1;
    }

    /** Instancie la carte saisie par l'utilisateur comme carte jouée
     * @param i l'index de la carte jouée dans la main du joueur
     */
    public void ajouteCarteSaisie(int i, Plateau p) {
        p.ajouteCartePosee(main.get(i));
        carteJouee = main.get(i);
        main.remove(i);
    }

    /** demande une entrée clavier valide (une carte dans la main du joueur) à l'utilisateur
     *
     */
    public void saisieCarte(Plateau p) {
        @SuppressWarnings("ressource")
        Scanner sc = new Scanner(System.in);
        do {
            if (sc.hasNextInt()) {
                int valeurCarte = sc.nextInt();
                int index = chercheDansMain(valeurCarte);
                if (chercheDansMain(valeurCarte)!=-1) {
                    ajouteCarteSaisie(index, p);
                    return;
                }
            }
            else {
                sc.next();
            }
            System.out.print("Vous n'avez pas cette carte, saisissez votre choix :");
        } while (true);
    }


    /** Ajoute dans la main
     * @param dixCartes prises dans le paquet
     */
    public void ajouterCarteMain(ArrayList<Carte> dixCartes) {
        main.addAll(dixCartes);
    }


    /** Tri en fonction de la carte posée
     * @param joueurs la liste des joueurs
     */
    public static void triJoueurParCartePosee(ArrayList<Joueur> joueurs) {
        joueurs.sort(Joueur::compareCarteJouee);
    }

    /** Compte les pénalités avec une boucle for each
     * @return nbrTetesDeBoeufs en fin de partie
     */
    public int comptePenalites() {
    	int nbrTetesDeBoeufs = 0;
    	for (int i:penalites) {
    		nbrTetesDeBoeufs += i;
    	}
    	return nbrTetesDeBoeufs;
    }

    /**
     * @return le nombre de pénalités ramassées au dernier tour joué
     */
    public int getPenalites() {
        return penalites.get(penalites.size()-1);
    }

    /** ajoute le nombre de pénalités à l'ArrayList des pénalités
     * @param nbrPenalites le nombre de pénalités ramassées à un tour donné
     */
    public void addPenalites(int nbrPenalites) {
        penalites.add(nbrPenalites);
    }

    /** Calcul une différence entre 2 cartes jouées
     * @param j1 joueur x
     * @param j2 joueur y
     * @return la différence
     */
    public static int compareCarteJouee(Joueur j1, Joueur j2) {
        return j1.carteJouee.getValeurNumerique()-j2.carteJouee.getValeurNumerique();
    }

    /** Calcul la différence du nombre de têtes de boeuf final entre
     * @param j1 joueur 1
     * @param j2 joueur 2
     * @return la différence du nombre de tetes de boeuf
     */
    public static int compareTetesDeBoeufFinal(Joueur j1, Joueur j2) {
        int difference = j1.comptePenalites() - j2.comptePenalites();
        if (difference!=0) {
            return difference;
        }
        else {
            return j1.nom.compareTo(j2.nom);
        }
    }

    /** Calcul la différence du nombre de têtes de boeufs
     * @param j1 joueur x
     * @param j2 joueur y
     * @return la différence entre 2 joueurs
     */
    public static int compareTetesDeBoeuf(Joueur j1, Joueur j2) {
        int difference = j1.getPenalites() - j2.getPenalites();
        if (difference!=0) {
            return difference;
        }
        else {
            return j1.nom.compareTo(j2.nom);
        }
    }

}
