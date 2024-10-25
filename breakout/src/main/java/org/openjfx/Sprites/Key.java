package org.openjfx.Sprites;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


// KeyHandler hérite de KeyListener
public class Key implements KeyListener {
    // Déclaration de 2 variables booléenne pour savoir si les touches flèche droit
    // ou flèche gauche sont actives
    public boolean pressed;
    

    @Override
    public void keyTyped(KeyEvent e) { // Méthode obligatoire pour l'implémentation de la classe

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int toucheCode = e.getKeyCode();
    
        if (toucheCode == KeyEvent.VK_SPACE) {
            pressed = true;
            // Ajoutez la logique pour libérer la balle ici
            // Supposons que vous ayez une référence à l'objet BreakOut ou Balle
            // Vous devez faire passer la référence de la balle à votre KeyHandler
            // Libérez la balle
        } 
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
    } 
}
