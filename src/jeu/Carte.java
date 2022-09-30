package jeu;

/** Stocke une valeur numérique, un nombre de têtes de b?uf ainsi qu'un compteur incrémenté à chaque appel du constructeur
 *
 */
public class Carte {
    private static int cptCarte = 1;
    private final int valeurNumerique;
    private int nbrTetesDeBoeuf;

    /** Constructeur d'une carte
     * Incrémente le compteur
     * calcul le nombre de têtes de boeuf
     */
    public Carte(){
        valeurNumerique = cptCarte++;
        calculTetesDeBoeufs();
    }

    /** Sert à calculer le nombre de têtes de boeuf d'une carte en fonction de sa valeur numérique
     *
     */
    public void calculTetesDeBoeufs() {
        if (valeurNumerique<10){
            if (valeurNumerique == 5){
                nbrTetesDeBoeuf=2;
            }
            else {
                nbrTetesDeBoeuf=1;
            }
        }
        else if (valeurNumerique<100){
            if (valeurNumerique/10 == 5 && valeurNumerique % 10 == valeurNumerique/10){
                nbrTetesDeBoeuf = 5 + 2; // '5' car il a 2 chiffres similaires et '2' parce qu'il se termine par un 5
            }
            else if (valeurNumerique % 10 == 5 && valeurNumerique % 10 != valeurNumerique/10){
                nbrTetesDeBoeuf=2;
            }
            else if (valeurNumerique%10 == 0){
                nbrTetesDeBoeuf=3;
            }
            else if (valeurNumerique%10==valeurNumerique/10 && valeurNumerique%10!=5){
                nbrTetesDeBoeuf=5;
            }
            else {
                nbrTetesDeBoeuf=1;
            }
        }
        else {
            if (valeurNumerique%100 == 0){
                nbrTetesDeBoeuf=3;
            }
            else {
                nbrTetesDeBoeuf=1;
            }
        }
    }

    /** Compare la valeur numérique de 2 cartes
     * @param c1 première carte
     * @param c2 deuxième carte
     * @return leur différence
     */
    public static int compareValeurNumerique(Carte c1, Carte c2) {
        return c1.valeurNumerique-c2.valeurNumerique;
    }

    /**
     * @return la valeur numérique d'une carte
     */
    public int getValeurNumerique() {
        return valeurNumerique;
    }

    /**
     * @return le nombre de têtes de boeuf d'une carte
     */
    public int getNombreTetesDeBoeuf() {
        return nbrTetesDeBoeuf;
    }

    /** Cette String est composée du nombre de têtes de boeuf s'il est différent de 1 ainsi que de la valeur numérique.
     * @return Une représentation de l'objet carte en String.
     */
    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(valeurNumerique);
        if (nbrTetesDeBoeuf != 1) {
            s.append(" (").append(nbrTetesDeBoeuf).append(")");
        }
        return s.toString();
    }
}
