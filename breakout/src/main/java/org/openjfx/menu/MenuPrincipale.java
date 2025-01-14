package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;

public class MenuPrincipale extends Menu {

    // Création des boutons du menu principal
    static Button btnPlay = new Button(width/2 - btnWidth/2, 250, btnWidth, btnHeight);
    static Button btnQuit = new Button(width/2 - btnWidth/2, 250 + btnHeight + 30, btnWidth, btnHeight);

    /**
     * Gère les clics dans le menu principal pour démarrer le jeu ou quitter le jeu.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleMenuPrinc(double mouseX, double mouseY) {
        btnPlay.action(mouseX, mouseY, () -> {
            BreakOut.setInWhichMenu(Menu.MenuType.WORLD_MENU.getIndex());
            BreakOut.setGameStarted(false);
            BreakOut.setInMenu(true);
        });
            
        btnQuit.action(mouseX, mouseY, () -> {
            System.exit(0);
        });
    }

    /**
     * Affiche le menu principal avec les boutons "Jouer" et "Quitter".
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (principal).
     */
    static public void drawMenuPrinc(GraphicsContext gc) {
        btnPlay.draw(gc, "Jouer", "#FFFFFF");
        btnQuit.draw(gc, "Quitter", "#FFFFFF");
    }


}
