package jeu;
import java.util.ArrayList;
import java.util.Scanner;

/** est composée d'une ArrayList de cartes, d'une ArrayList statique de joueurs pénalisés réinitialisée à chaque tour ainsi que d'un nombre de cartes max par série.
 *
 */
public class Serie {
    private final ArrayList<Carte> serie;
    private static final int NBR_CARTES_MAX_PAR_SERIE = 5;
    private static ArrayList<Joueur> joueurPenalise;

    /**
     * intialise les ArrayList et ajoute une carte à la série
     */
    public Serie(Paquet paquet) {
        joueurPenalise = new ArrayList<>();
        serie = new ArrayList<>();
        serie.add(paquet.ajouteCarte(0));
    }
    /** Sert à afficher les pénalités ramassés par les joueurs durant le tour
     * @return une string des joueurs pénalisés ainsi que leurs pénalités.
     */
    public String penalitesToString() {
        if (joueurPenalise.isEmpty()) {
            return "Aucun joueur ne ramasse de tête de boeufs.\n";
        }
        StringBuilder penalites = new StringBuilder();
        joueurPenalise.sort(Joueur::compareTetesDeBoeuf);
        for (Joueur j : joueurPenalise) {
            penalites.append(j.getNom()).append(" a ramassé ").append(j.getPenalites()).append(" têtes de boeufs\n");
        }
        return penalites.toString();
    }

    /** Ajoute les pénalités au joueur ayant dépassé la série et supprime les cartes ramassés par le joueur pénalisé. Si la taille de la série est toujours supérieure à 5, appelle la méthode retablirTailleSeries
     * @param j joueur ayant dépassé une série
     * @param index index de la série ayant été dépassée
     * @param ensembleJoueurs permets d'appeler la fonction retablirTailleSeries
     * @param plateau essentiel afin d'ajouter les cartes posées et de supprimer les 5 premières cartes lors d'un dépassement
     */
    public void depassement(Joueur j, int index, ArrayList<Joueur> ensembleJoueurs, Plateau plateau) {
        int nbrPenalites = 0;
        for (int i = 0; i<NBR_CARTES_MAX_PAR_SERIE; ++i) {
            nbrPenalites += plateau.getPlateau().get(index).serie.get(0).getNombreTetesDeBoeuf();
            plateau.getPlateau().get(index).remove();
        }
        j.addPenalites(nbrPenalites);
        joueurPenalise.add(j);
        if ( plateau.getPlateau().get(index).size()>5) {
            plateau.retablirTailleSeries(ensembleJoueurs, index);
        }
    }

    /** supprime la première carte d'une série lors d'un dépassement
     *
     */
    private void remove() {
        serie.remove(0);
    }


    /** Attends une saisie valide de saisie à ramasser par le joueur pénalisé.
     * @param ensembleJoueursTries récupère le joueur dont la carte posée est de valeur numérique la plus faible et ne rentre dans aucune série.
     * @param p permet d'afficher le plateau
     * @return une saisie valide de la série à ramasser saisie par l'utilisateur.
     */
    private int saisiSerieARamasser(ArrayList<Joueur> ensembleJoueursTries, Plateau p) {
        System.out.println("Pour poser la carte " + ensembleJoueursTries.get(0).getCarteJouee().getValeurNumerique() + ", " + ensembleJoueursTries.get(0).getNom() + " doit choisir la série qu'il va ramasser.");
        System.out.print(p.toString());
        System.out.print("Saisissez votre choix : ");
        Scanner sc = new Scanner( System.in );
        do {
            if (sc.hasNextInt()) {
                int a = sc.nextInt();
                if (a >= 1 && a <= 4) {
                    --a;
                    return a;
                }
            }
            else {
                sc.next();
            }
            System.out.print("Ce n'est pas une série valide, saisissez votre choix : ");
        } while (true);

    }

    /** Echange une série saisie par l'utilisateur par la carte qu'il a posé
     * @param ensembleDeJoueurs ArrayList de joueur triée par valeur numérique de la carte posée
     * @param p Permet l'appel de la fonction saisiSerieARamasser ainsi que ramasser
     */
    public void echangeCarte(ArrayList<Joueur> ensembleDeJoueurs, Plateau p) {
        int a = saisiSerieARamasser(ensembleDeJoueurs,p);
        Plateau.triCartePosee();
        ramasser(ensembleDeJoueurs, a, p);
        p.getPlateau().get(a).serie.clear();
        p.getPlateau().get(a).serie.add(ensembleDeJoueurs.get(0).getCarteJouee());
        p.supprimeUneCartePosee(0);

    }

    /** Ajoute les pénalités au joueur dont la carte est la plus basse et ne rentre dans aucune série, ajoute à la série vide la carte que le joueur en question a posé.
     * @param ensembleJoueurs ArrayList de joueur triée par valeur numérique de la carte posée
     * @param index numéro de la série ramassée
     */
    public void ramasser(ArrayList<Joueur> ensembleJoueurs, int index, Plateau plateau) {
        int taille = plateau.getPlateau().get(index).serie.size();
        int nbrPenalite = 0;
        for (int j = 0; j<taille; ++j) {
            nbrPenalite += plateau.getPlateau().get(index).serie.get(0).getNombreTetesDeBoeuf();
        }
        ensembleJoueurs.get(0).addPenalites(nbrPenalite);
        joueurPenalise.add(ensembleJoueurs.get(0));
    }

    /**
     * Supprime l'ArrayList des joueurs pénalisés durant le tour
     */
    public void supprimerJoueursPenalisees() {
        joueurPenalise.clear();
    }

    /**
     * @return la taille d'une série
     */
    public int size() {
        return serie.size();
    }

    /** Ajoute à une série
     * @param carte l'indice de carte dans une ArrayList de cartes
     */
    public void add(Carte carte) {
        serie.add(carte);
    }

    /**
     * @param index de l'ArrayList de séries.
     * @return la carte
     */
    public Carte get(int index) {
        return serie.get(index);
    }
}