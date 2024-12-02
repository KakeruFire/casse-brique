package org.openjfx.Sprites;

import org.openjfx.Main.BreakOut;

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
public class Plateforme extends BallCollider {

    private static final int Pwidth = 100;
    private static final int Pheight = 10;
    private static int speed = 3;
    private boolean keyLeft = false;
    private boolean keyRight = false;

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
    public static int getSpeed() {
        return speed;
    }
    public static void setSpeed(int speed) {
        Plateforme.speed = speed;
    }
    public boolean isKeyLeft() {
        return keyLeft;
    }
    public boolean isKeyRight() {
        return keyRight;
    }
    public void setKeyLeft(boolean keyLeft) {
        this.keyLeft = keyLeft;
    }
    public void setKeyRight(boolean keyRight) {
        this.keyRight = keyRight;
    }
    
    /**
     * Méthode permettant de déplacer la plateforme à gauche
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveLeft(){
        if(this.posX >= 0){
            this.setPosX(this.posX - speed);
        }else{
            this.setPosX(this.posX + speed);
        }
    }
    /**
     * Méthode permettant de déplacer la plateforme à droite
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveRight(){
        if(this.posX <= BreakOut.getScreenWidth()){
            this.setPosX(this.posX + speed);
        }else{
            this.setPosX(this.posX - speed);
        }
    }
    /**
     * Méthode permettant de faire bouger la plateforme selon la touche qui a été préssé
     */
    public void move(){
        if(this.keyLeft){
            this.moveLeft();
        }else if(this.keyRight){
            this.moveRight();
        }
        
    }
    public void handleKeyPressed(KeyEvent event){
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
    public void handleKeyRelease(KeyEvent event){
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
    /**
     * Méthode permettant de remettre les attributs keyLeft et keyRight à false
     */
    public void reset(){
        this.keyLeft = false;
        this.keyRight = false;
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
    public boolean checkCollision(Balle balle, boolean isIa) {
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

        if (collisionHorizontale && collisionVerticale && !isIa) {
            // Si la balle touche les côtés de la plateforme, on inverse la vitesse
            // horizontale
            if (b > partieGauche && b < milieu) {
                balle.reboundHorizontalGauche();
            } else if (b > partieGauche && b > partieDroite) {
                balle.reboundHorizontalDroite();
            } else if (b > milieu && b < partieDroite) {
                balle.reboundMilieu();
            }
            return true;
        }if(collisionHorizontale && collisionVerticale && isIa){
            balle.reboundVertical();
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
