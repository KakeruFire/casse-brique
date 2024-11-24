package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.openjfx.IA.IAPlateforme;
import org.openjfx.Sprites.*;

class TestCollisionManager {

    private Balle balleMock;
    private Brick[][] bricksMock;
    private FinalFlash finalFlashMock;
    private Score scoreMock;
    private Sound soundMock;
    private Plateforme plateformeMock;
    private IAPlateforme iaMock;

    @BeforeEach
    void setUp() {
        balleMock = Mockito.mock(Balle.class);
        bricksMock = new Brick[5][5];
        finalFlashMock = Mockito.mock(FinalFlash.class);
        scoreMock = Mockito.mock(Score.class);
        soundMock = Mockito.mock(Sound.class);
        plateformeMock = Mockito.mock(Plateforme.class);
        iaMock = Mockito.mock(IAPlateforme.class);
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testHandleBrickCollisions_AllBricksDestroyed() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                bricksMock[i][j] = Mockito.mock(Brick.class);
                Mockito.when(bricksMock[i][j].isDead()).thenReturn(true);
            }
        }

        CollisionManager.handleBrickCollisions(balleMock, bricksMock, finalFlashMock, 0, scoreMock, soundMock);

        Mockito.verify(scoreMock, Mockito.never()).setScore(Mockito.anyInt());
        assertTrue(BreakOut.getIsGameOver());
    }

    @Test
    void testHandlePlatformCollision() {
        Mockito.when(plateformeMock.checkCollision(balleMock, false)).thenReturn(true);

        CollisionManager.handlePlatformCollision(balleMock, plateformeMock);

        Mockito.verify(balleMock).reboundVertical();
    }

    @Test
    void testHandlePlatformCollisionWithIA() {
        Mockito.when(iaMock.checkCollision(balleMock, true)).thenReturn(true);

        CollisionManager.handlePlatformCollisionWithIA(balleMock, iaMock);

        Mockito.verify(balleMock).reboundVertical();
    }

    @Test
    void testHandleWallCollisions_Horizontal() {
        Mockito.when(balleMock.checkCollisionWithWallHori(800)).thenReturn(true);

        CollisionManager.handleWallCollisions(balleMock, 800);

        Mockito.verify(balleMock).reboundHorizontal();
    }

    @Test
    void testHandleWallCollisions_Vertical() {
        Mockito.when(balleMock.checkCollisionWithWallVerti()).thenReturn(true);

        CollisionManager.handleWallCollisions(balleMock, 800);

        Mockito.verify(balleMock).reboundVertical();
    }

    @Test
    @Disabled("Test temporairement désactivé pour maintenance")
    void testHandleGroundCollision() {
        Mockito.when(balleMock.checkCollisionWithGround(plateformeMock)).thenReturn(true);

        CollisionManager.handleGroundCollision(balleMock, plateformeMock);

        Mockito.verify(balleMock).checkCollisionWithGround(plateformeMock);
        assertEquals(3, BreakOut.getNbDeVies() - 1); // Teste la perte de vies
    }
}
