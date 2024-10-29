package org.openjfx;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Sprite;

public class TestSprite {
    Sprite sprite = new Sprite(0,0, 1, 1, "ballemasterclass.png");
    Sprite sprite2 = new Sprite(0,0, 1, 1);


    @BeforeEach
    public void reset(){
        sprite = new Sprite(0,0, 1, 1, "ballemasterclass.png");
        sprite2 = new Sprite(0,0, 1, 1);
        Sprite.getGroup().clear();
    }
    @Test
    public void TestSetImage(){
        assertTrue(sprite2.getImage() == null);
        sprite2.setImage("plateform.png");
        assertTrue(sprite2.getImage() != null);

    }
    @Test
    public void testAdd(){
        assertTrue(Sprite.getGroup().isEmpty());
        sprite.add();
        assertTrue(!Sprite.getGroup().isEmpty());
    }
    @Test
    public void testKill(){
        sprite.add();
        assertFalse(Sprite.getGroup().isEmpty());
        sprite.kill();
        assertTrue(Sprite.getGroup().isEmpty());
    }
}
