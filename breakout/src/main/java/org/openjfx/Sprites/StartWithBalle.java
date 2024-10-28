package org.openjfx.Sprites;

import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class StartWithBalle extends Start {
    private Balle balle;
    private boolean move = false;

    // Constructeur qui accepte une instance de Balle
    public StartWithBalle(Balle balle) {
        this.balle = balle; // Initialisation de l'instance de Balle
    }

    @Override
    public boolean keyPressed(KeyEvent e) {
        if (e.getCode() == javafx.scene.input.KeyCode.SPACE) {
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseClicked(MouseEvent e) {
        if (e.getButton() == javafx.scene.input.MouseButton.PRIMARY
                || e.getButton() == javafx.scene.input.MouseButton.SECONDARY) {
            return true;
        }
        return false;
    }

    @Override
    public void startball(KeyEvent e, MouseEvent m) {
        if ((keyPressed(e) || mouseClicked(m)) && !move) {
            System.out.println("espace");
            move = true;
            balle.startingball(move);
        }
    }
}  
