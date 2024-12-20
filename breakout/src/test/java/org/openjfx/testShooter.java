package org.openjfx;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.openjfx.Main.BreakOut;
import org.openjfx.Phase2.Shooter;
import org.openjfx.Sprites.Projectile;

public class testShooter {

    /**
     * Méthode qui teste la méthode reset de Shooter
     */
    @Test
    public void testReset(){
        Shooter.setCurrentTime(3);
        Shooter.setCrossAngle(2);
        Shooter.setCircleAngle(2);
        //BreakOut.getInstance().perteDeVies(); Refaire cette méthode
        Shooter.getCross().setSpeed(0);
        Shooter.reset();
        assertTrue(Shooter.getCurrentTime() == 0);
        assertTrue(Shooter.getCrossAngle() == 0);
        assertTrue(Shooter.getCircleAngle() == 0);
        assertTrue(Shooter.getCross().getSpeed() == Shooter.getProjectilespeed()*4);
        //TODO les clear
    }
}
