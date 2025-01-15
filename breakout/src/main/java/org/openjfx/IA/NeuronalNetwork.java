package org.openjfx.IA;

/**
 * La classe {@code NeuronalNetwork} représente un réseau neuronal simple composé
 * d'une seule couche de neurones.
 * Ce réseau est utilisé par la plateforme IA pour prendre des décisions en
 * fonction des entrées fournies,
 * en activant chaque neurone de la couche et en ajustant les poids selon une
 * récompense.
 * 
 * @author Ibrir Mohamed
 */
public class NeuronalNetwork {

    private Layer couche;

    /**
     * Initialise une nouvelle instance de {@code NeuronalNetwork} avec un nombre
     * donné de neurones dans sa couche.
     *
     * @param numberNeurons le nombre de neurones dans la couche du réseau
     */
    public NeuronalNetwork(int numberNeurons) {
        couche = new Layer(numberNeurons);
    }

    /**
     * Prend une décision en fonction des entrées fournies en activant les neurones
     * de la couche et en
     * sommant leurs sorties.
     *
     * @param entry un tableau de valeurs d'entrée pour les neurones
     * @return une valeur de décision entre -1 et 1
     */
    public double decide(double[] entry) {
        double[] exits = couche.activate(entry);
        double decision = 0;
        for (double exit : exits) {
            decision += exit;
        }
        return Math.max(-1, Math.min(decision, 1));
    }

    /**
     * Ajuste les poids des neurones de la couche en fonction d'une récompense.
     *
     * @param reward la récompense (entre -1 et 1)
     */
    public void ajustWeight(double reward) {
        couche.ajustWeight(Math.max(-1, Math.min(reward, 1)));
    }
}
