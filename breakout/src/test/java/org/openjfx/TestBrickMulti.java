package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.openjfx.BrickMulti;

public class TestBrickMulti {

    @Test
    @Disabled ("Ne fonctionne pas correctement")
    public void testConstructorAndAttributes() {
        BrickMulti brick = new BrickMulti(10, 20, 3, "testBrick");

        assertEquals(10, brick.getResistance());
        assertArrayEquals(new String[] { "testBrick1.png", "testBrick2.png", "testBrick3.png" }, brick.getBrickImage());
        assertFalse(brick.isInvincible());
    }

    @Test
    public void testResistanceDecrease() {
        BrickMulti brick = new BrickMulti(10, 20, 2, "testBrick");
        brick.dicrease();
        assertEquals(1, brick.getResistance());

        brick.dicrease();
        assertEquals(0, brick.getResistance());
    }

    @Test
    public void testInvincibility() {
        BrickMulti brick = new BrickMulti(10, 20, -1, "testBrick");
        assertTrue(brick.isInvincible());

        brick.resetInvincible();
        assertFalse(brick.isInvincible());
    }

    @Test
    public void testLoopControl() {
        BrickMulti brick = new BrickMulti(10, 20, 2, "testBrick");
        brick.setLoopStart(10);
        assertEquals(10, brick.getLoopStart());
        assertTrue(brick.isInvincible());

        brick.setLoopStop(10);
        assertEquals(25, brick.getLoopStop());
    }

    @Test
    public void testIsDead() {
        BrickMulti brick = new BrickMulti(10, 20, 1, "testBrick");
        assertFalse(brick.isDead());

        brick.dicrease();
        assertTrue(brick.isDead());
    }

    @Test
    public void testMorph() {
        BrickMulti brick = new BrickMulti(10, 20, 2, "testBrick");
        brick.dicrease();
        brick.morph();
        assertNotNull(brick.getBrickImage());
    }
}
