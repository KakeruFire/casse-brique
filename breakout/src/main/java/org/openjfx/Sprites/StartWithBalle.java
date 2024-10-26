package org.openjfx.Sprites;

import javafx.scene.input.KeyEvent;

public class StartWithBalle extends Start {
    private Balle balle;
    private boolean move = false;

    // Constructeur qui accepte une instance de Balle
    public StartWithBalle(Balle balle) {
        this.balle = balle; // Initialisation de l'instance de Balle
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getCode() == javafx.scene.input.KeyCode.SPACE && !move) {
            System.out.println("espace");
            move = true;
            balle.startingball(move);
        }
    }


}
