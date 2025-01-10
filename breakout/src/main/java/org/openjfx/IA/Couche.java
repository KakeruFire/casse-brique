package org.openjfx.IA;

/**
 * La classe {@code Couche} représente une couche de neurones dans un réseau
 * neuronal.
 * Cette couche permet d'activer les neurones en fonction des entrées fournies
 * et d'ajuster
 * les poids de chaque neurone selon une récompense donnée.
 * 
 * @author Ibrir Mohamed
 */
public class Couche {

    private Neurone[] neurones;

    /**
     * Initialise une nouvelle instance de {@code Couche} avec un nombre donné de
     * neurones.
     *
     * @param nombreDeNeurones le nombre de neurones dans la couche
     */
    public Couche(int nombreDeNeurones) {
        neurones = new Neurone[nombreDeNeurones];
        for (int i = 0; i < nombreDeNeurones; i++) {
            neurones[i] = new Neurone();
        }
    }

    /**
     * Active chaque neurone en fonction des valeurs d'entrée fournies.
     *
     * @param entrees un tableau de valeurs d'entrée pour les neurones
     * @return un tableau des sorties des neurones
     */
    public double[] activer(double[] entrees) {
        double[] sorties = new double[neurones.length];
        for (int i = 0; i < neurones.length; i++) {
            sorties[i] = neurones[i].activer(entrees[i]);
        }
        return sorties;
    }

    /**
     * Ajuste les poids de tous les neurones de la couche en fonction d'une
     * récompense.
     *
     * @param reward la récompense utilisée pour ajuster les poids
     */
    public void ajusterPoids(double reward) {
        for (Neurone neurone : neurones) {
            neurone.ajusterPoids(reward);
        }
    }

    public Neurone[] getNeurone() {
        return this.neurones;
    }
}
