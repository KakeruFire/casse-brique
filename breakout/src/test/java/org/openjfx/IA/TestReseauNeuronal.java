package org.openjfx.IA;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.IA.ReseauNeuronal;

import static org.junit.jupiter.api.Assertions.*;


public class TestReseauNeuronal {

    private ReseauNeuronal reseauNeuronal;

    @BeforeEach
    void setUp() {
        reseauNeuronal = new ReseauNeuronal(3);
    }

    @Test
    void testDeciderAvecEntreesPositives() {
        double[] entrees = {0.5, 0.8, 0.2};
        double decision = reseauNeuronal.decider(entrees);

        assertTrue(decision >= -1 && decision <= 1, 
            "La décision doit être comprise entre -1 et 1.");
    }

    @Test
    void testDeciderAvecEntreesNegatives() {
        double[] entrees = {-0.5, -0.8, -0.2};
        double decision = reseauNeuronal.decider(entrees);

        assertTrue(decision >= -1 && decision <= 1, 
            "La décision doit être comprise entre -1 et 1.");
    }

    @Test
    void testAjusterPoidsAvecRewardPositive() {
        double reward = 0.5;
        assertDoesNotThrow(() -> reseauNeuronal.ajusterPoids(reward), 
            "L'ajustement des poids ne doit pas lever d'exception.");
    }

    @Test
    void testAjusterPoidsAvecRewardNegative() {
        double reward = -0.5;
        assertDoesNotThrow(() -> reseauNeuronal.ajusterPoids(reward), 
            "L'ajustement des poids ne doit pas lever d'exception.");
    }

    @Test
    void testAjusterPoidsHorsLimites() {
        double rewardHaut = 2.0;
        double rewardBas = -2.0;

        assertDoesNotThrow(() -> reseauNeuronal.ajusterPoids(rewardHaut), 
            "L'ajustement des poids hors limites supérieures ne doit pas lever d'exception.");
        assertDoesNotThrow(() -> reseauNeuronal.ajusterPoids(rewardBas), 
            "L'ajustement des poids hors limites inférieures ne doit pas lever d'exception.");
    }
}
