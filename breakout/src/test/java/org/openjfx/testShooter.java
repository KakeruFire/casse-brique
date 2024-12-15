package org.openjfx;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.openjfx.Phase2.Boss2;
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
        Shooter.setPhase3Time(42);
        Shooter.setPosY(2);

        //On vérifie si cela vide tous les arrayList de projectiles
        Shooter.getTrackProjectiles().add(null);
        Shooter.getTrackProjectiles().add(null);
        Shooter.getPlayerProjectile().add(null);
        Projectile.getAllProjectile().add(null);
        
        //On regarde si la méthode reset a été appelé
        Boss2 boss = Shooter.getBoss();      
        boss.setHp(40);
        boss.setInvincible(false);

        //BreakOut.getInstance().perteDeVies(); Refaire cette méthode
        Shooter.getCross().setSpeed(0);
        Shooter.reset();
        assertTrue(Shooter.getCurrentTime() == 0);
        assertTrue(Shooter.getCrossAngle() == 0);
        assertTrue(Shooter.getCircleAngle() == 360);
        assertTrue(Shooter.getCross().getSpeed() == Shooter.getProjectilespeed()*4);
        assertTrue(Shooter.getPhase3Time() == 0);
        assertTrue(Shooter.getPosY() == 100);
        assertTrue(Shooter.getTrackProjectiles().size() == 0);
        assertTrue(Shooter.getTrackProjectiles().size() == 0);
        assertTrue(Shooter.getPlayerProjectile().size() == 0);
        assertTrue( Projectile.getAllProjectile().size() == 0);
        assertTrue(boss.getHp() == boss.getHpMax());
        assertTrue(boss.isInvincible());
    }
}
