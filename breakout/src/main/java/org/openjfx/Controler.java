package org.openjfx;
import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;


public class Controler{

    public boolean down, up, z, s;
   
    public void keyTyped(KeyEvent e) {
        // Méthode obligatoire pour l'implémentation de la classe    
    }
 
    public void keyPressed(KeyEvent e, Plateforme plateforme) {
        KeyCode key = e.getCode();

        // Contrôles pour les touches directionnelles et Z/S
        if (key == KeyCode.UP || key == KeyCode.DOWN) {
            updateplayer1(plateforme);
        }
        if (key == KeyCode.Z || key == KeyCode.S) {
            updateplayer2(plateforme);
        }
    }

    public void keyReleased(KeyEvent e, Plateforme plateforme) { // Méthode qui check les touches non appuyées et mets leurs valeur à false 
        KeyCode key = e.getCode();

        if (key == KeyCode.KP_DOWN) {
            down = false;
        }
        if (key == KeyCode.KP_UP) {
            up = false;
        }
        if (key == KeyCode.Z) {
            down = false;
        }
        if (key == KeyCode.S) {
            up = false;
        }
    }

    public void updateplayer1(Plateforme plateforme) {
        if (up) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le haut
        }
        if (down) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le bas
        }
    }

    public void updateplayer2(Plateforme plateforme){
        if (z) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le haut
        }
        if (s) {
            plateforme.setPosY(plateforme.getPosY() + 5); // Déplacer la plateforme vers le bas
        }
    }
  
}