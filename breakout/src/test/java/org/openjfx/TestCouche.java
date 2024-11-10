package org.openjfx;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.IA.Couche;

import static org.junit.jupiter.api.Assertions.*;

public class TestCouche {

    private Couche couche;
    private int nombreDeNeurones;

    @BeforeEach
    public void setUp() {
        nombreDeNeurones = 3;
        couche = new Couche(nombreDeNeurones);
    }

    @Test
    public void testActiver() {
        double[] entrees = {0.5, -1.0, 2.0}; 
        double[] sorties = couche.activer(entrees);

        assertEquals(nombreDeNeurones, sorties.length);

        for (int i = 0; i < sorties.length; i++) {
            double sortieAttendue = Math.max(0, couche.getNeurone()[i].getPoids() * entrees[i]);
            assertEquals(sortieAttendue, sorties[i], 0.0001, "La sortie du neurone " + i + " n'est pas correcte.");
        }
    }

    @Test
    public void testAjusterPoids() {
        double reward = 0.5;
        
        double[] poidsPreAjustement = new double[nombreDeNeurones];
        for (int i = 0; i < nombreDeNeurones; i++) {
            poidsPreAjustement[i] = couche.getNeurone()[i].getPoids();
        }

        couche.ajusterPoids(reward);

        for (int i = 0; i < nombreDeNeurones; i++) {
            double poidsApresAjustement = couche.getNeurone()[i].getPoids();
            assertNotEquals(poidsPreAjustement[i], poidsApresAjustement, "Le poids du neurone " + i + " n'a pas été ajusté.");
            assertEquals(poidsPreAjustement[i] + 0.1 * reward, poidsApresAjustement, 0.0001, "Le poids du neurone " + i + " n'a pas été ajusté correctement.");
        }
    }
}
