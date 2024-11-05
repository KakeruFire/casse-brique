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

    // réglages des dimensions
    private int lRWidth = this.width / 8;
    private int lRHeight = this.height / 6;

    private Hitbox left = new Hitbox(this.posX, this.posY + this.lRHeight, this.lRWidth,
            this.height - 2 * this.lRHeight);
    private Hitbox right = new Hitbox(this.posX + 7 * this.lRWidth, this.posY + this.lRHeight, this.lRWidth,
            this.height - 2 * this.lRHeight);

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

        boolean collisionHorizontale = balleDroite >= posX && balleGauche <= posX + width;
        boolean collisionVerticale = balleBas >= posY && balleHaut <= posY + height;

        if (collisionHorizontale && collisionVerticale) {
            if (balle.getPosY() + balle.getRad() < posY) {
                balle.reboundVertical();
                balle.changeTrajectory(this);
            }

            double collisionPoint = balle.getPosX() - this.posX;
            balle.deviate(collisionPoint, this.width);

            // Limiter les tentatives pour éviter une boucle infinie
            int attempts = 0;
            while (!(balle.getVmin() < Math.sqrt(balle.getVy() * balle.getVy() + balle.getVx() * balle.getVx())
                    && Math.sqrt(balle.getVy() * balle.getVy() + balle.getVx() * balle.getVx()) < balle.getVmax())) {
                balle.limitSpeed();
                attempts++;
                if (attempts > 10) { // Arrêter après 10 tentatives pour éviter la boucle infinie
                    break;
                }
            }

            return true;
        }

        return false;
    }

    /**
     * Détermine la section de la plateforme touchée par la balle.
     * 
     * @param balle La balle à vérifier.
     * @return Le numéro de la section touchée (1 à 8).
     */
    public int getSectionTouched(Balle balle) {
        double sectionWidth = this.width / 8;

        for (int i = 0; i < 8; i++) {
            double sectionStart = this.posX + i * sectionWidth;
            double sectionEnd = sectionStart + sectionWidth;
            if (balle.getPosX() >= sectionStart && balle.getPosX() < sectionEnd) {
                return i + 1; // Sections numérotées de 1 à 8
            }
        }
        return 0; // Pas de section touchée
    }

    /**
     * Détermine la section de la plateforme touchée par la balle.
     * 
     * @param balle La balle à vérifier.
     * @return Le numéro de la section touchée (1 à 8).
     */
    public int getSection(double ballX) {
        // Calcule la largeur de chaque section de la plateforme
        int sectionWidth = this.width / 8;

        // Retourne la section appropriée selon la position de la balle
        for (int i = 0; i < 8; i++) {
            if (ballX >= this.posX + i * sectionWidth && ballX < this.posX + (i + 1) * sectionWidth) {
                return i + 1;
            }
        }
        return -1; // Si la position n'est pas dans la plage (devrait rarement arriver)
    }

    /**
     * @return int return the lRWidth
     */
    public int getLRWidth() {
        return lRWidth;
    }

    /**
     * @param lRWidth the lRWidth to set
     */
    public void setLRWidth(int lRWidth) {
        this.lRWidth = lRWidth;
    }

    /**
     * @return int return the lRHeight
     */
    public int getLRHeight() {
        return lRHeight;
    }

    /**
     * @param lRHeight the lRHeight to set
     */
    public void setLRHeight(int lRHeight) {
        this.lRHeight = lRHeight;
    }

    public Hitbox getLeft() {
        return left;
    }

    public Hitbox getRight() {
        return right;
    }

}
