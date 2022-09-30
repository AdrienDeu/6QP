package jeu;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

/** Stocke le nombre de joueurs totaux, l'ArrayList des joueurs, le chemin du fichier texte ainsi que le nom des joueurs dans une String
 *
 */
public class EnsembleJoueurs {
    private static final File chemin = new File("D:\\6QP\\SixQuiPrendV4\\config.txt");
    private ArrayList<Joueur> ensembleJoueurs;
    private int nbrJoueurs;
    private String nomsJoueurs;

    /** Constructeur de l'ensemble de joueurs, initilise l'ArrayList de joueurs, le nbrJoueurs ainsi que le nom des joueurs
     *
     */
    public EnsembleJoueurs() throws Exception {
        ensembleJoueurs = new ArrayList<>();
        compterJoueurs();
        ensembleJoueurs();
        lireJoueurs();
    }


    /** Permet d'initialiser l'ArrayList de joueurs à partir du fichier texte
     */
    private void ensembleJoueurs() throws Exception {
        for (int i = 0; i<nbrJoueurs; ++i) {
            Joueur j = new Joueur();
            j.initialiseNom(this);
            this.ensembleJoueurs.add(j);
        }

    }


    /** Compte le nombre de joueurs à partir du fichier texte.
     *
     */
    public void compterJoueurs() throws Exception {
        Scanner joueurs = new Scanner(chemin);
        int nbrJoueurs = 0;
        while (joueurs.hasNextLine()) {
            ++nbrJoueurs;
            joueurs.nextLine();
        }
        joueurs.close();
        this.nbrJoueurs = nbrJoueurs;
    }

    /** A partir d'un fichier texte contenant le nom, initiliase une String du nom des joueurs.
     */
    private void lireJoueurs() throws Exception {
        Scanner joueurs = new Scanner(chemin);
        StringBuilder listeJoueurs = new StringBuilder();
        for (int i = 0; i <nbrJoueurs; ++i){
            if (nbrJoueurs-i==2){
                listeJoueurs.append(joueurs.nextLine()).append(" et ");
            }
            else if (nbrJoueurs-i != 1){
                listeJoueurs.append(joueurs.nextLine()).append(", ");
            }
            else {
                listeJoueurs.append(joueurs.nextLine()).append(".");
            }
        }
        joueurs.close();
        nomsJoueurs = listeJoueurs.toString();
    }

    /** créée un StringBuilder
     * @return Une String de la liste des joueurs ainsi qu'un message de bienvenue
     */
    public String toString() {
        StringBuilder joueurs = new StringBuilder("Les ").append(nbrJoueurs).append(" joueurs sont ");
        joueurs.append(nomsJoueurs);
        joueurs.append(" Merci de jouer à 6 qui prend !");
        return joueurs.toString();
    }

    /** A partir d'un fichier texte
     * @return Une ArrayList de String contenant le nom des joueurs
     */
    public ArrayList<String> listeJoueurs() throws Exception {
        ArrayList<String> listeJoueurs = new ArrayList<>();
        Scanner joueurs = new Scanner(chemin);
        for(int i = 0; i<nbrJoueurs; ++i){
            String nomJoueur = joueurs.nextLine();
            listeJoueurs.add(nomJoueur);
        }
        joueurs.close();
        return listeJoueurs;
    }

    /**
     * @return le nombre de joueurs
     */
    public int getNbrJoueurs() {
        return nbrJoueurs;
    }

    /**
     * @return l'arrayList de joueurs ensembleJoueurs
     */
    public ArrayList<Joueur> getEnsembleJoueurs() {
        return ensembleJoueurs;
    }
}
