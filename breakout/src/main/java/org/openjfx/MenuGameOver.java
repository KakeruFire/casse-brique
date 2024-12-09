package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Main.GameManager;
import org.openjfx.Sprites.Button;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class MenuGameOver extends Menu {

    // Création des boutons pour le menu GameOver
    static Button btnMenuPrinc = new Button((width - width / 2) / 2 + (gapX * 2), 500, btnWidth / 2, btnHeight / 2);
    static Button btnRetry = new Button((width - width / 2) / 2 + (gapX * 10), 500, btnWidth / 2, btnHeight / 2);
    static Button btnLvlSuiv = new Button((width + btnWidth) / 6 + 2 * btnWidth, 500, btnWidth / 2, btnHeight / 2);

    /**
     * Gère les clics dans le menu Game Over pour redémarrer le niveau, revenir au
     * menu principal ou aller au niveau suivant (si c'est possible).
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleGameOverMenu(double mouseX, double mouseY) {

        if (btnRetry.isButtonClicked(mouseX, mouseY)) {
            GameManager.chargerNiveau();
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
        } else if (btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            GameManager.resumeGame();
            BreakOut.setGameStarted(false);
            BreakOut.setInWhichMenu(1); // Revient dans le menu des mondes
            BreakOut.setInMenu(true);
            if (BreakOut.isBossFight()) {
                BreakOut.setBossFight(false);
            }
        } else if (!BreakOut.getIsGameOver() && btnLvlSuiv.isButtonClicked(mouseX, mouseY)
                && BreakOut.getCurrentLvl() != 9) {
            BreakOut.setCurrentLvl(BreakOut.getCurrentLvl() + 1);
            GameManager.chargerNiveau();
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
        }

    }

    /**
     * Affiche le menu de fin de jeu, avec des messages différents en cas de
     * victoire ou de défaite.
     *
     * @param gc         Le contexte graphique utilisé pour dessiner le menu
     *                   (GameOver).
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a
     *                   perdu).
     */
    public static void drawGameOverMenu(GraphicsContext gc, boolean isGameOver) { // isGameOver = true veut dire que le
                                                                                  // joueur
        // a perdu, sinon il a gagné
        gc.setFill(Color.web("#951C01")); // Un peu Rouge Foncé => Background Color// Permet de mettre le background de
                                          // la couleur choisi avant
        gc.fillRect((width - width / 2) / 2, (height - (height / 2)) / 2, width / 2, height / 2); // Permet de dessiner
                                                                                                  // le menu plus petit
        btnMenuPrinc.draw(gc, "Home", "#11D3BC"); // Bleu (Cyan) Pour les couleurs : https://htmlcolorcodes.com/fr/
        btnRetry.draw(gc, "Retry", "#11D3BC"); // Bleu
        // * Affichage du texte de victoire ou de défaite
        if (BreakOut.getCurrentLvl() < 9) {
            if (!isGameOver) {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Victoire !", width / 2, height / 3);
                btnLvlSuiv.setDisable(false); // le bouton est activé donc on peut cliquer dessus
                btnLvlSuiv.draw(gc, "Next Level", "#FF9700"); // Orange
                BreakOut.getOst().playMusic(8); // Musique de victoire
            } else {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Game Over", width / 2, height / 3);
                btnLvlSuiv.setDisable(true);
                btnLvlSuiv.draw(gc, "Next Level", "#999998"); // Gris
                BreakOut.getOst().playMusic(7); // Musique de défaite
            }
        }
        // * Si c'est le niv 10 ça ne dessine pas le bouton "Next Level"
        else {
            if (!isGameOver) {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Victoire !", width / 2, height / 3);
                BreakOut.getOst().playMusic(8); // Musique de victoire
            } else {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Game Over", width / 2, height / 3);
                BreakOut.getOst().playMusic(7); // Musique de défaite
            }
        }
    }
}
