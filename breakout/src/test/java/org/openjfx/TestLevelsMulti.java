package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestLevelsMulti {

    @Test
    void testInitLevels_validInput() {
        // Initialisation avec un nombre valide de niveaux
        int totalLevels = 3;
        LevelsMulti.initLevels(totalLevels);
        assertNotNull(LevelsMulti.getLevel());
        assertEquals(totalLevels, LevelsMulti.getLevel().length);
    }

    @Test
    void testInitLevels_invalidInput() {
        // Initialisation avec un nombre de niveaux invalide
        assertThrows(IllegalArgumentException.class, () -> LevelsMulti.initLevels(0));
    }

    @Test
    void testGetLevel_uninitialized() {
        // Vérification qu'une exception est levée si les niveaux ne sont pas
        // initialisés
        assertThrows(IllegalStateException.class, LevelsMulti::getLevel);
    }

    @Test
    void testAleaLevel_validDifficulty() {
        // Génération d'un niveau aléatoire avec une difficulté valide
        int difficulty = 3;
        int[][] level = LevelsMulti.aleaLevel(difficulty);
        assertNotNull(level);
        assertEquals(LevelsMulti.getBrickRows(), level.length);
        assertEquals(LevelsMulti.getBrickCols(), level[0].length);
    }

    @Test
    void testAleaLevel_invalidDifficulty() {
        // Génération d'un niveau aléatoire avec une difficulté invalide
        int difficulty = -1;
        int[][] level = LevelsMulti.aleaLevel(difficulty);
        assertNotNull(level);
        assertEquals(LevelsMulti.getBrickRows(), level.length);
        assertEquals(LevelsMulti.getBrickCols(), level[0].length);
    }

    @Test
    void testLevelInit_validInput() {
        // Initialisation des niveaux pour deux joueurs
        LevelsMulti.initLevels(1); // Initialiser les niveaux
        int[][] levelJ1 = LevelsMulti.tableauInitMulti1();
        int[][] levelJ2 = LevelsMulti.tableauInitMulti2();

        assertDoesNotThrow(() -> LevelsMulti.levelInit(levelJ1, levelJ2));
        assertNotNull(BrickMulti.getBricks1());
        assertNotNull(BrickMulti.getBricks2());
    }

    @Test
    void testLevelInit_uninitializedLevels() {
        // Vérifier qu'une exception est levée si les niveaux ne sont pas initialisés
        int[][] levelJ1 = LevelsMulti.tableauInitMulti1();
        int[][] levelJ2 = LevelsMulti.tableauInitMulti2();

        assertThrows(IllegalStateException.class, () -> LevelsMulti.levelInit(levelJ1, levelJ2));
    }

    @Test
    void testGetBrickRows() {
        // Vérifier la constante des lignes de briques
        assertEquals(12, LevelsMulti.getBrickRows());
    }

    @Test
    void testGetBrickCols() {
        // Vérifier la constante des colonnes de briques
        assertEquals(3, LevelsMulti.getBrickCols());
    }

    @Test
    void testTableauInitMulti1() {
        // Vérifier le tableau initialisé pour le joueur 1
        int[][] table = LevelsMulti.tableauInitMulti1();
        assertNotNull(table);
        assertEquals(8, table.length); // Vérifier le nombre de lignes
        assertEquals(3, table[0].length); // Vérifier le nombre de colonnes
    }

    @Test
    void testTableauInitMulti2() {
        // Vérifier le tableau initialisé pour le joueur 2
        int[][] table = LevelsMulti.tableauInitMulti2();
        assertNotNull(table);
        assertEquals(8, table.length); // Vérifier le nombre de lignes
        assertEquals(3, table[0].length); // Vérifier le nombre de colonnes
    }
}
