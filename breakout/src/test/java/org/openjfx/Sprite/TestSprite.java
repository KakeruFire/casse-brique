package org.openjfx.Sprite;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Sprite;

public class TestSprite {
    Sprite sprite;
    Sprite sprite2;


    @BeforeEach
    public void reset(){
        sprite = new Sprite(0,0, 5, 5, "ballemasterclass.png");
        sprite2 = new Sprite(0,0, 3, 3);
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
        //On teste si le sprite s'est ajouté au groupe correctement
        assertTrue(Sprite.getGroup().isEmpty());
        sprite.add();
        assertTrue(!Sprite.getGroup().isEmpty());
        assertTrue(Sprite.getGroup().get(0) == sprite);
    }
    @Test
    public void testKill(){
        //On test si le sprite a bien été supprimé du groupe
        sprite.add();
        assertFalse(Sprite.getGroup().isEmpty());
        sprite.kill();
        assertTrue(Sprite.getGroup().isEmpty());
    }
    @Test
    public void testIsCollide(){
        //On test si dans tous les cas sprite rentre ou non en collision avec sprite2
        trueIsCollide();
        sprite.setPosX(10);
        //falseIsCollide();
        sprite.setPosX(0);
        sprite.setPosY(10);
        falseIsCollide();
        sprite.setPosY(0);
        sprite.setPosX(10);
        sprite2.setWidth(13);
        sprite2.getHitbox().setWidth(13);
        trueIsCollide();
        reset();
        sprite2.setPosX(1);
        sprite2.setPosY(1);
        trueIsCollide();
        reset();
        sprite.setPosX(0);
        sprite.setPosY(3);
        trueIsCollide();
        sprite.setPosX(2);
        sprite.setPosY(2);
        trueIsCollide();


    }
    public void trueIsCollide(){
        assertTrue(sprite.isCollide(sprite2));
        assertTrue(sprite2.isCollide(sprite));
    }
    public void falseIsCollide(){
        assertFalse(sprite.isCollide(sprite2));
        assertFalse(sprite2.isCollide(sprite));
    }
}
