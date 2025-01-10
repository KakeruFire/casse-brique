package org.openjfx.IA;

/**
 * La classe {@code ReseauNeuronal} représente un réseau neuronal simple composé
 * d'une seule couche de neurones.
 * Ce réseau est utilisé par la plateforme IA pour prendre des décisions en
 * fonction des entrées fournies,
 * en activant chaque neurone de la couche et en ajustant les poids selon une
 * récompense.
 * 
 * @author Ibrir Mohamed
 */
public class ReseauNeuronal {

    private Couche couche;

    /**
     * Initialise une nouvelle instance de {@code ReseauNeuronal} avec un nombre
     * donné de neurones dans sa couche.
     *
     * @param nombreDeNeurones le nombre de neurones dans la couche du réseau
     */
    public ReseauNeuronal(int nombreDeNeurones) {
        couche = new Couche(nombreDeNeurones);
    }

    /**
     * Prend une décision en fonction des entrées fournies en activant les neurones
     * de la couche et en
     * sommant leurs sorties.
     *
     * @param entrees un tableau de valeurs d'entrée pour les neurones
     * @return une valeur de décision entre -1 et 1
     */
    public double decider(double[] entrees) {
        double[] sorties = couche.activer(entrees);
        double decision = 0;
        for (double sortie : sorties) {
            decision += sortie;
        }
        return Math.max(-1, Math.min(decision, 1));
    }

    /**
     * Ajuste les poids des neurones de la couche en fonction d'une récompense.
     *
     * @param reward la récompense (entre -1 et 1)
     */
    public void ajusterPoids(double reward) {
        couche.ajusterPoids(Math.max(-1, Math.min(reward, 1)));
    }
}
