package org.openjfx.menu;

import org.openjfx.Multiplayer.MultiJoueur;
import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;

/**
 * Classe WorldMenu qui représente le menu des modes de jeu (ou des mondes) dans lequel on peut choisir un mode de jeu.
 * Elle gère les clics sur les boutons et gère aussi le dessin du menu.
 * Sachant que : 
 * - le Monde 1 reprend les règles basiques du Casse-Briques.
 * - le Monde 2 reprend les règles du Monde 1 mais en rajoutant des power-up et un Final Flash.
 * - HARDCORE représente un mode de jeu extrême (très difficile) avec un Boss en 2 Phases.
 * - Multiplayer est un mode de jeu qui permettra à 2 joueurs de jouer l'un contre l'autre sur un ordinateur.
 * 
 * @author Catherine Lin
 * @version 2.0
 */
public class WorldMenu extends Menu {

    private static int inWhichWorld; // Informe dans quel monde on est
    // Création des boutons du menu des mondes
    static Button[] worldBtns = new Button[4];

    static String[] worldBtnsName = {"Monde 1", "Monde 2", "HARDCORE", "Multiplayer"};

    static {
        for (int i = 0; i < worldBtns.length; i++) {
            worldBtns[i] = new Button((width - btnWidth) / 2, 200 + i * 100, btnWidth, btnHeight);
        }
    }

    /**
     * Méthode qui permet d'obtenir la valeur de inWhichWorld qui informe dans quel
     * monde on est
     * 
     * @return un entier étant la valeur de inWhichWorld
     */
    public static int getInWhichWorld() {
        return inWhichWorld;
    }

    /**
     * Méthode qui permet de modifier la valeur de inWhichWorld qui informe dans quel
     * monde on est
     * 
     * @param inWhichWorld de type entier qui est le nouveau inWhichWorld
     */
    public static void setInWhichWorld(int inWhichWorld) {
        WorldMenu.inWhichWorld = inWhichWorld;
    }

    /**
     * Gère les clics dans le menu des mondes pour naviguer entre différents mondes
     * du jeu.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleWorldMenu(double mouseX, double mouseY) {
        for (int i = 0; i < worldBtns.length - 1; i++) { // Boutons Monde 1, Monde 2, HARDCORE
            if (worldBtns[i].isButtonClicked(mouseX, mouseY)) {
                BreakOut.setInWhichMenu(Menu.MenuType.WORLD_MENU.getIndex() + i + 1);
                inWhichWorld = i + 1;
            }
        }
        worldBtns[3].action(mouseX, mouseY, () -> { // Bouton CO-OP
            MultiJoueur.reset();
            BreakOut.setMultiplayer(true);
            inGame();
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
        drawWorldBtns(gc);
        btnRetour.setPosX((width - btnWidth) / 2 - 100);
        btnRetour.draw(gc, "", "#402E2E");
    }

    /**
     * Dessine les boutons de chaque monde avec le nom des boutons associé.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner les boutons.
     */
    public static void drawWorldBtns(GraphicsContext gc){
        for (int i = 0; i < worldBtns.length; i++) {
            worldBtns[i].draw(gc, worldBtnsName[i], "#FFFFFF");
        }
    }
}
