package org.openjfx.Sprites;

import org.openjfx.gameHandler.BreakOut;

import javafx.scene.input.KeyEvent;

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
 * <li><strong>handleKeyPressed(KeyEvent event)</strong> : Méthode permettant de
 * gérer ce qu'il se passe quand on relâche les touches gauches et droite</li>
 * <li><strong>handleKeyRelease(KeyEvent event)</strong> : Méthode permettant de
 * gérer ce qu'il se passe quand on relâche les touches gauches et droite</li>
 * <li><strong>reset()</strong> : Méthode permettant de remettre les attributs
 * keyLeft et keyRight à false</li>
 * <li><strong>collision(Balle balle)</strong> : Gère la collision entre la
 * balle et la plateforme</li>
 * </ul>
 * 
 * @author Marc Younan
 * @version 3.3
 */
public class Plateforme extends BallCollider {

    private static final int Pwidth = 100;
    private static final int Pheight = 15;
    protected static int speed = BreakOut.getSpeedBall() * 2;
    private boolean keyLeft = false;
    private boolean keyRight = false;

    public Plateforme(int posX, int posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    public Plateforme(int posX, int posY, int pwidth, int pheight, String imageName) {
        super(posX, posY, pwidth, pheight, imageName);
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
     * Méthode qui renvoie l'argument speed qui est la vitesse de la plateforme
     * 
     * @return un entier qui est la valeur de l'argument speed
     */
    public static int getSpeed() {
        return speed;
    }

    /**
     * Méthode qui permet de modifié l'argument speed qui est la vitesse de la
     * plateforme
     * 
     * @param speed un entier qui est le nouveau speed
     */
    public static void setSpeed(int speed) {
        Plateforme.speed = speed;
    }

    /**
     * Méthode qui renvoie l'argument keyLeft qui informe si la touche gauche a été
     * préssé
     * 
     * @return un booléen qui est un entier qui est la valeur de l'argument keyLeft
     */
    public boolean isKeyLeft() {
        return keyLeft;
    }

    /**
     * Méthode qui renvoie l'argument keyRight qui informe si la touche droite a été
     * préssé
     * 
     * @return un booléen qui est un entier qui est la valeur de l'argument keyRight
     */
    public boolean isKeyRight() {
        return keyRight;
    }

    /**
     * Méthode qui permet de modifié l'argument keyLeft qui informe si la touche
     * gauche a été préssé
     * 
     * @param keyLeft un booléen qui est le nouveau keyLeft
     */
    public void setKeyLeft(boolean keyLeft) {
        this.keyLeft = keyLeft;
    }

    /**
     * Méthode qui permet de modifié l'argument keyRight qui informe si la touche
     * droite a été préssé
     * 
     * @param keyLeft un booléen qui est le nouveau keyRight
     */
    public void setKeyRight(boolean keyRight) {
        this.keyRight = keyRight;
    }

    /**
     * Méthode permettant de déplacer la plateforme à gauche
     * 
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveLeft() {
        if (this.posX >= 0) {
            this.setPosX(this.posX - speed);
        }
    }

    /**
     * Méthode permettant de déplacer la plateforme à droite
     * 
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveRight() {
        if (this.posX + this.width <= BreakOut.getScreenWidth()) {
            this.setPosX(this.posX + speed);
        }
    }

    /**
     * Méthode permettant de faire bouger la plateforme selon la touche qui a été
     * préssé
     */
    public void move() {
        if (this.keyLeft) {
            this.moveLeft();
        }
        if (this.keyRight) {
            this.moveRight();
        }

    }

    /**
     * Méthode permettant de gérer ce qu'il se passe quand on relâche les touches
     * gauches et droite
     * 
     * @param event de type KeyEvent qui est l'évènement clavier à gérer
     */
    public void handleKeyPressed(KeyEvent event) {
        if (event != null) {
            switch (event.getCode()) {
                case LEFT:
                    this.keyLeft = true;
                    break;
                case RIGHT:
                    this.keyRight = true;
                    break;
                default:
                    break;
            }
        }

    }

    /**
     * Méthode permettant de gérer ce qu'il se passe quand on relâche les touches
     * gauches et droite
     * 
     * @param event de type KeyEvent qui est l'évènement clavier à gérer
     */
    public void handleKeyRelease(KeyEvent event) {
        if (event != null) {
            switch (event.getCode()) {
                case LEFT:
                    this.keyLeft = false;
                    break;
                case RIGHT:
                    this.keyRight = false;
                    break;
                default:
                    break;
            }
        }

    }

    /**
     * Méthode permettant de remettre les attributs keyLeft et keyRight à false
     */
    public void reset() {
        this.keyLeft = false;
        this.keyRight = false;
    }

    /**
     * Gère la collision entre la balle et la plateforme
     * 
     * @param balle La balle à vérifier.
     */
    public void collision(Balle balle) {
        double b = balle.getPosX();

        double partieGauche = this.posX;
        double milieu = this.posX + this.width / 3;
        double partieDroite = this.posX + (2 * this.width) / 3;

        boolean collisionDroite = balle.isCollide(this.right);
        boolean collisionGauche = balle.isCollide(this.left);
        boolean collisionHaut = balle.isCollide(this.up);
        boolean collisionBas = balle.isCollide(this.down);
        boolean collisionC1 = balle.isCollide(this.c1);
        boolean collisionC2 = balle.isCollide(this.c2);
        boolean collisionC3 = balle.isCollide(this.c3);
        boolean collisionC4 = balle.isCollide(this.c4);

        if ((collisionDroite || collisionC4 || collisionBas)
                && collisionC2) {
            if (keyRight) {
                balle.setVx(speed);
            } else {
                if (balle.getVx() != 0) {
                    balle.setVx(-speed / 2);
                } else {
                    balle.reboundHorizontalGauche();
                }
            }

            return;
        } else if ((collisionGauche || collisionC3 || collisionBas)
                && !collisionC1) {
            if (keyLeft) {
                balle.setVx(-Math.abs(speed));
            } else {
                balle.setVx(-speed / 2);
            }
            return;
        }
        if (collisionHaut || collisionC1 || collisionC2) {
            if (b >= partieGauche && b <= milieu) {
                balle.reboundHorizontalGauche();
            } else if (b >= partieGauche && b > partieDroite) {
                balle.reboundHorizontalDroite();
            } else if (b >= milieu && b <= partieDroite) {
                balle.reboundMilieu();
            }
        }

    }
}
