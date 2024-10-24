package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Brick;
import javafx.scene.image.Image;

import java.io.IOException;

public class TestBrick{
    public Brick brick = new Brick(0, 0, 1, "brick1.png"); //Création d'une brique

    @BeforeEach
    public void reset(){//On remet à zéro l'état de la brique
        Brick brick = new Brick(0, 0, 1, "brick1.png");
    }
    @Test
    public void testIsDead(){
        //On test si la methode isDead() renvoie bien ce que l'on demande selon les cas
        assertFalse(brick.isDead());
        brick.dicrease();//La resistance de la brique est à 0
        assertTrue(brick.isDead());
    }
    @Test
    public void testDicrease(){
        //On est si dicrease diminue bien la vie et si il empêche la resistance d'être négative
        brick.dicrease();
        assertTrue(brick.getResistance() == 0);
        brick.dicrease();
        assertTrue(brick.getResistance() == 0);
        brick.setResistance(2);
        brick.dicrease();
        assertTrue(brick.getResistance() ==  1);
    }
    @Test
    public void testSetLoopStop(){
        int loop = 1;
        brick.setLoopStop(loop);
        assertEquals(brick.getLoopStop(), loop+15);
    }
    @Test
    public void testSetLoopStart(){
        int loop = 1;
        assertFalse(brick.isInvincible());
        brick.setLoopStart(loop);
        assertEquals(loop, brick.getLoopStart());
        assertTrue(brick.isInvincible());
    }
    @Test
    public void testResetInvincible(){
        int loop = 1;
        brick.setLoopStart(loop);
        brick.setLoopStop(loop);
        brick.resetInvincible();
        assertFalse(brick.isInvincible());
        assertEquals(brick.getLoopStart(), -1);
        assertEquals(brick.getLoopStop(), -2);
    }
    @Test
    public void testIsMoment(){
        //On test si la méthode resetInvincible() a été appelé
        int loop = 1;
        brick.setLoopStart(loop);
        brick.setLoopStop(loop);
        for (int i = 0; i < 15; i++) {
            brick.isMoment();
        }assertFalse(brick.isInvincible());
        assertEquals(brick.getLoopStart(), -1);
        assertEquals(brick.getLoopStop(), -2);
    }
    @Test
    public void testMorph(){
        //On test si la methode morph change bien l'apparence de la brique selon sa résistance
        Image img = brick.getImage();
        brick.setResistance(2);
        brick.dicrease();
        brick.morph();
        assertFalse(brick.getImage() == img);
    }
    //TODO Tester pour display

    
}
