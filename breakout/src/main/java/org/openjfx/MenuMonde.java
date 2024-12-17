package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Button;

import javafx.scene.canvas.GraphicsContext;

public class MenuMonde extends Menu {

    private static int inWichWorld; // Informe dans quel monde on est
    // Création des boutons du menu des mondes
    static Button btnMUn = new Button((width - btnWidth) / 2, 250, btnWidth, btnHeight);
    static Button btnMDeux = new Button((width - btnWidth) / 2, 350, btnWidth, btnHeight);
    static Button btnMTrois = new Button((width - btnWidth) / 2, 450, btnWidth, btnHeight);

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
        Button[] worldBtns = { btnMUn, btnMDeux, btnMTrois };
        for (int i = 0; i < worldBtns.length; i++) {
            if (worldBtns[i].isButtonClicked(mouseX, mouseY)) {
                BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() + i + 1);
                inWichWorld = i + 1;
            }
        }
        Menu.handleRetourClick(mouseX, mouseY);
    }

    /**
     * Affiche le menu de sélection des mondes avec les boutons pour chaque monde et
     * un bouton de retour.
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (des mondes).
     */
    public static void drawWorldMenu(GraphicsContext gc) {
        btnMUn.draw(gc, "Monde 1", "#FFFFFF");
        btnMDeux.draw(gc, "Monde 2", "#FFFFFF");
        btnMTrois.draw(gc, "HARDCORE", "#FFFFFF"); 
        btnRetour.setPosX((width-btnWidth)/2 - 50);
        btnRetour.draw(gc, "","#402E2E");
    }


}
