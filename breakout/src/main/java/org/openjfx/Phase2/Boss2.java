package org.openjfx.Phase2;

import org.openjfx.Sprites.Boss;

public class Boss2 extends Boss{
    
    private static final int bossWidth = 150;
    private static final int bossHeight = 150;

    public Boss2(int posX, int posY){
        super();
        //Modification des attributs
        this.setPosX(posX);
        this.setPosY(posY);
        this.setWidth(bossWidth);
        this.setHeight(bossHeight);

        this.hpMax = 10000;
        this.setHp(hpMax);
    }
    public static int getbossWidth() {
        return bossWidth;
    }
    public static int getbossHeight() {
        return bossHeight;
    }
}
