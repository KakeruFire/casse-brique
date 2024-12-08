package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

class TestBrickMulti {

    private BrickMulti brick;

    @BeforeEach
    void setUp() {
        // Initialisation d'une instance BrickMulti pour les tests
        brick = new BrickMulti(50, 100, 3, "Bricks/redBrick");
    }

    @Test
    void testConstructor() {
        // Test des attributs après la création de l'objet
        assertEquals(50, brick.getPosX(), "La position X de la brique est incorrecte.");
        assertEquals(100, brick.getPosY(), "La position Y de la brique est incorrecte.");
        assertEquals(3, brick.getResistance(), "La résistance de la brique est incorrecte.");
        assertEquals("Bricks/redBrick", brick.getImage(), "Le chemin de l'image est incorrect.");
    }

    @Test
    void testGetters() {
        // Test des getters statiques
        assertEquals(25, BrickMulti.getBrickWidth(), "La largeur des briques est incorrecte.");
        assertEquals(80, BrickMulti.getBrickHeight(), "La hauteur des briques est incorrecte.");
        assertEquals(2, BrickMulti.getGap(), "L'espace entre les briques est incorrect.");
    }

    @Test
    void testSetBricks1() {
        // Test de modification du tableau Bricks1
        BrickMulti[][] testBricks1 = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()];
        BrickMulti.setBricks1(testBricks1);
        assertSame(testBricks1, BrickMulti.getBricks1(), "Le tableau Bricks1 n'a pas été correctement défini.");
    }

    @Test
    void testSetBricks2() {
        // Test de modification du tableau Bricks2
        BrickMulti[][] testBricks2 = new BrickMulti[LevelsMulti.getBrickRows()][LevelsMulti.getBrickCols()];
        BrickMulti.setBricks2(testBricks2);
        assertSame(testBricks2, BrickMulti.getBricks2(), "Le tableau Bricks2 n'a pas été correctement défini.");
    }

    @Test
    void testBrickInit() {
        // Test de la méthode brickInit
        assertDoesNotThrow(() -> BrickMulti.brickInit(1), "La méthode brickInit a levé une exception inattendue.");
    }

    @Test
    void testDisplay() {
        // Test de la méthode display
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        BrickMulti[][] bricks1 = BrickMulti.getBricks1();
        BrickMulti[][] bricks2 = BrickMulti.getBricks2();

        // Ajouter une brique à chaque tableau pour tester l'affichage
        bricks1[0][0] = new BrickMulti(50, 50, 2, "Bricks/blueBrick");
        bricks2[0][0] = new BrickMulti(700, 500, 2, "Bricks/greenBrick");

        BrickMulti.display(gc);

        // Vérification basique : Pas d'erreurs lors de l'appel
        assertNotNull(bricks1[0][0], "La brique 1 n'a pas été correctement initialisée.");
        assertNotNull(bricks2[0][0], "La brique 2 n'a pas été correctement initialisée.");
    }
}
