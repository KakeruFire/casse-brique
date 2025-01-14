package org.openjfx.menu;

import org.openjfx.Multiplayer.MultiJoueur;
import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;

public class MenuMonde extends Menu {

    private static int inWichWorld; // Informe dans quel monde on est
    // Création des boutons du menu des mondes
    static Button[] worldBtns = new Button[4];

    static {
        for (int i = 0; i < worldBtns.length; i++) {
            worldBtns[i] = new Button((width - btnWidth) / 2, 200 + i * 100, btnWidth, btnHeight);
        }
    }

    /**
     * Méthode qui permet d'obtenir la valeur de inWichWorld qui informe dans quel
     * monde on est
     * 
     * @return un entier étant la valeur de inWichWorld
     */
    public static int getInWichWorld() {
        return inWichWorld;
    }

    /**
     * Méthode qui permet de modifier la valeur de inWichWorld qui informe dans quel
     * monde on est
     * 
     * @param inWinchWorld de type entier qui est le nouveau inWichWorld
     */
    public static void setInWichWorld(int inWichWorld) {
        MenuMonde.inWichWorld = inWichWorld;
    }

    /**
     * Gère les clics dans le menu des mondes pour naviguer entre différents mondes
     * du jeu.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleWorldMenu(double mouseX, double mouseY) {
        for (int i = 0; i < worldBtns.length - 1; i++) {
            if (worldBtns[i].isButtonClicked(mouseX, mouseY)) {
                BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() + i + 1);
                inWichWorld = i + 1;
            }
        }
        worldBtns[3].action(mouseX, mouseY, () -> {
            MultiJoueur.reset();
            BreakOut.setMultiplayer(true);
            BreakOut.setGameStarted(true);
            BreakOut.setInMenu(false);
            inWichWorld = 4;
        });
        Menu.handleRetourClick(mouseX, mouseY);
    }

    /**
     * Affiche le menu de sélection des mondes avec les boutons pour chaque monde et
     * un bouton de retour.
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (des mondes).
     */
    public static void drawWorldMenu(GraphicsContext gc) {
        worldBtns[0].draw(gc, "Monde 1", "#FFFFFF");
        worldBtns[1].draw(gc, "Monde 2", "#FFFFFF");
        worldBtns[2].draw(gc, "HARDCORE", "#FFFFFF");
        worldBtns[3].draw(gc, "CO-OP", "#FFFFFF");
        btnRetour.setPosX((width - btnWidth) / 2 - 100);
        btnRetour.draw(gc, "", "#402E2E");
    }

}
