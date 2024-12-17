package org.openjfx;

import javafx.scene.canvas.GraphicsContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openjfx.Main.BreakOut;
import org.openjfx.Multiplayer.Controller;
import org.openjfx.Multiplayer.LevelsMulti;
import org.openjfx.Multiplayer.MultiJoueur;
import org.openjfx.Multiplayer.ScoreMulti;
import org.openjfx.Sprites.Balle;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TestMultiJoueur {

    private Balle mockBalle;
    private GraphicsContext mockGraphicsContext;
    private BreakOut mockBreakOut;

    @BeforeEach
    void setUp() {
        mockBalle = mock(Balle.class);
        mockGraphicsContext = mock(GraphicsContext.class);
        mockBreakOut = mock(BreakOut.class);

        BreakOut.setInstance(mockBreakOut);
        when(mockBreakOut.getBalle()).thenReturn(mockBalle);
        when(mockBreakOut.getScreenHeight()).thenReturn(800);
        when(mockBreakOut.getScreenWidth()).thenReturn(1200);
        when(mockBreakOut.getScoreMulti()).thenReturn(ScoreMulti.getInstance());
    }

    @Test
    void testGetPlayer1() {
        Controller player1 = MultiJoueur.getPlayer1();
        assertNotNull(player1, "Le contrôleur du joueur 1 ne doit pas être null.");
        assertEquals(200, player1.getPosX(), "La position initiale en X de la plateforme du joueur 1 est incorrecte.");
    }

    @Test
    void testGetPlayer2() {
        Controller player2 = MultiJoueur.getPlayer2();
        assertNotNull(player2, "Le contrôleur du joueur 2 ne doit pas être null.");
        assertEquals(1000, player2.getPosX(), "La position initiale en X de la plateforme du joueur 2 est incorrecte.");
    }

    @Test
    void testReset() {
        MultiJoueur.reset();

        // Vérifie que les scores ont été réinitialisés
        assertEquals(0, ScoreMulti.getInstance().getScoreJoueur1(), "Le score du joueur 1 devrait être réinitialisé à 0.");
        assertEquals(0, ScoreMulti.getInstance().getScoreJoueur2(), "Le score du joueur 2 devrait être réinitialisé à 0.");

        // Vérifie que les niveaux ont été initialisés
        verify(mockBalle).multiLaunch();
        assertNotNull(LevelsMulti.tableauInitMulti(), "Le tableau des niveaux multijoueurs ne doit pas être null.");
    }

    @Test
    void testRun_DrawsBriques() {
        MultiJoueur.run(mockGraphicsContext);

        verify(mockGraphicsContext, atLeastOnce()).setFill(any());
        verify(mockGraphicsContext, atLeastOnce()).fillRect(anyDouble(), anyDouble(), anyDouble(), anyDouble());
    }

    @Test
    void testRun_CollisionWithBottomScreen() {
        when(mockBalle.getPosY()).thenReturn(799.0);
        when(mockBalle.getHeight()).thenReturn(10);

        MultiJoueur.run(mockGraphicsContext);

        verify(mockBalle).setVy(-mockBalle.getVy());
    }

    @Test
    void testRun_GameOverWhenTimeUp() {
        ScoreMulti scoreMultiMock = mock(ScoreMulti.class);
        when(scoreMultiMock.isTimeUp()).thenReturn(true);
        when(mockBreakOut.getScoreMulti()).thenReturn(scoreMultiMock);

        MultiJoueur.run(mockGraphicsContext);

        verify(mockGraphicsContext, atLeastOnce()).fillText(eq("Game Over"), anyDouble(), anyDouble());
        assertTrue(BreakOut.getIsGameOver(), "Le jeu devrait être en état 'Game Over' lorsque le temps est écoulé.");
        assertEquals(5, BreakOut.getInWhichMenu(), "Le jeu devrait basculer dans le menu Game Over.");
    }

    @Test
    void testRun_CollisionsWithControllers() {
        MultiJoueur.run(mockGraphicsContext);

        verify(mockBalle, atLeastOnce()).getPosY();
        verify(mockBalle, atLeastOnce()).getVy();

        Controller player1 = MultiJoueur.getPlayer1();
        Controller player2 = MultiJoueur.getPlayer2();

        player1.collision(mockBalle);
        player2.collision(mockBalle);
    }

    @Test
    void testRun_DrawsControllers() {
        MultiJoueur.run(mockGraphicsContext);

        Controller player1 = MultiJoueur.getPlayer1();
        Controller player2 = MultiJoueur.getPlayer2();

        // Vérifie que les plateformes sont dessinées
        verify(mockGraphicsContext, atLeastOnce()).drawImage(any(), eq(player1.getPosX()), eq(player1.getPosY()), anyDouble(), anyDouble());
        verify(mockGraphicsContext, atLeastOnce()).drawImage(any(), eq(player2.getPosX()), eq(player2.getPosY()), anyDouble(), anyDouble());
    }
}
