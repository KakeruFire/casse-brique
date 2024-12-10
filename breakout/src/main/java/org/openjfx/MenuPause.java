package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Main.GameManager;
import org.openjfx.Sprites.Button;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class MenuPause extends Menu {

    // Création du bouton Pause dans la ScoreBar
    static Button btnPause = new Button(width - btnWidth / 2, 20, btnWidth / 2, 30);

    public static Button getBtnPause() {
        return btnPause;
    }

    // Création du bonton Retour utilisé dans plusieurs menus
    static Button btnRetour = new Button(10, 150, btnWidth - 50, btnHeight - 20);

    // Création d'un bouton pour le menu Pause
    // Attention est à la même place que le bouton next level du game over
    static Button btnResume = new Button((width + btnWidth) / 6 + 2 * btnWidth, 500, btnWidth / 2,
            btnHeight / 2);

    /**
     * Gère les actions des boutons dans le menu de pause en fonction de la position
     * de la souris.
     *
     * @param mouseX Coordonnée X de la souris.
     * @param mouseY Coordonnée Y de la souris.
     */
    public static void handlePauseMenu(double mouseX, double mouseY) {
        if (btnResume.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setIsPaused(false); // Reprendre la partie
            BreakOut.setInMenu(false);
        } else if (MenuGameOver.btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(1); // Retour au menu principal
            BreakOut.setInMenu(true);
            BreakOut.setGameStarted(false);
            BreakOut.setIsPaused(false); // Sort de la pause
            if (BreakOut.isBossFight()) {
                BreakOut.setBossFight(false);
            }
        } else if (MenuGameOver.btnRetry.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setIsPaused(false); // Reprendre la partie
            BreakOut.setInMenu(false);
            GameManager.chargerNiveau();
            BreakOut.getOst().resetMusic();
        }
    }

    /**
     * Affiche le bouton de pause dans l'interface graphique.
     * Cette méthode dessine le bouton de pause avec le texte "Pause" et une couleur
     * de fond grise
     * pour indiquer l'état du jeu (en pause).
     * 
     * @param gc Contexte graphique où le bouton sera dessiné.
     * @param x  Coordonnée X où le bouton de pause sera affiché.
     * @param y  Coordonnée Y où le bouton de pause sera affiché.
     */
    public static void drawPauseButton(GraphicsContext gc, double x, double y) {
        // Affichage de "Pause" à droite
        btnPause.draw(gc, "Pause", "#808080");
    }

    /**
     * Affiche le menu de Pause pour permettre au joueur de choisir de continuer,
     * rejouer ou de retourner
     * au menu principal (celui des mondes).
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (de Pause).
     */
    public static void drawPauseMenu(GraphicsContext gc) {
        gc.setFill(Color.web("#FF52FF")); // J'ai mis au pif la couleur
        gc.fillRect((width - width / 2) / 2, (height - (height / 2)) / 2, width / 2, height / 2);
        gc.setFill(Color.web("#859314")); // Toujours au pif la couleur
        gc.setFont(Font.font(btnHeight));
        gc.fillText("Pause", width / 2, height / 3);

        MenuGameOver.btnMenuPrinc.draw(gc, "Home", "#123456");
        MenuGameOver.btnRetry.draw(gc, "Retry", "#123456");
        btnResume.draw(gc, "Resume", "#654321");
    }

}
