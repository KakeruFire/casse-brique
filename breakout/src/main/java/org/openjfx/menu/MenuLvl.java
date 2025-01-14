package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gamemanager.GameManager;

import javafx.scene.canvas.GraphicsContext;

public class MenuLvl extends Menu {
    // Largeur et Hauteur de l'écran de jeu
    private static final int width = BreakOut.getScreenWidth();
    private static final int height = BreakOut.getScreenHeight();

    // Dimensions des boutons
    public final static int btnWidth = width / 5;
    public final static int btnHeight = height / 10;

    // Espaces entre colonnes et lignes pour les boutons des niveaux
    int gapX = 20; // Espace entre les colonnes
    int gapY = 15; // Espace entre les lignes

    // Création des boutons du menu des niveaux
    static Button[] lvlBtns = {
            new Button((width + btnWidth) / 4, 200, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + btnWidth + 20, 200, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + 15 + btnHeight, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + 15 + btnHeight, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + (15 + btnHeight) * 2, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 2, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + (15 + btnHeight) * 3, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 3, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + (15 + btnHeight) * 4, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 4, btnWidth, btnHeight)
    };

    /**
     * Gère les clics de souris pour le menu de sélection des niveaux.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleLvlMenu(double mouseX, double mouseY) {
        for (int i = 0; i < lvlBtns.length; i++) {

            if (lvlBtns[i].isButtonClicked(mouseX, mouseY)) {
                BreakOut.setCurrentLvl(i);
                GameManager.chargerNiveau();
                return;
            }
        }
        Menu.handleRetourClick(mouseX, mouseY);
    }

    /**
     * Affiche les boutons de niveaux.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les boutons.
     */
    public static void displayLvlBtns(GraphicsContext gc) {
        for (int i = 0; i < lvlBtns.length; i++) {
            Button lvlBtn = lvlBtns[i];
            lvlBtn.draw(gc, String.valueOf(i + 1), "#FFFFFF");
        }
    }

    /**
     * Désactive ou active les boutons de niveau.
     * 
     * @param disabled Si `true`, les boutons de niveau sont désactivés; sinon, ils
     *                 sont activés.
     */
    public static void setDisableLvlBtns(boolean disabled) {
        for (int i = 0; i < lvlBtns.length; i++) {
            Button lvlBtn = lvlBtns[i];
            lvlBtn.setDisable(disabled);
        }
    }

    /**
     * Affiche le menu de sélection des niveaux avec les boutons pour chaque niveau
     * et un bouton de retour, en les répartissant sur deux colonnes.
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (des niveaux).
     */
    public static void drawLvlMenu(GraphicsContext gc, int inWhichMenu) {

        Menu.btnRetour.setPosX((width - btnWidth) / 2 - 200);
        Menu.btnRetour.draw(gc, "", "#402E2E");

        if (inWhichMenu == 4) { // Si on est dans le menu des niveaux du monde 3
            MenuBoss.btnBoss.setDisable(false);
            MenuBoss.btnBoss2.setDisable(false);
            MenuBoss.btnBoss.draw(gc, "Phase 1", "#402EAA");
            MenuBoss.btnBoss2.draw(gc, "Phase 2", "#402EAA");
            setDisableLvlBtns(true);
        } else {
            displayLvlBtns(gc);
            setDisableLvlBtns(false);
            MenuBoss.btnBoss.setDisable(true);
        }

    }

}
