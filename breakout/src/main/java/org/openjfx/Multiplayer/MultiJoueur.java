package org.openjfx.Multiplayer;

import org.openjfx.Sprites.Plateforme;

import javafx.scene.canvas.GraphicsContext;

import org.openjfx.Sprites.Balle;
import org.openjfx.Main.BreakOut;
import org.openjfx.Main.CollisionManager;
import org.openjfx.Multiplayer.BrickMulti;
import org.openjfx.Multiplayer.Controller;
import org.openjfx.Multiplayer.LevelsMulti;

public class MultiJoueur {

    // Initialisation de la plateforme
    private static Controller joueur1 = new Controller(200, BreakOut.getScreenHeight() / 2, 20, 100, "newplat.png");
    private static Controller joueur2 = new Controller(BreakOut.getScreenWidth() - 200, BreakOut.getScreenHeight() / 2,
            20, 100, "newplat.png");

    private static Balle balle = BreakOut.getInstance().getBalle();
    // Initialisation des briques

    private int brickRows = LevelsMulti.getBrickRows();
    private int brickCols = LevelsMulti.getBrickCols();
    private BrickMulti[][] Bricks = BrickMulti.getBricks();
    private int gap = BrickMulti.getGap();

    public static Controller getPlayer1() {
        return joueur1;
    }

    public static Controller getPlayer2() {
        return joueur2;
    }

    private static int totalLevels = 1;

    public static void initLevel() {
        // Initialisation des niveaux
        LevelsMulti.initLevels(totalLevels);
        balle.multiLaunch();
        LevelsMulti.levelInit(LevelsMulti.tableauInitMulti());
    }

    public static void run(GraphicsContext gc) {

        BrickMulti.display(gc);
        // Gérer les mouvements des plateformes
        joueur1.updatePosController();
        joueur2.updatePosController();

        if (balle.getPosY() + balle.getHeight() >= BreakOut.getScreenHeight()) {
            balle.setVy(-balle.getVy());
        }
        // Mettre à jour la position de la balle
        balle.updatePosition(joueur1, true);
        balle.updatePosition(joueur2, true);

        // Dessiner les éléments
        joueur1.drawH(gc);
        joueur2.drawH(gc);

        // Collision avec la balle
        joueur1.collision(balle);
        joueur2.collision(balle);
    }

}