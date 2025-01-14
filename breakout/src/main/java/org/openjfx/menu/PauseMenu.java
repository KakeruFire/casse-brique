package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Classe PauseMenu qui représente le menu pause dans lequel on figera le jeu en arrière-plan et on pourra choisir de revenir au menu principal
 * ou rejouer le niveau ou encore reprendre sa partie en cours.
 * Elle gère les clics sur les boutons Resume, Retry, Home et gère aussi le dessin du menu.
 * 
 * @author Catherine Lin
 * @version 2.0
 */
public class PauseMenu extends Menu {

    // Création du bouton Pause dans la ScoreBar
    static Button btnPause = new Button(width - btnWidth / 2 + 40, 20, 30, 30, "pause.png");

    // Création d'un bouton pour le menu Pause // * Attention est à la même place
    // que le bouton next level du game over
    static Button btnResume = new Button((int) btnX, (int) (btnYStart + 1.5 * (btnMenuHeight + btnSpacing)),
            (int) btnMenuWidth, (int) btnMenuHeight);

    public static Button getBtnPause() {
        return btnPause;
    }

    /**
     * Gère les actions des boutons dans le menu de pause en fonction de la position
     * de la souris.
     *
     * @param mouseX Coordonnée X de la souris.
     * @param mouseY Coordonnée Y de la souris.
     */
    public static void handlePauseMenu(double mouseX, double mouseY) {
        btnResume.action(mouseX, mouseY, () -> {
            BreakOut.setIsPaused(false); // Reprendre la partie
            BreakOut.setInMenu(false);
        });
        GameOverMenu.btnMenuPrinc.action(mouseX, mouseY);
        GameOverMenu.btnRetry.action(mouseX, mouseY);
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
        btnPause.draw(gc, "", "#808080");
    }

    /**
     * Affiche le menu de Pause pour permettre au joueur de choisir de continuer,
     * rejouer ou de retourner
     * au menu principal (celui des mondes).
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (de Pause).
     */
    public static void drawPauseMenu(GraphicsContext gc) {
        draw(gc);
        // Dessiner les boutons
        GameOverMenu.btnMenuPrinc.draw(gc, "Home", "#BF616A");
        GameOverMenu.btnRetry.draw(gc, "Retry", "#A3BE8C");
        btnResume.draw(gc, "Resume", "#5E81AC");
    }

    /**
     * Méthode qui dessine la pause (sans les boutons).
     * 
     * @param gc Le contexte graphique dans lequel on va dessiner.
     */
    public static void draw(GraphicsContext gc){
        // Dessiner le fond semi-transparent
        gc.setFill(Color.rgb(0, 0, 0, 0.7)); // Fond noir transparent
        gc.fillRect(0, 0, width, height);

        // Dessiner la boîte centrale pour le menu de pause
        gc.setFill(Color.web("#2E3440")); // Couleur de fond gris foncé
        double boxWidth = width / 2;
        double boxHeight = height / 2;
        double boxX = (width - boxWidth) / 2;
        double boxY = (height - boxHeight) / 2;
        gc.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);

        // Dessiner un contour pour la boîte
        gc.setStroke(Color.web("#88C0D0")); // Couleur cyan pastel
        gc.setLineWidth(4);
        gc.strokeRoundRect(boxX, boxY, boxWidth, boxHeight, 20, 20);

        // Texte "Pause"
        gc.setFill(Color.web("#ECEFF4")); // Couleur blanche
        gc.setFont(Font.font("Arial", FontWeight.BOLD, boxHeight / 10));
        // gc.setTextAlign(TextAlignment.CENTER);
        // gc.setTextBaseline(VPos.CENTER);
        gc.fillText("Pause", width / 2, boxY + boxHeight / 5);
    }
}
