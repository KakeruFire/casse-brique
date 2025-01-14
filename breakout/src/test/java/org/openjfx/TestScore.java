package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestScore {
    private Score score;

    @BeforeEach
    public void setUp() {
        score = new Score();
        Score.newFileScore("Score/TestScore.txt");
    }

    @Test
    public void testSetScore() {
        score.setScore(100);
        assertEquals(100, score.getScore(), "Le score doit être mis à jour correctement.");
    }

    @Test
    public void testGetScore() {
        score.setScore(50);
        assertEquals(50, score.getScore(), "Le score actuel doit être récupéré correctement.");
    }

    @Test
    public void testGetBestScore() {
        // Initialiser un meilleur score
        score.onGameOver(1, 1);
        score.setScore(150);
        score.onGameOver(1, 1);
        assertEquals(150, score.getBestScore(), "Le meilleur score doit être mis à jour correctement.");
    }

    @Test
    public void testLoadScoreFromSave() {
        int scoreChargé = Score.LoadScoreFromSave(1, 1, "Score/TestScore.txt");
        // Supposons qu'on ait un score sauvegardé dans ce fichier
        assertTrue(scoreChargé >= 0, "Le score chargé depuis le fichier doit être valide.");
    }

    @Test
    public void testResetScore() {
        score.setScore(100);
        score.resetScore();
        assertEquals(0, score.getScore(), "Le score doit être réinitialisé à 0.");
    }

    // @Test
    // public void testSaveScore() {
    //     Score.SaveScorelvl(1,1,250, "Score/TestScore.txt");
    //     int bestScore = Score.LoadScoreFromSave(1, 1, "Score/TestScore.txt");
    //     assertEquals(250, bestScore, "Le meilleur score doit être mis à jour si le score actuel est supérieur.");
    // }

    @Test
    public void testResetBestScore() {
        // Réinitialiser le score pour un niveau et un monde spécifiques
        score.resetBestScore(1, 1);
        int bestScoreAfterReset = Score.LoadScoreFromSave(1, 1, "Score/TestScore.txt");
        assertEquals(0, bestScoreAfterReset, "Le meilleur score doit être réinitialisé à 0.");
    }

    @Test
    public void testNewFileScore() {
        Score.newFileScore("Score/TestScore.txt");

        // Vérifier si le fichier est correctement recréé
        File file = new File("Score/TestScore.txt");
        assertTrue(file.exists(), "Le fichier de score doit exister.");
    }

    @Test
    public void testResetHigherScoreLvlFromSave() {
        Score.ResetHigherScoreLvlFromSave(1, 1, "Score/TestScore.txt");
        int scoreAfterReset = Score.LoadScoreFromSave(1, 1, "Score/TestScore.txt");
        assertEquals(0, scoreAfterReset, "Le score pour le niveau spécifique doit être réinitialisé à 0.");
    }
}