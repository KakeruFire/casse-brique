package org.openjfx.Phase2;

import org.openjfx.Sprites.Boss;
import org.openjfx.Sprites.Hitbox;

public class Boss2 extends Boss {

    private static final int bossWidth = 150;
    private static final int bossHeight = 100;

    public Boss2(int posX, int posY) {
        super();
        // Modification des attributs
        this.setPosX(posX);
        this.setPosY(posY);
        this.setWidth(bossWidth);
        this.setHeight(bossHeight);
        this.hitbox = new Hitbox(posX, posY, bossWidth, bossHeight);
        this.setImage("boss2.png");
        this.hpMax = (100 / Shooter.getPlayerShootInterval()) * 60 * 3; // 20 = intervalle de tir
        this.setHp(hpMax);
    }

    public static int getbossWidth() {
        return bossWidth;
    }

    public static int getbossHeight() {
        return bossHeight;
    }
}
