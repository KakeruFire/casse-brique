package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Button;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class MenuPrincipale extends Menu {

    // Création des boutons du menu principal
    static Button btnPlay = new Button((width - btnWidth) / 2, 300, btnWidth, btnHeight);
    static Button btnQuit = new Button((width - btnWidth) / 2, 400, btnWidth, btnHeight);

    /**
     * Gère les clics dans le menu principal pour démarrer le jeu ou quitter le jeu.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleMenuPrinc(double mouseX, double mouseY) {
        if (btnPlay.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(1);
            BreakOut.setGameStarted(false);
            BreakOut.setInMenu(true);
        } else if (btnQuit.isButtonClicked(mouseX, mouseY)) {
            System.exit(0);
        }
    }

    /**
     * Affiche le menu principal avec les boutons "Jouer" et "Quitter".
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (principal).
     */
    public static void drawMenuPrinc(GraphicsContext gc) {
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnPlay.draw(gc, "Jouer", "#402E2A");
        btnQuit.draw(gc, "Quitter", "#402E2A");
    }

}
