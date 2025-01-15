package org.openjfx.IA;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestLayer {

    private Layer layer;
    private int numberNeurons;

    @BeforeEach
    public void setUp() {
        numberNeurons = 3;
        layer = new Layer(numberNeurons);
    }

    @Test
    public void testActivate() {
        double[] entries = {0.5, -1.0, 2.0}; 
        double[] exits = layer.activate(entries);

        assertEquals(numberNeurons, exits.length);

        for (int i = 0; i < exits.length; i++) {
            double expectedExit = Math.max(0, layer.getNeuron()[i].getWeight() * entries[i]);
            assertEquals(expectedExit, exits[i], 0.0001, "La sortie du neurone " + i + " n'est pas correcte.");
        }
    }

    @Test
    public void testAjustWeight() {
        double reward = 0.5;
        
        double[] weightPreAjustement = new double[numberNeurons];
        for (int i = 0; i < numberNeurons; i++) {
            weightPreAjustement[i] = layer.getNeuron()[i].getWeight();
        }

        layer.ajustWeight(reward);

        for (int i = 0; i < numberNeurons; i++) {
            double weightAfterAjustement = layer.getNeuron()[i].getWeight();
            assertNotEquals(weightPreAjustement[i], weightAfterAjustement, "Le poids du neurone " + i + " n'a pas été ajusté.");
            assertEquals(weightPreAjustement[i] + 0.1 * reward, weightAfterAjustement, 0.0001, "Le poids du neurone " + i + " n'a pas été ajusté correctement.");
        }
    }
}
