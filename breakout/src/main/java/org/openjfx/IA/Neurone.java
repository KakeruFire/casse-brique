package org.openjfx.IA;

/**
 * La classe {@code Neurone} représente un neurone dans un réseau neuronal,
 * avec un poids et une fonction d'activation ReLU.
 * Ce neurone ajuste son poids en fonction d'une récompense pour s'adapter à des
 * situations futures.
 * 
 * @author Ibrir Mohamed
 */
public class Neurone {

    private double poids;

    /**
     * Initialise une nouvelle instance de {@code Neurone} avec un poids aléatoire
     * compris entre -0.5 et 0.5.
     */
    public Neurone() {
        this.poids = Math.random() + 0.1;
    }

    /**
     * Active le neurone en appliquant la fonction ReLU sur l'entrée multipliée par
     * le poids.
     *
     * @param entree la valeur d'entrée pour le neurone
     * @return la sortie calculée en fonction de l'entrée et du poids
     */
    public double activer(double entree) {
        return Math.max(0, poids * entree);
    }

    /**
     * Ajuste le poids du neurone en fonction de la récompense.
     *
     * @param reward la récompense utilisée pour ajuster le poids
     */
    public void ajusterPoids(double reward) {
        this.poids += 0.1 * reward;
    }

    public double getPoids() {
        return this.poids;
    }
}
