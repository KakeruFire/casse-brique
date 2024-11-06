import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Brick;
import org.openjfx.BreakOut;

class TestBalle {

    private Balle balle;
    private Plateforme plateforme;
    private BreakOut breakout;

    private Balle balleTest;

    @BeforeEach
    void setUp1() {
        int initialSpeed = 3;
        balleTest = new Balle(initialSpeed);
    }

    @Test
    void testAdjustVyWhenVyIsZero() {
        balleTest.setVy(0);
        balleTest.adjustVy();
        assertEquals(balleTest.getVmin(), balleTest.getVy(),
                "La méthode n'a pas correctement ajusté vy lorsque celui-ci est nul.");
    }

    @Test
    void testAdjustVyWhenVyIsNonZero() {
        balleTest.setVy(2); // valeur non nulle
        balleTest.adjustVy();
        assertEquals(2, balleTest.getVy(), "La méthode ne devrait pas modifier vy lorsqu'il est déjà non nul.");
    }

    @BeforeEach
    void setUp2() {
        int initialSpeed = 3;
        balle = new Balle(initialSpeed);
        plateforme = new Plateforme(100, 300, ""); // Exemple de position de plateforme
    }

    @Test
    void testInitialSpeed() {
        assertEquals(3, balle.getSpeed());
        assertEquals(3, balle.getVx());
        assertEquals(3, balle.getVy());
    }

    @Test
    void testAdjustSpeed() {
        balle.setVx(1);
        balle.setVy(6);
        balle.adjustSpeed();
        assertEquals(balle.getVmin(), Math.abs(balle.getVx()));
        assertEquals(balle.getVmax(), Math.abs(balle.getVy()));
    }

    @Test
    void testIncreaseSpeed() {
        balle.increaseSpeed();
        assertEquals(4, Math.abs(balle.getVx()));
        assertEquals(4, Math.abs(balle.getVy()));
    }

    @Test
    void testDecreaseSpeed() {
        balle.increaseSpeed(); // Set speed higher first
        balle.decreaseSpeed();
        assertEquals(3, Math.abs(balle.getVx()));
        assertEquals(3, Math.abs(balle.getVy()));
    }

    // @Test
    // void testCheckCollisionWithRaquette() {
    // balle.setPosition(518, 698); // Position proche de la
    // // plateforme
    // assertTrue(balle.checkCollisionWithRaquette(plateforme));
    // }

    @Test
    void testChangeTrajectory() {
        balle.changeTrajectory(1);
        assertEquals(-6, balle.getVx()); // Vérifie déviation forte gauche
        balle.changeTrajectory(8);
        assertEquals(6, balle.getVx()); // Vérifie déviation forte droite
    }

    @Test
    void testReboundHorizontal() {
        balle.reboundHorizontal();
        assertEquals(-balle.getSpeed(), balle.getVx());
    }

    @Test
    void testReboundVertical() {
        balle.reboundVertical();
        assertEquals(-balle.getSpeed(), balle.getVy());
    }

    @Test
    void testLimitSpeed() {
        balle.setVx(10);
        balle.setVy(10);
        balle.limitSpeed();
        int speedLimit = (int) Math.sqrt(balle.getVx() * balle.getVx() + balle.getVy() * balle.getVy());
        assertTrue(speedLimit <= balle.getVmax());
    }

    // @Test
    // void testCheckCollisionWithWall() {
    // balle.setPosition(breakout.getScreenWidth1(), balle.getPosY());
    // assertTrue(balle.checkCollisionWithWallHori(breakout.getScreenWidth1()));

    // balle.setPosition(balle.getPosX(), 45);
    // assertTrue(balle.checkCollisionWithWallVerti());
    // }

    @Test
    void testResetPosition() {
        balle.resetPosition(plateforme);
        assertEquals(plateforme.getPosX() + plateforme.getWidth() / 2, balle.getPosX());
        assertEquals(plateforme.getPosY() - balle.getRad() - 2, balle.getPosY());
    }

    @Test
    void testPauseAndResume() {
        balle.pause();
        assertEquals(0, balle.getVx());
        assertEquals(0, balle.getVy());

        balle.resume();
        assertEquals(3, balle.getVx());
        assertEquals(3, balle.getVy());
    }
}
