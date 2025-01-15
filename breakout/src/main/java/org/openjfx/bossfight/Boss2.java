package org.openjfx.bossfight;

import org.openjfx.Sprites.Boss;
import org.openjfx.Sprites.Hitbox;

/**
 * La classe Boss2 étends la classe Boss et représente le boss
 * de la phase 2 du combat de boss
 * 
 * @author Elias Dai
 * @version 1.2
 */
public class Boss2 extends Boss {

    private static final int BOSS_WIDTH = 150; //La largeur du boss
    private static final int BOSS_HEIGHT = 100; //La hauteur du boss

    public Boss2(int posX, int posY) {
        super();
        // Modification des attributs
        this.setPosX(posX);
        this.setPosY(posY);
        this.setWidth(BOSS_WIDTH);
        this.setHeight(BOSS_HEIGHT);
        this.hitbox = new Hitbox(posX, posY, BOSS_WIDTH, BOSS_HEIGHT);
        this.setImage("boss2.png");
        this.hpMax = (100 / Shooter.getPlayerShootInterval()) * 60 * 3; // 20 = intervalle de tir
        this.setHp(hpMax);
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ bossWidth qui est la largeur
     * du boss
     * @return un entier qui est la valeur du champ bossWidth
     */
    public static int getbossWidth() {
        return BOSS_WIDTH;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ bossHeight qui est la hauteur
     * du boss
     * @return un entier qui est la valeur du champ bossHeight
     */
    public static int getbossHeight() {
        return BOSS_HEIGHT;
    }
}
