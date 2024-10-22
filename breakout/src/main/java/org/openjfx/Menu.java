package org.openjfx;

import javafx.scene.input.MouseEvent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Menu {

    private static final int width = 1024;
	private static final int height = 768;

    // Position et dimensions des boutons du menu
    Button btnPlay = new Button(width/2, 250, 300, 60, "brick1.png");

    @SuppressWarnings("unused")
    private boolean gameStarted = false;
    private boolean inMenu = true;  // Pour permettre de commencer dans le menu

    public Menu() {
        this.btnX = (width - btnWidth) / 2;
    }
    public void drawMenu(GraphicsContext gc) {
        // Fond noir pour le menu
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);

        // Dessiner les boutons
        gc.setFill(Color.LIGHTBLUE);
       
        gc.fillRect(btnX, btnYQuit, btnWidth, btnHeight);

        // Texte des boutons
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(30));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jouer", width / 2, btnYPlay + 40);
        gc.fillText("Quitter", width / 2, btnYQuit + 40);
    }

    // Méthodes pour vérifier si un bouton a été cliqué
    public boolean isPlayButtonClicked(double mouseX, double mouseY) {
        return mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYPlay && mouseY <= btnYPlay + btnHeight;
    }

    public boolean isQuitButtonClicked(double mouseX, double mouseY) {
        return mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYQuit && mouseY <= btnYQuit + btnHeight;
    }
}