package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;

public class TestSprite {
    Sprite sprite = new Sprite(0,0, 1, 1, "brick1.png");
    Sprite sprite2 = new Sprite(0,0, 1, 1);


    @BeforeEach
    public void reset(){
        sprite = new Sprite(0,0, 1, 1, "brick1.png");
        sprite2 = new Sprite(0,0, 1, 1);
    }
    @Test
    public void setImage(){
        assertTrue(sprite2.getImage() == null);
        sprite2.setImage("brick1.png");
        assertTrue(sprite2.getImage() != null);

    }
}
