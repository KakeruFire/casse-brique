package org.openjfx.Sprite;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.openjfx.bossfight.Player;

public class testPlayer{

    Player player = new Player();

    @BeforeEach
    public void reset(){
        player = new Player();
    }

    @Test
    public void testGetShooted(){
        int loop = 8;
        player.getShooted(loop);

        assertTrue(player.getLoopStop() == loop + Player.getInvincibilityDuration());
        assertTrue(player.getLoopStart() == loop);
        assertTrue(player.isInvincible());
    }
    @Test
    public void testReset(){
        player.setInvincible(true);
        player.setLoopStart(4);
        player.setLoopStop(49);

        player.reset();

        assertTrue(player.isInvincible() == false);
        assertTrue(player.getLoopStart() == 0);
        assertTrue(player.getLoopStop() == 0);
    }
    @Test
    public void testResetInvincibility(){

        player.getShooted(0); //On simule le fait que le joueur s'est fait tiré dessus

        for (int i = 0; i < Player.getInvincibilityDuration() - 1; i++) {
            player.resetInvincibility();
            assertTrue(player.getLoopStart() == (i + 1)); //On vérifie si loopStart s'incrémente bien

            //On vérifie si les attributs du joueur n'ont pas été rénitialisé
            assertTrue(player.getLoopStop() == Player.getInvincibilityDuration());
            assertTrue(player.isInvincible());
        }
        player.resetInvincibility();
        //On vérifie si reset() a été appelé
        assertTrue(player.getLoopStart() == 0);
        assertTrue(player.getLoopStop() == 0);
        assertFalse(player.isInvincible());
    }
}