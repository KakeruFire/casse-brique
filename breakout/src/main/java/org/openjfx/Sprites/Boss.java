package org.openjfx.Sprites;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Sprite;

public class Boss extends Sprite{
    
    private int hp  = 100;
    private boolean invincible;

    public Boss(){
        super(0, 50, 493/2, 507/2, "boss.png");
        this.setPosX(BreakOut.getScreenWidth()/2 - this.width/2);
    }

    public int getHp() {
        return hp;
    }
    public boolean isInvincible() {
        return invincible;
    }
    public void setHp(int hp) {
        this.hp = hp;
    }
    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }
}