package org.openjfx.IA;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestNeuron {

    @Test
    public void testPositiveActivation() {
        Neuron neuron = new Neuron();
        neuron.ajustWeight(1.0); // Augmente le poids pour garantir un résultat positif

        double entries = 1.0;
        double result = neuron.activate(entries);

        // Le résultat devrait être positif et >= 0 (fonction d'activation ReLU)
        assertTrue(result >= 0, "La sortie devrait être positive ou nulle");
    }

    @Test
    public void testActivationZero() {
        Neuron neuron = new Neuron();
        double entries = 0.0;
        double result = neuron.activate(entries);

        // Si l'entrée est 0, la sortie doit être 0
        assertEquals(0.0, result, "La sortie devrait être 0 pour une entrée de 0");
    }

    @Test
    public void testActivationNegative() {
        Neuron neuron = new Neuron();
        double entries = -1.0;
        double result = neuron.activate(entries);

        // La fonction d'activation ReLU doit retourner 0 pour une entrée négative
        assertEquals(0.0, result, "La sortie devrait être 0 pour une entrée négative");
    }

    @Test
    public void testPositiveWeightAjustement() {
        Neuron neuron = new Neuron();
        double initialWeight = neuron.getWeight();
        double reward = 1.0;

        neuron.ajustWeight(reward);

        // Le poids doit avoir augmenté après l'ajustement
        assertTrue(neuron.getWeight() > initialWeight, "Le poids devrait augmenter avec une récompense positive");
    }

    @Test
    public void testAjustNegativeWeight() {
        Neuron neuron = new Neuron();
        double initialWeight = neuron.getWeight();
        double reward = -1.0;

        neuron.ajustWeight(reward);

        // Le poids doit avoir diminué après l'ajustement
        assertTrue(neuron.getWeight() < initialWeight, "Le poids devrait diminuer avec une récompense négative");
    }
}
