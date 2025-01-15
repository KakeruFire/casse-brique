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
 * @author Marc Younan et Elias Dai
 * @version 3.3
 */
public class Plateforme extends BallCollider {

    private static final int Pwidth = 100;
    private static final int Pheight = 15;
    protected static int speed = BreakOut.getSpeedBall() * 2; // La vitesse de la plateforme
    private boolean keyLeft = false; // Si la touche droite a été préssé
    private boolean keyRight = false; // Si la touche gauche a été préssé

    /**
     * Constructeur de la classe Plateforme qui permet d'initialiser les principaux
     * attributs de la classe
     * 
     * @param posX      la position en x de la plateforme
     * @param posY      la position en y de la plateforme
     * @param imageName le chemin vers l'image de la plateforme
     */
    public Plateforme(int posX, int posY, String imageName) {
        this(posX, posY, Pwidth, Pheight, imageName);
    }

    /**
     * Constructeur de la classe Plateforme qui permet d'initialiser les principaux
     * attributs de la classe
     * 
     * @param posX      la position en x de la plateforme
     * @param posY      la position en y de la plateforme
     * @param pwidht    la largeur de la plateforme
     * @param pheight   la hauteur de la plateforme
     * @param imageName le chemin vers l'image de la plateforme
     */
    public Plateforme(int posX, int posY, int pwidth, int pheight, String imageName) {
        super(posX, posY, pwidth, pheight, imageName);
        this.hWidth = pwidth/4;
        this.initHitboxes();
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
     * @param balle la balle du jeu
     */
    private void moveLeft(Balle balle) {
        int lim = 0;
        if(this.left.isCollide(balle)){
            lim += balle.width;
        }
        if (this.posX >= lim) {
            this.setPosX(this.posX - speed);
        }
    }

    /**
     * Méthode permettant de déplacer la plateforme à droite
     * 
     * @param balle la balle du jeu
     */
    private void moveRight(Balle balle) {
        int lim = 0;
        if(this.right.isCollide(balle)){
            lim += balle.getWidth();
        }
        if (this.posX + this.width <= BreakOut.getScreenWidth() + lim) {
            this.setPosX(this.posX + speed);
        }
    }

    /**
     * Méthode permettant de faire bouger la plateforme selon la touche qui a été
     * préssé
     * @param balle la balle du jeu qui peu rentrer en collision avec la plateforme
     */
    public void move(Balle balle) {
        if (this.keyLeft) {
            this.moveLeft(balle);
        }
        if (this.keyRight) {
            this.moveRight(balle);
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
     * Méthode qui gère la collision entre la balle et la plateforme
     * 
     * @param balle La balle
     */
    public void collision(Balle balle) {
        double b = balle.getPosX();

        double partieGauche = this.posX;
        double milieu = this.posX + this.width / 3 + this.width/10;
        double partieDroite = this.posX + (2 * this.width) / 3 - this.width/10;
        //Quand la balle touche le haut de la plateforme
        if (balle.isCollide(this.up)) {
            if (b >= partieGauche && b <= milieu) {
                balle.reboundHorizontalGauche();
            } else if (b > partieDroite) {
                balle.reboundHorizontalDroite();
            } else if (b > milieu && b <= partieDroite) {
                balle.reboundMilieu();
            }return;
        }
        //Quand la balle touche la droite ou le bas de la plateforme
        if ((balle.isCollide(this.right) || balle.isCollide(this.down))) {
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
        } //Quand la balle touche la droite ou le bas de la plateforme
        else if ((balle.isCollide(this.left) || balle.isCollide(this.down))) {
            if (keyLeft) {
                balle.setVx(-Math.abs(speed));
            } else {
                balle.setVx(-speed / 2);
            }
            return;
        }
        System.out.println("droite : " + partieDroite + " milieu : " + milieu + " partie gauche : " + partieGauche);

    }
}
