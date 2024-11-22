package org.openjfx;
import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;


public class Controller extends Plateforme{

    public Controller (int PosX, int PosY, int width, int Height, String name){
        super(PosX, PosY, width, Height, name);
    }

    private boolean up1, down1, z, s; // Variables pour contrôler les plateformes

    public void keyPressed(KeyEvent e) {
        KeyCode key = e.getCode();

        // Contrôles pour les touches directionnelles et Z/S pour les plateformes
        if (key == KeyCode.KP_UP || key == KeyCode.UP) {
            up1 = true; // Le joueur 1 veut déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.KP_DOWN || key == KeyCode.DOWN) {
            down1 = true; // Le joueur 1 veut déplacer sa plateforme vers le bas
        }

        if (key == KeyCode.Z) {
            z = true; // Le joueur 2 veut déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.S) {
            s = true; // Le joueur 2 veut déplacer sa plateforme vers le bas
        }
    }

    public void keyReleased(KeyEvent e) {
        KeyCode key = e.getCode();

        // Contrôles pour les touches directionnelles et Z/S pour les plateformes
        if (key == KeyCode.KP_UP || key == KeyCode.UP) {
            up1 = false; // Le joueur 1 arrête de déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.KP_DOWN || key == KeyCode.DOWN) {
            down1 = false; // Le joueur 1 arrête de déplacer sa plateforme vers le bas
        }

        if (key == KeyCode.Z) {
            z = false; // Le joueur 2 arrête de déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.S) {
            s = false; // Le joueur 2 arrête de déplacer sa plateforme vers le bas
        }
    }

    private void updatePlayer1(Plateforme plateforme) {
        if (up1) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le haut
        }
        if (down1) {
            plateforme.setPosY(plateforme.getPosY() + 5); // Déplacer la plateforme vers le bas
        }

        // Limites de la plateforme
        if (plateforme.getPosY() < 0) {
            plateforme.setPosY(0); // Limite le mouvement vers le haut
        }
        if (plateforme.getPosY() + plateforme.getHeight() > plateforme.getHeight()) {
            plateforme.setPosY(plateforme.getHeight() - plateforme.getHeight()); // Limite le mouvement vers le bas
        }
    }

    private void updatePlayer2(Plateforme plateforme) {
        if (z) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le haut
        }
        if (s) {
            plateforme.setPosY(plateforme.getPosY() + 5); // Déplacer la plateforme vers le bas
        }

        // Limites de la plateforme
        if (plateforme.getPosY() < 0) {
            plateforme.setPosY(0); // Limite le mouvement vers le haut
        }
        if (plateforme.getPosY() + plateforme.getHeight() > plateforme.getHeight()) {
            plateforme.setPosY(plateforme.getHeight() - plateforme.getHeight()); // Limite le mouvement vers le bas
        }
    }

}