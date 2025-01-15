package org.openjfx.IA;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TestNeuronalNetwork {

    private NeuronalNetwork neuronalNetwork;

    @BeforeEach
    void setUp() {
        neuronalNetwork = new NeuronalNetwork(3);
    }

    @Test
    void testDecideWithPositivesEntries() {
        double[] entries = {0.5, 0.8, 0.2};
        double decision = neuronalNetwork.decide(entries);

        assertTrue(decision >= -1 && decision <= 1, 
            "La décision doit être comprise entre -1 et 1.");
    }

    @Test
    void testDecideWithNegativesEntries() {
        double[] entries = {-0.5, -0.8, -0.2};
        double decision = neuronalNetwork.decide(entries);

        assertTrue(decision >= -1 && decision <= 1, 
            "La décision doit être comprise entre -1 et 1.");
    }

    @Test
    void testAjustWeightWithPositiveReward() {
        double reward = 0.5;
        assertDoesNotThrow(() -> neuronalNetwork.ajustWeight(reward), 
            "L'ajustement des poids ne doit pas lever d'exception.");
    }

    @Test
    void testAjustWeightWithNegativeReward() {
        double reward = -0.5;
        assertDoesNotThrow(() -> neuronalNetwork.ajustWeight(reward), 
            "L'ajustement des poids ne doit pas lever d'exception.");
    }

    @Test
    void testAjustWeightOutOfBounds() {
        double rewardHigh = 2.0;
        double rewardLow = -2.0;

        assertDoesNotThrow(() -> neuronalNetwork.ajustWeight(rewardHigh), 
            "L'ajustement des poids hors limites supérieures ne doit pas lever d'exception.");
        assertDoesNotThrow(() -> neuronalNetwork.ajustWeight(rewardLow), 
            "L'ajustement des poids hors limites inférieures ne doit pas lever d'exception.");
    }
}
