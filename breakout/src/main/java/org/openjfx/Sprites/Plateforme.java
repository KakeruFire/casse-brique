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
        return balle.getPosY() + balle.getRad() >= posY + height / 2;
    }

    // Gère la collision avec la plateforme
    public boolean checkCollision(Balle balle) {
        int balleGauche = balle.getPosX() - balle.getRad();
        int balleDroite = balle.getPosX() + balle.getRad();
        int balleHaut = balle.getPosY() - balle.getRad();
        int balleBas = balle.getPosY() + balle.getRad();

        int b = balle.getPosX();

        int partieGauche = this.posX;
        int milieu = this.posX + this.width / 3;
        int partieDroite = this.posX + (2 * this.width) / 3;
        // Vérifie si la balle touche la plateforme
        boolean collisionHorizontale = balleDroite >= posX && balleGauche <= posX + width;
        boolean collisionVerticale = balleBas >= posY && balleHaut <= posY + height;

        if (collisionHorizontale && collisionVerticale) {
            // Si la balle vient du haut, on inverse la vitesse verticale
            if (balle.getPosY() + balle.getRad() < posY) {
                balle.reboundVertical(); // Utilise la méthode existante de la classe Balle
            }
            // Si la balle touche les côtés de la plateforme, on inverse la vitesse
            // horizontale
            if (b > partieGauche && b < milieu) {
                balle.reboundHorizontalGauche();
                System.out.println(1);
            } else if (b > partieGauche && b > partieDroite) {
                balle.reboundHorizontalDroite();
                System.out.println(2);

            } else if (b > milieu && b < partieDroite) {
                balle.reboundMilieu();
                System.out.println(3);

            }
            return true;
        }

        return false;
    }
}
