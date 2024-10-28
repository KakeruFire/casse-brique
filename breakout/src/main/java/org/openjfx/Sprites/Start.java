package org.openjfx.Sprites;

import javafx.scene.input.KeyEvent;


public abstract class Start { //j'ai crée cette class abstract ou cas ou on aura besoin de celle ci pour d'autre class
    protected boolean pressed;

    // Méthode abstraite pour gérer les événements de touche pressée
    public abstract boolean keyPressed(KeyEvent e);

    public abstract void startball(KeyEvent e);



}
