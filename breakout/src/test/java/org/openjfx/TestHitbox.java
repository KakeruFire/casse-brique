package org.openjfx;

import org.junit.Test;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.openjfx.Sprites.Hitbox;

public class TestHitbox {
    Hitbox hitbox = new Hitbox(0, 0, 5, 5);
    Hitbox hitbox2 = new Hitbox(0, 0, 3, 3);

    @BeforeEach
    public void reset(){
        hitbox = new Hitbox(0, 0, 5, 5);
        hitbox2 = new Hitbox(0, 0, 3, 3);
    }
    @Test
    public void testIsCollide(){
        //On test si dans tous les cas hitbox rentre ou non en collision avec hitbox2
        trueIsCollide();
        hitbox.setPosX(10);
        falseIsCollide();
        hitbox.setPosX(0);
        hitbox.setPosY(10);
        falseIsCollide();
        hitbox.setPosY(0);
        hitbox.setPosX(10);
        hitbox2.setWidth(13);
        trueIsCollide();
        reset();
        hitbox2.setPosX(1);
        hitbox2.setPosY(1);
        trueIsCollide();
        reset();
        hitbox.setPosX(0);
        hitbox.setPosY(3);
        trueIsCollide();
        hitbox.setPosX(2);
        hitbox.setPosY(2);
        trueIsCollide();


    }
    public void trueIsCollide(){
        assertTrue(hitbox.isCollide(hitbox2));
        assertTrue(hitbox2.isCollide(hitbox));
    }
    public void falseIsCollide(){
        assertFalse(hitbox.isCollide(hitbox2));
        assertFalse(hitbox2.isCollide(hitbox));
    }

}
