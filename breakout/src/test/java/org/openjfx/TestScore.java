package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestScore {
    private Score score;
    private int bestScoreBeforeTests;

    @BeforeEach
    public void setUp() {
        score = new Score();
        Score.ResetAllScore();
    }

    @AfterEach
    public void RemettreLeVraiMeilleurScore() {
        bestScoreBeforeTests = Score.LoadScoreFromSave(1,1);
        Score.SaveScorelvl(1, 1,bestScoreBeforeTests);
    }

    @Test
    public void testScoreInitial() {
        assertEquals(0, score.getScore());
    }

    @Test
    public void testChargerScoreDepuisFichier() {
        // Simuler l'écriture d'un score dans le fichier
        Score.ResetHigherScoreLvlFromSave(1, 1);
        Score.SaveScorelvl(1,1,100);
        assertEquals(100, Score.LoadScoreFromSave(1,1));
    }

    @Test
    public void testDefinirScore() {
        score.setScore(50);
        assertEquals(50, score.getScore());
    }

    @Test
    public void testReinitialiserScore() {
        score.setScore(20);
        score.resetScore();
        assertEquals(0, score.getScore());
    }

    // @Test
    // public void testFinDePartieMetAJourMeilleurScore() {
    //     // Réinitialiser le meilleur score avant de commencer
    //     score.resetBestScore(); // Met le score sauvegardé à 0 pour le test

    //     // Définir le score pour ce test
    //     score.setScore(150);
    //     score.onGameOver();
    //     // Définir le score pour ce test
    //     score.setScore(150);
    //     score.onGameOver();

    //     // Vérifier si le meilleur score a bien été mis à jour
    //     assertEquals(150, score.loadScore());
    // }
}
