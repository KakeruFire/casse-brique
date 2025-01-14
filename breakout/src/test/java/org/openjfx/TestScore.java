package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestScore {
    private Score score;
    private static final String PATH = "Score/TestScore.txt" ;

    @BeforeEach
    public void setUp() {
        score = new Score();
        Score.newFileScore(PATH);
    }

    @Test
    public void testInitialScore() {
        assertEquals(0, score.getScore(), "Le score initial doit être 0.");
    }

    @Test
    public void testLoadScoreFromFile() {
        Score.SaveScorelvl(2, 1, 100, PATH);
        int loadedScore = Score.LoadScoreFromSave(2, 1, PATH);
        assertEquals(100, loadedScore, "Le score chargé doit correspondre au score enregistré.");
    }

    @Test
    public void testSetScore() {
        score.setScore(50);
        assertEquals(50, score.getScore(), "Le score doit être mis à jour correctement.");
    }

    @Test
    public void testResetScore() {
        score.setScore(20);
        score.resetScore();
        assertEquals(0, score.getScore(), "Le score doit être réinitialisé à 0.");
    }

    @Test
    public void testUpdateBestScore() {
        Score.SaveScorelvl(3, 1, 0, PATH);
        Score.SaveScorelvl(3, 1, 150, PATH);
        int updatedScore = Score.LoadScoreFromSave(3, 1, PATH);
        assertEquals(150, updatedScore, "Le meilleur score doit être mis à jour.");
    }

}