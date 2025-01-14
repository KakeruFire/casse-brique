package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gamemanager.GameManager;

import javafx.scene.canvas.GraphicsContext;

/**
 * Classe LvlMenu gère le menu des niveaux.
 * Cette classe contient les boutons des niveaux 1 à 10 et elle les gère pour les mondes 1 et 2.
 * Avec un bouton Retour pour revenir au menu des modes de jeu (ou des mondes).
 * 
 * @author Catherine Lin
 * @version 2.0
 */
public class LvlMenu extends Menu {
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

        if (inWhichMenu == 4) { // Si on est dans le menu du boss
            setDisableBtnsBoss(false);
            drawBossBtns(gc);
            setDisableLvlBtns(true);
        } else {
            displayLvlBtns(gc);
            setDisableLvlBtns(false);
            BossMenu.btnBoss.setDisable(true);
        }

    }

    /**
     * Méthode qui active ou désactive les boutons de boss.
     * 
     * @param disabled : true = désactivé ; false = activé.
     */
    public static void setDisableBtnsBoss(boolean disabled){
        BossMenu.btnBoss.setDisable(disabled);
        BossMenu.btnBoss2.setDisable(disabled);
    }

    /**
     * Méthode qui dessine les boutons de Boss : Phase 1 et 2.
     * 
     * @param gc Le contexte graphique dans lequel on va dessiner les boutons.
     */
    public static void drawBossBtns(GraphicsContext gc){
        BossMenu.btnBoss.draw(gc, "Phase 1", "#402EAA");
        BossMenu.btnBoss2.draw(gc, "Phase 2", "#402EAA");
    }
}
