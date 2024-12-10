package org.openjfx.Sprite;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.openjfx.Sprites.AnimatedSprite;

import javafx.scene.image.Image;

public class TestAnimatedSprite {
    AnimatedSprite sprite = new AnimatedSprite(0, 0, 0, 0, "finalFlash/finalFlash", ".png", 30,12);

    @BeforeEach
    public void reset(){
        sprite = new AnimatedSprite(0, 0, 0, 0, "finalFlash/finalFlash", ".png", 30,12);
    }
    @Test
    public void testIsComplete(){
        assertFalse(sprite.isComplete());
        for (int i = 0; i < 11; i++) {
            assertFalse(sprite.isComplete());
            sprite.setCurrentFrame(sprite.getCurrentFrame() + 1);
        }assertTrue(sprite.isComplete());
    }
    public void testSetFrame(){
        //On teste si frames n'est pas vide après l'appel
        for (Image elem : sprite.getFrames()) {
            assertTrue(elem != null);
        }
    }
    /**
     * On ne peut pas tester les autres méthodes car elles concernent l'affichage.
     * Il suffit de le voir pour s'en assurer
     */

}
