package org.openjfx.IA;

import org.junit.jupiter.api.Test;
import org.openjfx.IA.Neurone;

import static org.junit.jupiter.api.Assertions.*;

public class TestNeurone {

    @Test
    public void testActivationPositive() {
        Neurone neurone = new Neurone();
        neurone.ajusterPoids(1.0); // Augmente le poids pour garantir un résultat positif

        double entree = 1.0;
        double resultat = neurone.activer(entree);

        // Le résultat devrait être positif et >= 0 (fonction d'activation ReLU)
        assertTrue(resultat >= 0, "La sortie devrait être positive ou nulle");
    }

    @Test
    public void testActivationZero() {
        Neurone neurone = new Neurone();
        double entree = 0.0;
        double resultat = neurone.activer(entree);

        // Si l'entrée est 0, la sortie doit être 0
        assertEquals(0.0, resultat, "La sortie devrait être 0 pour une entrée de 0");
    }

    @Test
    public void testActivationNegative() {
        Neurone neurone = new Neurone();
        double entree = -1.0;
        double resultat = neurone.activer(entree);

        // La fonction d'activation ReLU doit retourner 0 pour une entrée négative
        assertEquals(0.0, resultat, "La sortie devrait être 0 pour une entrée négative");
    }

    @Test
    public void testAjustementPoidsPositif() {
        Neurone neurone = new Neurone();
        double poidsInitial = neurone.getPoids();
        double reward = 1.0;

        neurone.ajusterPoids(reward);

        // Le poids doit avoir augmenté après l'ajustement
        assertTrue(neurone.getPoids() > poidsInitial, "Le poids devrait augmenter avec une récompense positive");
    }

    @Test
    public void testAjustementPoidsNegatif() {
        Neurone neurone = new Neurone();
        double poidsInitial = neurone.getPoids();
        double reward = -1.0;

        neurone.ajusterPoids(reward);

        // Le poids doit avoir diminué après l'ajustement
        assertTrue(neurone.getPoids() < poidsInitial, "Le poids devrait diminuer avec une récompense négative");
    }
}
