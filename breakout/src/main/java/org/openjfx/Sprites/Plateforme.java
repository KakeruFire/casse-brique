package org.openjfx.Sprites;

/**
 * La classe Plateforme représente une plateforme dans le jeu
 * <p>
 * Elle permet de gérer la position, la taille et les interactions
 * de la plateforme avec d'autres objets, notamment la balle.
 * La classe Plateforme étend la classe Sprite pour hériter des propriétés
 * et des méthodes nécessaires à la gestion graphique et à la détection
 * de collisions, facilitant ainsi la création d'objets de jeu.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>getPWidth()</strong> : retourne la largeur de la plateforme.</li>
 * <li><strong>getPHeight()</strong> : retourne la hauteur de la
 * plateforme.</li>
 * <li><strong>Endgame(Balle balle)</strong> : vérifie si la balle est tombée
 * en dessous de la plateforme, ce qui indique la fin du jeu.</li>
 * <li><strong>checkCollision(Balle balle)</strong> : vérifie si la balle entre
 * en collision avec la plateforme.</li>
 * <li><strong>checkCollisionHeight(Balle balle)</strong> : vérifie si la
 * balle est en dehors des limites horizontales de la plateforme.</li>
 * </ul>
 * 
 * @author Marc Younan
 * @version 2.0
 */
public class Plateforme extends Sprite {

    private static final int Pwidth = 100;
    private static final int Pheight = 10;

    public Plateforme(int posX, int posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    /**
     * Retourne la largeur de la plateforme.
     * 
     * @return La largeur de la plateforme.
     */
    public static int getPWidth() {
        return Pwidth;
    }

    /**
     * Retourne la hauteur de la plateforme.
     * 
     * @return La hauteur de la plateforme.
     */
    public static int getPHeight() {
        return Pheight;
    }

    /**
     * Vérifie si le jeu est terminé en fonction de la position de la balle.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle est en dessous de la plateforme, false sinon.
     */
    // Vérifie si la balle est sortie du jeu (descend sous la raquette)
    public boolean endgame(Balle balle) {
        return balle.getPosY() + balle.getRad() >= posY + height / 2;
    }

    /**
     * Vérifie si la balle entre en collision avec la plateforme.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle entre en collision, false sinon.
     */
    // Gère la collision avec la plateforme
    public boolean checkCollision(Balle balle) {
        int balleGauche = balle.getPosX() - balle.getRad();
        int balleDroite = balle.getPosX() + balle.getRad();
        int balleHaut = balle.getPosY() - balle.getRad();
        int balleBas = balle.getPosY() + balle.getRad();

        int b = balle.getPosX();

        int partieGauche = this.posX;
        int milieuGauche = this.posX + this.width / 3;
        int milieuMiddleGauche = this.posX + this.width / 3 + this.width / 9;
        int milieuMiddleDroit = this.posX + this.width / 3 + (2 * this.width) / 9;
        int partieDroite = this.posX + (2 * this.width) / 3;
        // Vérifie si la balle touche la plateforme
        boolean collisionHorizontale = balleDroite >= posX && balleGauche <= posX + width;
        boolean collisionVerticale = balleBas >= posY && balleHaut <= posY + height;

        if (collisionHorizontale && collisionVerticale) {
            // Si la balle touche les côtés de la plateforme, on inverse la vitesse
            // horizontale
            if (balle.getVx() == 0) {
                balle.setVx(balle.getVmin());
            }
            if (b > partieGauche && b < milieuGauche) {
                balle.reboundHorizontalGauche();
            } else if (b > partieGauche && b > partieDroite) {
                balle.reboundHorizontalDroite();
            } else if (b > milieuGauche && b < milieuMiddleGauche) {
                balle.reboundHorizontalMilieuGauche();
            } else if (b > milieuMiddleGauche && b < milieuMiddleDroit) {
                balle.reboundMilieu();
            } else if (b > milieuMiddleDroit && b < partieDroite) {
                balle.reboundHorizontalMilieuDroit();
            }
            return true;
        }

        return false;
    }

    /**
     * Vérifie si la balle se trouve en dehors de la plateforme horizontalement.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle est en dehors de la plateforme horizontalement,
     *         false sinon.
     */
    public boolean checkCollisionHeight(Balle balle) {
        return balle.getPosX() + balle.getRad() - balle.getVx() <= this.posX
                || balle.getPosX() - balle.getVx() >= this.posX + this.width;
    }

}
