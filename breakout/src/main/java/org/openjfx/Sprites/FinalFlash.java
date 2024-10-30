package org.openjfx.Sprites;
import java.awt.event.KeyEvent;

import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyEvent;

/**
 * La class Final Flash représente l'attaque spéciale Final Flash du jeu
 * <h4>Voici les principales méthodes de la classe: </h4>
 * <ul>
 * <li></li>
 * </ul>
 */
public class FinalFlash extends Sprite{
    private boolean finish;
    private boolean start;
    private int vy = 2; //La vitesse en y de la hitbox du Final Flash

    public FinalFlash(int posX, int posY, Plateforme plateforme) {
        super(0, 0, 0, 0, new Hitbox(((plateforme.posX + plateforme.width/2) - Brick.getBrickWidth()/2), (plateforme.posY + Brick.getBrickHeight()), Brick.getBrickWidth(), Brick.getBrickHeight()));
        this.finish = true;
        this.start = false;
    }
    public boolean isFinish() {
        return finish;
    }
    /**
     * Méthode qui si la Hitbox du Final Flash est sorti de l'écran met finish à true et rénitialise la Hitbox du Final Flash.
     * @param plateforme la plateforme sur laquelle le Final Flash est tiré.
     */
    public void setIsFinish(Plateforme plateforme){
        //Si la hitbox est sortie de l'écran
        if(this.hitbox.getPosY() - this.hitbox.getHeight() == 0){
            this.finish = true;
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
    public void resetHitboxPosition(Plateforme plateforme){
        this.hitbox.posX = ((plateforme.posX + plateforme.width/2) - this.hitbox.width);
        this.hitbox.posY = (plateforme.posY + this.hitbox.height);
    }
    /**
     * Méthode qui fait avancer la hitbox du Final Flash
     */
    public void move(){
        this.hitbox.posY -= this.vy;
    }
    /**
     * Méthode qui inform de si la touche C a été préssé.
     * @param event la touche qui a été préssé.
     * @return true si c'est le cas, false sinon.
     */
    public boolean isCPressed(KeyEvent event){
        return event != null && event.getCode() == javafx.scene.input.KeyCode.C;
    }
    /**
     * Méthode qui active le Final Flash
     */
    public void activate(){
        this.start = true;
        this.finish = false;
    }
    /**
     * Méthode qui fait fonctionner le Final Flash.
     * @param event la touche qui a été préssé.
     * @param plateform la plateforme sur laquelle le final flash va être tiré.
     */
    public void finalFlash(KeyEvent event, Plateforme plateforme){
        if(this.start == false && this.finish){
            if(this.isCPressed(event)){
                this.activate();
            }
        }else{
            if(!this.finish){
                this.move();
            }else{
                this.setIsFinish(plateforme);
            }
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
