package org.openjfx.Sprites;

public class Plateforme extends Sprite {

    private static final int Pwidth = 100;
    private static final int Pheight = 10;

    public Plateforme(int posX, int posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    public static int getPWidth() {
        return Pwidth;
    }

    public static int getPHeight() {
        return Pheight;
    }

    // Vérifie si la balle est sortie du jeu (descend sous la raquette)
    public boolean endgame(Balle balle) {
        return balle.getPosY() - balle.getRad() >= posY + height;
    }

    // Gère la collision avec la plateforme
    public boolean checkCollision(Balle balle) {
        double balleGauche = balle.getPosX() - balle.getRad();
        double balleDroite = balle.getPosX() + balle.getRad();
        double balleHaut = balle.getPosY() - balle.getRad();
        double balleBas = balle.getPosY() + balle.getRad();

        // Vérifie si la balle touche la plateforme
        boolean collisionHorizontale = balleDroite >= posX && balleGauche <= posX + width;
        boolean collisionVerticale = balleBas >= posY && balleHaut <= posY + height;

        if (collisionHorizontale && collisionVerticale) {
            // Si la balle vient du haut, on inverse la vitesse verticale
            if (balle.getPosY() < posY) {
                balle.reboundVertical(); // Utilise la méthode existante de la classe Balle
            } 
            // Si la balle touche les côtés de la plateforme, on inverse la vitesse horizontale
            else if (balleGauche < posX || balleDroite > posX + width) {
                balle.reboundHorizontal();
            }
            else if ( balleDroite > posX + width) {
                balle.reboundHorizontal();
            }
            return true;
        }

        return false;
    }
}
