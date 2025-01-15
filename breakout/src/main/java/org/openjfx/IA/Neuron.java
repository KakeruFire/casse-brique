package org.openjfx.IA;

/**
 * La classe {@code Neuron} représente un neurone dans un réseau neuronal,
 * avec un poids et une fonction d'activation ReLU.
 * Ce neurone ajuste son poids en fonction d'une récompense pour s'adapter à des
 * situations futures.
 * 
 * @author Ibrir Mohamed
 */
public class Neuron {

    private double weight;

    /**
     * Initialise une nouvelle instance de {@code Neuron} avec un poids aléatoire
     * compris entre -0.5 et 0.5.
     */
    public Neuron() {
        this.weight = Math.random() + 0.1;
    }

    /**
     * Active le neurone en appliquant la fonction ReLU sur l'entrée multipliée par
     * le poids.
     *
     * @param entry la valeur d'entrée pour le neurone
     * @return la sortie calculée en fonction de l'entrée et du poids
     */
    public double activate(double entry) {
        return Math.max(0, weight * entry);
    }

    /**
     * Ajuste le poids du neurone en fonction de la récompense.
     *
     * @param reward la récompense utilisée pour ajuster le poids
     */
    public void ajustWeight(double reward) {
        this.weight += 0.1 * reward;
    }

    public double getWeight() {
        return this.weight;
    }
}
