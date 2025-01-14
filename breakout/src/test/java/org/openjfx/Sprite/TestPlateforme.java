package org.openjfx.Sprite;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyEvent;

public class TestPlateforme {
    Plateforme plat = new Plateforme(100, 100, "");
    Balle ball = new Balle(0);

    public void reset(){
        plat = new Plateforme(100, 100, "");
        plat.reset();
    }
    @Test
    public void testReset(){
        //Ici on teste si la méthode reset fait ce que l'on demande
        plat.setKeyLeft(true);
        plat.reset();
        assertTrue(!plat.isKeyLeft());

        plat.setKeyRight(true);
        plat.reset();
        assertTrue(!plat.isKeyRight());

        plat.setKeyLeft(true);
        plat.setKeyRight(true);
        plat.reset();
        assertTrue(!plat.isKeyRight());
        assertTrue(!plat.isKeyLeft());

    }
    @Test
    public void testHandleKeyPressed(){
        //Si on a préssé aucune touche:
        plat.handleKeyPressed(null);
        assertTrue(!plat.isKeyRight());
        assertTrue(!plat.isKeyLeft());

        //Si on a préssé la mauvaise touche
        plat.handleKeyPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.D, false, false, false, false));
        assertTrue(!plat.isKeyRight());
        assertTrue(!plat.isKeyLeft());
        //Si on a appuyé sur droite
        plat.handleKeyPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.RIGHT, false, false, false, false));
        assertTrue(plat.isKeyRight());
        assertTrue(!plat.isKeyLeft());

        plat.reset();
        //Si on a appuyé sur gauche
        plat.handleKeyPressed(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.LEFT, false, false, false, false));
        assertTrue(!plat.isKeyRight());
        assertTrue(plat.isKeyLeft());
    }
    @Test
    public void testHandleKeyRelease(){
        //On simule qu'on a appuyé sur les 2 touches
        plat.setKeyLeft(true);
        plat.setKeyRight(true);
        //Si on a relaché aucune touche:
        plat.handleKeyRelease(null);
        assertTrue(plat.isKeyRight());
        assertTrue(plat.isKeyLeft());

        //Si on a relaché la mauvaise touche
        plat.handleKeyRelease(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.D, false, false, false, false));
        assertTrue(plat.isKeyRight());
        assertTrue(plat.isKeyLeft());
        //Si on a relaché sur droite
        plat.handleKeyRelease(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.RIGHT, false, false, false, false));
        assertTrue(!plat.isKeyRight());
        assertTrue(plat.isKeyLeft());

        plat.setKeyLeft(true);
        plat.setKeyRight(true);
        //Si on a relaché sur gauche
        plat.handleKeyRelease(new KeyEvent(null, null, null, javafx.scene.input.KeyCode.LEFT, false, false, false, false));
        assertTrue(plat.isKeyRight());
        assertTrue(!plat.isKeyLeft());
    }
    @Test
    public void testMove(){
        double pos = plat.getPosX();
        //Ici on teste si la méthode move fait ce que l'on demande
        //Aucune des 2 touches est préssé:
        plat.setKeyLeft(false);
        plat.setKeyRight(false);
        plat.move(ball);
        assertTrue(plat.getPosX() == pos);

        //La touche droite est préssé:
        plat.setKeyRight(true);
        plat.move(ball);
        assertTrue(plat.getPosX() == (pos + Plateforme.getSpeed()));
        plat.reset();
        pos = plat.getPosX();

        //La touche gauche est préssé:
        plat.setKeyLeft(true);
        plat.move(ball);
        assertTrue(plat.getPosX() == (pos - Plateforme.getSpeed()));
        
        plat.reset();
        pos = plat.getPosX();

        //Les deux touches sont préssées
        plat.setKeyLeft(true);
        plat.setKeyRight(true);
        plat.move(ball);
        assertTrue(plat.getPosX() == pos);
    }
}
