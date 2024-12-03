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
    private static final int Pheight = 15;
    private static int speed = BreakOut.getSpeedBall()*2;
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
        }
    }
    /**
     * Méthode permettant de déplacer la plateforme à droite
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveRight(){
        if(this.posX + this.width <= BreakOut.getScreenWidth()){
            this.setPosX(this.posX + speed);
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
     * Vérifie si la balle entre en collision avec la plateforme.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle entre en collision, false sinon.
     */
    // Gère la collision avec la plateforme
    public void collision(Balle balle) {
        int b = balle.getPosX();

        int partieGauche = this.posX;
        int milieu = this.posX + this.width / 3;
        int partieDroite = this.posX + (2 * this.width) / 3;

        if((balle.isCollide(this.right) || balle.isCollide(this.c4) || balle.isCollide(this.down)) && !balle.isCollide(this.c2)){
            if(keyRight){
                System.out.println("o");
                balle.setVx(speed);
            }else{
                balle.reboundHorizontal();
            }
            
            return;
        }else if((balle.isCollide(this.left) || balle.isCollide(this.c3) || balle.isCollide(this.down)) && !balle.isCollide(this.c1)){
            if(keyLeft){
                System.out.println("v");
                balle.setVx(-Math.abs(speed));
            }else{
                System.out.println("vv");
                balle.reboundHorizontal();
            }
            return;
        }
        if (balle.isCollide(this.up) || balle.isCollide(this.c1) || balle.isCollide(this.c2)) {
            if(balle.getVx() == 0){
                if(balle.isCollide(this.c1)){
                    if(this.keyLeft || this.keyRight){
                        balle.setVx(-speed);
                        return;
                    }
                }if(balle.isCollide(this.c2)){
                    if(this.keyRight || this.keyLeft){
                        balle.setVx(speed);
                        return;
                    }
                }
            }
            if (b >= partieGauche && b <= milieu) {
                balle.reboundHorizontalGauche();
                System.out.println("what");
            } else if (b >= partieGauche && b >= partieDroite) {
                balle.reboundHorizontalDroite();
                System.out.println("yeah");
            } else if (b >= milieu && b <= partieDroite) {
                balle.reboundMilieu();
            }
        }
    }
}
