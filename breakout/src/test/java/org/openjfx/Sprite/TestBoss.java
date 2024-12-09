package org.openjfx.Sprite;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.openjfx.Sprites.Boss;

public class TestBoss {
    private Boss boss = new Boss();;

    @BeforeEach
    public void reset(){
        boss = new Boss();
    }
    @Test
    public void testSetHp(){
        boss.setHp(40);
        assertTrue(boss.getHp() == 40);
        //On teste si la méthode empêche la vie d'être à des valeurs illégales
        boss.setHp(-1);
        assertTrue(boss.getHp() == 0);
        boss.setHp(boss.getHpMax() + 20);
        assertTrue(boss.getHp() == boss.getHpMax());
    }
    @Test
    public void testDecrementHp(){
        assertTrue(boss.getHp() == boss.getHpMax());
        boss.decrementHp();
        assertTrue(boss.getHp() == boss.getHpMax() - 1);
        //On teste si la méthode empêche les hp d'être négatif
        boss.setHp(0);
        boss.decrementHp();
        assertTrue(boss.getHp() == 0);
    }
    @Test
    //Ici on teste les méthodes reset et resetHp
    public void testReset(){
        //Si on diminue sa vie
        boss.decrementHp();
        boss.reset();
        assertTrue(boss.getHp() == boss.getHpMax());
        assertTrue(boss.isInvincible());
        //Si on met invincible à false
        boss.setInvincible(false);
        boss.reset();
        assertTrue(boss.getHp() == boss.getHpMax());
        assertTrue(boss.isInvincible());
        //Si on fait les deux à la fois:
        boss.setHp(40);
        boss.setInvincible(false);
        boss.reset();
        assertTrue(boss.getHp() == boss.getHpMax());
        assertTrue(boss.isInvincible());
    }
}
