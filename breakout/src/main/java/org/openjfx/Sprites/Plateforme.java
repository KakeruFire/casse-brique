package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext; //permet de dessiner des formes ici la plateforme

public class Plateforme extends Sprite {

    private static double Pwidth = 100.;
    private static double Pheight = 10.;

    public Plateforme(double posX, double posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    public static double getPWidth() {
        return Plateforme.Pwidth;
    }

    public static double getPHeight() {
        return Plateforme.Pheight;
    }

    public boolean checkCollision(double ballX, double ballY, double ballSize) {
        if (ballX + ballSize >= posX && ballX - ballSize <= posX + width &&
                ballY + ballSize >= posY + height)
            return true;
        return false;
        // return ballY + ballSize >= posX - height / 2 && ballX + ballSize >= posX -
        // width / 2 && ballX <= posX + width / 2;
    }

    /*public boolean Endgame(Balle balle) {
        return balle.getPosY() - balle.getrad() >= posY + height || balle.getPosX() + balle.getrad() - balle.getvx() < this.posX || balle.getPosX() - balle.getvx() >= this.posX + this.width;
    }*/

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
