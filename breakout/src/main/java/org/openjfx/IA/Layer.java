package org.openjfx.IA;

/**
 * La classe {@code Layer} représente une couche de neurones dans un réseau
 * neuronal.
 * Cette couche permet d'activer les neurones en fonction des entrées fournies
 * et d'ajuster
 * les poids de chaque neurone selon une récompense donnée.
 * 
 * @author Ibrir Mohamed
 */
public class Layer {

    private Neuron[] neurons;

    /**
     * Initialise une nouvelle instance de {@code Layer} avec un nombre donné de
     * neurones.
     *
     * @param numberNeurons le nombre de neurones dans la couche
     */
    public Layer(int numberNeurons) {
        neurons = new Neuron[numberNeurons];
        for (int i = 0; i < numberNeurons; i++) {
            neurons[i] = new Neuron();
        }
    }

    /**
     * Active chaque neurone en fonction des valeurs d'entrée fournies.
     *
     * @param entry un tableau de valeurs d'entrée pour les neurones
     * @return un tableau des sorties des neurones
     */
    public double[] activate(double[] entry) {
        double[] sorties = new double[neurons.length];
        for (int i = 0; i < neurons.length; i++) {
            sorties[i] = neurons[i].activate(entry[i]);
        }
        return sorties;
    }

    /**
     * Ajuste les poids de tous les neurones de la couche en fonction d'une
     * récompense.
     *
     * @param reward la récompense utilisée pour ajuster les poids
     */
    public void ajustWeight(double reward) {
        for (Neuron neuron : neurons) {
            neuron.ajustWeight(reward);
        }
    }

    public Neuron[] getNeuron() {
        return this.neurons;
    }
}
