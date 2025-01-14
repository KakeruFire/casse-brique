package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.AfterClass;
import org.junit.jupiter.api.AfterEach;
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

    @AfterEach
    public void restoreBestScore() {
        int bestScoreBeforeTests = Score.LoadScoreFromSave(1, 1, PATH);
        Score.SaveScorelvl(1, 1, bestScoreBeforeTests, PATH);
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

    @Test
    public void testResetAllScore() {
    
        Score.SaveScorelvl(1, 1, 50, PATH);
        Score.SaveScorelvl(1, 2, 75, PATH);
        Score.SaveScorelvl(2, 1, 100, PATH);
    
        assertEquals(50, Score.LoadScoreFromSave(1, 1, PATH), "Le score du joueur 1 au niveau 1 devrait être 50.");
        assertEquals(75, Score.LoadScoreFromSave(1, 2, PATH), "Le score du joueur 2 au niveau 1 devrait être 75.");
        assertEquals(100, Score.LoadScoreFromSave(2, 1, PATH), "Le score du joueur 1 au niveau 2 devrait être 100.");
    
        Score.newFileScore(PATH);
    
        assertEquals(0, Score.LoadScoreFromSave(1, 1, PATH), "Le score du joueur 1 au niveau 1 devrait être réinitialisé à 0.");
        assertEquals(0, Score.LoadScoreFromSave(1, 2, PATH), "Le score du joueur 2 au niveau 1 devrait être réinitialisé à 0.");
        assertEquals(0, Score.LoadScoreFromSave(2, 1, PATH), "Le score du joueur 1 au niveau 2 devrait être réinitialisé à 0.");
    }

    @AfterClass
    public void deleatefiletest(){
        File file = new File(PATH);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("Le fichier a été supprimé avec succès.");
            } else {
                System.out.println("Échec de la suppression du fichier.");
            }
        } else {
            System.out.println("Le fichier n'existe pas.");
        }
    }

}