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

    private static final int width = BreakOut.getScreenWidth();
	private static final int height = BreakOut.getScreenHeight();

    // Création des boutons nécessaires
    Button btnPlay = new Button((width-150)/2, 250, 30); 
    Button btnQuit = new Button((width-150)/2, 450, 30);

    Button btnMUn = new Button((width-150)/2, 250, 30);
    Button btnMDeux = new Button((width-150)/2, 350, 30);
    Button btnMTrois = new Button((width-150)/2, 450, 30);
    Button btnRetour = new Button(50, 150, 20);

    public void drawMenu(GraphicsContext gc) {
        // Fond noir pour le menu
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnPlay.draw(gc, "Play");
        btnQuit.draw(gc, "Quit");
    }

    public void drawWorldMenu(GraphicsContext gc){
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnMUn.draw(gc, "Monde 1"); // Pr les noms des mondes jvous laisse trouver des idées
        btnMDeux.draw(gc, "Monde 2"); // C'est pas que je n'ai pas d'idées mais je pref vous laisser choisir
        btnMTrois.draw(gc, "Monde 3"); // Pr être dans un thème correct
        btnRetour.draw(gc, "Retour"); // Si on veut revenir en arrière
    }

    
}