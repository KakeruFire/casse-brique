package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.openjfx.*;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.StartWithBalle;

class GameManagerTest {

    private Score scoreMock;
    private Balle balleMock;
    private Plateforme plateformeMock;

    @BeforeEach
    void setUp() {
        scoreMock = Mockito.mock(Score.class);
        balleMock = Mockito.mock(Balle.class);
        plateformeMock = Mockito.mock(Plateforme.class);
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testResetGame() {
        GameManager.resetGame(scoreMock, true);

        Mockito.verify(scoreMock).onGameOver();
        assertTrue(BreakOut.getInMenu());
        assertEquals(5, BreakOut.getInWhichMenu());
        assertFalse(BreakOut.getIsGameOver());
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testReloadLevel_LoseWithLives() {
        BreakOut.setNbDeVies(3);
        GameManager.reloadLevel(balleMock, plateformeMock, true);

        assertEquals(2, BreakOut.getNbDeVies());
        Mockito.verify(balleMock).resetPosition(plateformeMock);
        Mockito.verify(balleMock).updatePosition(plateformeMock);
        assertTrue(Balle.getisStuck());
        assertFalse(StartWithBalle.getIsMoving());
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testReloadLevel_LoseNoLives() {
        BreakOut.setNbDeVies(0);
        GameManager.reloadLevel(balleMock, plateformeMock, true);

        assertEquals(3, BreakOut.getNbDeVies());
        Mockito.verifyNoInteractions(balleMock); // Pas de reset si plus de vies
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testChargerNiveau() {
        BreakOut.setCurrentLvl(1);
        GameManager.chargerNiveau();

        assertTrue(BreakOut.getGameStarted());
        assertFalse(BreakOut.getInMenu());
        assertTrue(Balle.getisStuck());
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testPauseGame() {
        GameManager.pauseGame();
        assertTrue(BreakOut.getIsPaused());
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testResumeGame() {
        GameManager.resumeGame();
        assertFalse(BreakOut.getIsPaused());
    }
}
