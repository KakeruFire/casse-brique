package org.openjfx;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;


public class Controler{

    public boolean down, up;
   
    public void keyTyped(KeyEvent e) { // Méthode obligatoire pour l'implémentation de la classe
        
    }
 
    public void keyPressed(KeyEvent e) { // Méthode qui check les touches appuyées et mets leurs valeur à true
        KeyCode toucheCode = e.getCode();

        if (toucheCode == KeyCode.KP_DOWN) {
            down = true;
        }
        if (toucheCode == KeyCode.KP_UP) {
            up = true;
        }
    }

    public void keyReleased(KeyEvent e) { // Méthode qui check les touches non appuyées et mets leurs valeur à false 
        KeyCode toucheCode = e.getCode();

        if (toucheCode == KeyCode.KP_DOWN) {
            down = false;
        }
        if (toucheCode == KeyCode.KP_UP) {
            up = false;
        }
    }
  
}