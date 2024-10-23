package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Brick;

import java.io.IOException;

public class TestBrick{
    public Brick brick; //Création d'une brique

    @BeforeEach
    public void reset(){
        Brick brick = new Brick(0, 0, 1, "brick1.png");
    }
    @Test
    public void testIsDead(){
        assertFalse(brick.isDead());
        brick.dicrease();
        assertTrue(brick.isDead());
    }
    @Test
    public void testDicrease(){
        brick.dicrease();
        assertTrue(brick.getResistance() == 0);
        brick.dicrease();
        assertTrue(brick.getResistance() == 0);
    }
    
}
