// package org.openjfx;

//! A refaire.

// import static org.junit.jupiter.api.Assertions.*;

// import org.junit.jupiter.api.AfterEach;
// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;
// import java.io.IOException;

// public class TestScore {
//     private Score score;
//     private int bestScoreBeforeTests;

//     @BeforeEach
//     public void setUp() {
//         score = new Score();
//         bestScoreBeforeTests = score.loadScore();
//     }

//     @AfterEach
//     public void RemettreLeVraiMeilleurScore() {
//         score.saveScore(bestScoreBeforeTests);
//     }

//     @Test
//     public void testScoreInitial() {
//         assertEquals(0, score.getScore());
//     }

//     @Test
//     public void testChargerScoreDepuisFichier() throws IOException {
//         // Simuler l'écriture d'un score dans le fichier
//         score.saveScore(100);
//         Score nouveauScore = new Score();
//         assertEquals(100, nouveauScore.loadScore());
//     }

//     @Test
//     public void testDefinirScore() {
//         score.setScore(50);
//         assertEquals(50, score.getScore());
//     }

//     @Test
//     public void testReinitialiserScore() {
//         score.setScore(20);
//         score.resetScore();
//         assertEquals(0, score.getScore());
//     }

//     @Test
//     public void testFinDePartieMetAJourMeilleurScore() {
//         // Réinitialiser le meilleur score avant de commencer
//         score.resetBestScore(); // Met le score sauvegardé à 0 pour le test

//         // Définir le score pour ce test
//         score.setScore(150);
//         score.onGameOver();
//         // Définir le score pour ce test
//         score.setScore(150);
//         score.onGameOver();

//         // Vérifier si le meilleur score a bien été mis à jour
//         assertEquals(150, score.loadScore());
//     }
// }
