package org.openjfx;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.openjfx.Sprites.Projectile;
import org.openjfx.bossfight.Shooter;

public class testShooter {

    /**
     * Méthode qui teste la méthode reset de Shooter
     */
    @Test
    public void testReset(){
        Shooter.setCurrentTime(3);
        Shooter.setCrossAngle(2);
        Shooter.setCircleAngle(2);
        Shooter.getCross().setSpeed(0);

        //Pour les listes de projectiles:
        Shooter.getTrackProjectiles().add(null);
        Shooter.getTrapProjectiles().add(null);
        Shooter.getPlayerProjectile().add(null);
        Projectile.getAllProjectile().add(null);

        Shooter.reset();

        assertTrue(Shooter.getCurrentTime() == 0);
        assertTrue(Shooter.getCrossAngle() == 0);
        assertTrue(Shooter.getCircleAngle() == 360);
        assertTrue(Shooter.getCross().getSpeed() == Shooter.getProjectilespeed()*4);
        
        //Pour tester si les clear des array ont bien lieu:
        assertTrue(Shooter.getTrackProjectiles().size() == 0);
        assertTrue(Shooter.getTrapProjectiles().size() == 0);
        assertTrue(Shooter.getPlayerProjectile().size() == 0);
        assertTrue(Projectile.getAllProjectile().size() == 0);
    }
    //! On ne peut pas tester les autres méthodes, cela serait infernal, il suffit de regarder
    //! Si le combat se passe comme on le veut
}
