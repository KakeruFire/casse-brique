package org.openjfx;
import org.openjfx.Sprites.ProgressBar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * La classe TestProgressBar contient des tests unitaires pour la classe ProgressBar.
 * Elle vérifie que les méthodes de la classe ProgressBar fonctionnent correctement.
 */
public class TestProgressBar {

    private ProgressBar progressBar;

    /**
     * Configuration avant chaque test.
     * Crée une nouvelle instance de ProgressBar pour chaque test.
     */
    @BeforeEach
    public void setUp() {
        progressBar = new ProgressBar();
    }

    /**
     * Teste l'initialisation de la ProgressBar.
     * La barre de progression doit commencer avec 0 briques cassées et ne pas être pleine.
     */
    @Test
    public void testInitialState() {
        assertEquals(0, progressBar.getProgressPercentage(), "La barre de progression doit commencer vide.");
        assertFalse(progressBar.isFull(), "La barre de progression ne doit pas être pleine au début.");
    }

    /**
     * Teste l'incrémentation des briques cassées.
     * Vérifie que l'incrémentation fonctionne correctement et que la barre se remplit après 10 briques.
     */
    @Test
    public void testIncrementBricksBroken() {
        // Incrémentation de la barre avec 5 briques cassées
        for (int i = 0; i < 5; i++) {
            progressBar.incrementBricksBroken();
        }
        assertEquals(5, progressBar.getProgressPercentage() * 10, "La barre de progression doit être remplie à 50% après 5 briques.");

        // Incrémentation avec 5 autres briques cassées pour atteindre 10
        for (int i = 0; i < 5; i++) {
            progressBar.incrementBricksBroken();
        }
        assertTrue(progressBar.isFull(), "La barre de progression doit être pleine après 10 briques cassées.");
    }

    /**
     * Teste le réinitialisation de la barre de progression.
     * Après réinitialisation, la barre de progression doit redevenir vide.
     */
    @Test
    public void testReset() {
        // Remplir la barre avec 10 briques
        for (int i = 0; i < 10; i++) {
            progressBar.incrementBricksBroken();
        }
        assertTrue(progressBar.isFull(), "La barre de progression doit être pleine après 10 briques.");

        // Réinitialiser la barre
        progressBar.reset();
        assertEquals(0, progressBar.getProgressPercentage(), "La barre de progression doit commencer vide après réinitialisation.");
        assertFalse(progressBar.isFull(), "La barre de progression ne doit pas être pleine après réinitialisation.");
    }

    /**
     * Teste la méthode fill().
     * La méthode fill() doit rendre la barre de progression pleine, peu importe le nombre de briques cassées.
     */
    @Test
    public void testFill() {
        // Remplir la barre avec quelques briques
        for (int i = 0; i < 5; i++) {
            progressBar.incrementBricksBroken();
        }
        assertFalse(progressBar.isFull(), "La barre de progression ne doit pas être pleine après 5 briques."); // ! ------------

        // Appeler fill() pour remplir immédiatement la barre
        progressBar.fill();
        assertTrue(progressBar.isFull(), "La barre de progression doit être pleine après avoir appelé fill().");
    }

    /**
     * Teste l'affichage du pourcentage de progression.
     * Vérifie que le pourcentage de progression est correctement calculé.
     */
    @Test
    public void testGetProgressPercentage() {
        // Aucune brique cassée, la barre devrait être vide
        assertEquals(0.0, progressBar.getProgressPercentage(), "Le pourcentage de progression doit être 0% au départ.");

        // Incrémenter de 5 briques
        for (int i = 0; i < 5; i++) {
            progressBar.incrementBricksBroken();
        }
        assertEquals(0.5, progressBar.getProgressPercentage(), "Le pourcentage de progression doit être de 50% après 5 briques."); // ! --------

        // Incrémenter de 5 briques supplémentaires pour remplir la barre
        for (int i = 0; i < 5; i++) {
            progressBar.incrementBricksBroken();
        }
        assertEquals(1.0, progressBar.getProgressPercentage(), "Le pourcentage de progression doit être de 100% après 10 briques.");
    }
}
