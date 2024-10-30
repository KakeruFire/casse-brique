package org.openjfx.Sprites;

import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyEvent;

/**
 * La class Final Flash représente l'attaque spéciale Final Flash du jeu
 * <h4>Voici les principales méthodes de la classe: </h4>
 * <ul>
 * <li></li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 1.0
 */
public class FinalFlash extends Sprite{
    private boolean finish;
    private boolean start;
    private int vy = 4; //La vitesse en y de la hitbox du Final Flash
    private boolean kCPressed; //Pour vérifier si la touche c a été préssé

    public FinalFlash(Plateforme plateforme) {
        super(0, 0, (int) (Brick.getBrickWidth()*1.25), 0, new Hitbox(((plateforme.posX + plateforme.width/2) - Brick.getBrickWidth()/2), (plateforme.posY - Brick.getBrickHeight()), (int) (Brick.getBrickWidth()*1.25), Brick.getBrickHeight()));
        this.finish = true;
        this.start = false;
        this.kCPressed = false;
    }
    public boolean isFinish() {
        return finish;
    }
    public boolean isStart() {
        return start;
    }
    public boolean iskCPressed() {
        return kCPressed;
    }
    public void setFinish(boolean finish) {
        this.finish = finish;
    }
    public void setStart(boolean start) {
        this.start = start;
    }
    public void setkCPressed(boolean kCPressed) {
        this.kCPressed = kCPressed;
    }
    /**
     * Méthode qui si la Hitbox du Final Flash est sorti de l'écran met finish à true et rénitialise la Hitbox du Final Flash.
     * @param plateforme la plateforme sur laquelle le Final Flash est tiré.
     */
    private void setIsFinish(Plateforme plateforme){
        //Si la hitbox est sortie de l'écran
        if(this.hitbox.getPosY() - this.hitbox.getHeight() <= 0){
            this.finish = true;
            this.kCPressed = false;
            this.start = false;
            resetHitboxPosition(plateforme);
        }
    }
    public int getVy() {
        return vy;
    }
    /**
     * Méthode qui rénitialise la position de la hitbox du final flash
     * @param plateforme la plateforme sur laquelle le final flash va être tiré
     */
    private void resetHitboxPosition(Plateforme plateforme){
        this.hitbox.posX = ((plateforme.posX + plateforme.width/2) - this.hitbox.width);
        this.hitbox.posY = (plateforme.posY - this.hitbox.height);
    }
    /**
     * Méthode qui fait avancer la hitbox du Final Flash
     */
    private void move(){
        this.hitbox.posY -= this.vy;
    }
    /**
     * Méthode qui inform de si la touche C a été préssé.
     * @param event la touche qui a été préssé.
     * @param plateform la plateform ou le Final Flash va être tiré.
     * @return true si c'est le cas, false sinon.
     */
    public void cPressed(KeyEvent event, Plateforme plateforme){
        if(event != null && event.getCode() == javafx.scene.input.KeyCode.C){
            if(!this.kCPressed){
                this.activate();
                if (plateforme != null){
                    this.resetHitboxPosition(plateforme);
                }
                this.kCPressed = true;
            }
        }
    }
    /**
     * Méthode qui active le Final Flash
     */
    private void activate(){
        this.start = true;
        this.finish = false;
    }
    /**
     * Méthode qui fait fonctionner le Final Flash.
     * @param plateform la plateforme sur laquelle le final flash va être tiré.
     */
    public void finalFlash(Plateforme plateforme){
        if(this.start && !this.finish){
            this.move();
            this.setIsFinish(plateforme);
        }
    }
    /**
     * Méthode qui test la collision entre le Final Flash et une brique
     * @param brick la brique sur laquelle on vérifie si la collision a lieu
     * @return true si la collision a lieu, false sinon
     */
    public boolean isCollideWithBrick(Brick brick){
        if(!this.finish && this.start){
            return super.isCollide(brick);
        }return false;
    }

    
}
