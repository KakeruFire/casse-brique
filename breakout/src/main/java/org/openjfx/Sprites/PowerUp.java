package org.openjfx.Sprites;

import org.openjfx.BreakOut;

public class PowerUp extends Sprite{
    private String type;
    private boolean isActive;
    private long activationTime;
    private static final long duration = 10 * 1000;

    public PowerUp(int posX, int posY, int width, int height, String imgName, String type) {
        super(posX, posY, width, height, imgName);
        this.type = type;
        this.isActive = false;
    }

    public String getType() {
        return type;
    }

    public boolean isActive() {
        return isActive && (System.currentTimeMillis() - activationTime < duration);
    }

    public void activate() {
        this.isActive = true;
        this.activationTime = System.currentTimeMillis();
    }

    public void deactivate() {
        this.isActive = false;
    }
    
    public int getRemainingTime() {
        return (int) (duration - (System.currentTimeMillis() - activationTime));
    }

    public void updatePosition() {
        this.setPosY(this.getPosY() + 2); // Vitesse de chute
    }

   public void applyEffect(BreakOut game) {
    switch (this.type) {
        case "extraLife":
            game.setNbDeVies(game.getNbDeVies() + 1); // Augmente le nombre de vies
            break;
    }
    this.activate(); // Active le power-up pour sa durée si applicable
}

}
