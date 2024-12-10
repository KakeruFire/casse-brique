package org.openjfx;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.file.*;
import java.util.*;

class TestScoreManager {
    private static final String TEMP_SCORE_FILE = "temp_scores.json";
    private ScoreManager scoreManager;

    @BeforeEach
    void setUp() throws IOException {
        // Remplace le fichier de score par un fichier temporaire
        File tempFile = new File(TEMP_SCORE_FILE);
        if (!tempFile.exists()) {
            tempFile.createNewFile();
        }
        ScoreManager.SCORE_FILE = TEMP_SCORE_FILE; // Remplacement pour les tests
        scoreManager = new ScoreManager();
    }

    @AfterEach
    void tearDown() throws IOException {
        // Supprime le fichier temporaire après chaque test
        Files.deleteIfExists(Paths.get(TEMP_SCORE_FILE));
    }

    @Test
    void testGetHighScore_NoScores() {
        int score = scoreManager.getHighScore("Monde1", "Niveau1");
        assertEquals(0, score, "Le score devrait être 0 si aucun score n'est enregistré.");
    }

    @Test
    void testUpdateHighScore_NewHighScore() {
        scoreManager.updateHighScore("Monde1", "Niveau1", 100);
        int score = scoreManager.getHighScore("Monde1", "Niveau1");
        assertEquals(100, score, "Le score devrait être mis à jour avec le nouveau score.");
    }

    @Test
    void testUpdateHighScore_LowerScoreIgnored() {
        scoreManager.updateHighScore("Monde1", "Niveau1", 100);
        scoreManager.updateHighScore("Monde1", "Niveau1", 50);
        int score = scoreManager.getHighScore("Monde1", "Niveau1");
        assertEquals(100, score, "Un score inférieur ne devrait pas remplacer le score actuel.");
    }

    @Test
    void testResetScores() {
        scoreManager.updateHighScore("Monde1", "Niveau1", 100);
        scoreManager.resetScores();
        int score = scoreManager.getHighScore("Monde1", "Niveau1");
        assertEquals(0, score, "Après une réinitialisation, tous les scores devraient être à 0.");
    }

    @Test
    void testLoadScores_FileExists() throws IOException {
        // Écrit des scores dans le fichier temporaire
        try (Writer writer = new FileWriter(TEMP_SCORE_FILE)) {
            writer.write("{\"Monde1\":{\"Niveau1\":100}}");
        }

        scoreManager.loadScores();
        int score = scoreManager.getHighScore("Monde1", "Niveau1");
        assertEquals(100, score, "Le score devrait être chargé correctement à partir du fichier.");
    }

    @Test
    void testSaveScores_FileCreatedAndSaved() {
        scoreManager.updateHighScore("Monde1", "Niveau1", 200);

        File file = new File(TEMP_SCORE_FILE);
        assertTrue(file.exists(), "Le fichier de scores devrait être créé.");
        assertTrue(file.length() > 0, "Le fichier de scores ne devrait pas être vide.");
    }
}
