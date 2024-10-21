package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext; //permet de dessiner des formes ici la plateforme

public class Plateforme extends Sprite {

    private static short Pwidth = 100;
    private static short Pheight = 10;

    public Plateforme(short posX, short posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    public static double getPWidth() {
        return Plateforme.Pwidth;
    }

    public static double getPHeight() {
        return Plateforme.Pheight;
    }

    public boolean Endgame(Balle balle) {
        return balle.getPosY() - balle.getrad() >= posY + height || balle.getPosX() + balle.getrad() - balle.getvx() < this.posX || balle.getPosX() - balle.getvx() >= this.posX + this.width;
    }

    public boolean checkCollision(Balle balle) {
        if (balle.getPosX() + balle.getrad() >= posX && balle.getPosX() -
                balle.getrad() <= posX + width &&
                balle.getPosY() + balle.getrad() >= posY && balle.getPosY() - balle.getrad() <= posY + height)
            return true;
        return false;
    }

    public boolean checkCollisionHeight(Balle balle){
        return balle.getPosX() + balle.getrad() - balle.getvx() <= this.posX || balle.getPosX() - balle.getvx() >= this.posX + this.width;
    }

}
