package org.openjfx.Sprites;

import org.openjfx.Sprites.Sprite;
import org.openjfx.Sprites.Plateforme;

import javafx.scene.input.KeyEvent;

/**
 * La class Final Flash représente l'attaque spéciale Final Flash du jeu
 * <h4>Voici les principales méthodes de la classe: </h4>
 * 
 * <ul>
 * <li><strong>cPressed(KeyEvent event, Plateform plateform)</strong> Méthode qui informe de si la touche C a été préssé.</li>
 * <li><strong>finalFlash(Plateforme plateforme)</strong> Méthode qui fait fonctionner le Final Flash.</li>
 * <li><strong>boolean isCollide(Sprite sprite)</strong> Méthode qui test la collision entre le Final Flash et un sprite</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 1.0
 */
public class FinalFlash extends Sprite{
    private boolean finish; //Si il est fini
    private boolean start; //Si il a commencé
    private int vy = 4; //La vitesse en y de la hitbox du Final Flash
    private boolean kCPressed; //Pour vérifier si la touche c a été préssé

    /**
     * Constructeur de la classe FinalFlash
     * Initialialise les attributs d'instance de la classe
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle va être tiré le finalFlash
     */
    public FinalFlash(Plateforme plateforme) {
        super(plateforme.getPosX() - 100, 50, (int) ((Brick.getBrickWidth()*1.5)*1.5), (int) (((591*(Brick.getBrickWidth()*1.5))/208)*1.5), "finalFlash.gif",new Hitbox(plateforme.posX, (plateforme.posY - Brick.getBrickHeight()), (int) (Brick.getBrickWidth()*1.25), Brick.getBrickHeight()));
        this.finish = true;
        this.start = false;
        this.kCPressed = false;
    }
    /**
     * Méthode pour obtenir le champ finish
     * @return un booléen qui est la valeur de finish
     */
    public boolean isFinish() {
        return finish;
    }
    /**
     * Méthode pour obtenir le champ start
     * @return un booléen qui est la valeur de start
     */
    public boolean isStart() {
        return start;
    }
    /**
     * Méthode pour obtenir le champ kCPressed
     * @return un booléen qui est la valeur de kCPressed
     */
    public boolean iskCPressed() {
        return kCPressed;
    }
    /**
     * Méthode pour obtenir le champ vy
     * @return un entier qui est la valeur de vy
     */
    public int getVy() {
        return vy;
    }
    /**
     * Méthode qui modifie le champ finish
     * @param finish un booléen qui est le nouveau finish
     */
    public void setFinish(boolean finish) {
        this.finish = finish;
    }
    /**
     * Méthode qui modifie le champ start
     * @param start un booléen qui est le nouveau start
     */
    public void setStart(boolean start) {
        this.start = start;
    }
    /**
     * Méthode qui modifie le champ kCPressed
     * @param finish un booléen qui est le nouveau kCPressed
     */
    public void setkCPressed(boolean kCPressed) {
        this.kCPressed = kCPressed;
    }
    /**
     * Méthode qui si la Hitbox du Final Flash est sorti de l'écran met finish à true et rénitialise la position de la hitbox du Final Flash.
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle le Final Flash est tiré.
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
    /**
     * Méthode qui rénitialise la position de la hitbox du final flash
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle le final flash va être tiré
     */
    private void resetHitboxPosition(Plateforme plateforme){//TODO changer ça pour déplacer l'image et pour les tests
        this.hitbox.posX = plateforme.posX;
        this.hitbox.posY = (int) (this.height*1.5);
        this.posX = plateforme.posX - 25;
    }
    /**
     * Méthode qui fait avancer la hitbox du Final Flash selon vy
     */
    private void move(){
        this.hitbox.posY -= this.vy;
    }
    /**
     * Méthode qui inform de si la touche C a été préssé.
     * @param event de type KeyEvent la touche qui a été préssé.
     * @param plateform de type plateforme qui est la plateforme ou le Final Flash va être tiré.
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
     * @param plateform de type Plateform qui est la plateforme sur laquelle le final flash va être tiré.
     */
    public void finalFlash(Plateforme plateforme){
        if(this.start && !this.finish){
            this.move();
            this.setIsFinish(plateforme);
        }
    }
    /**
     * Méthode qui test la collision entre le Final Flash et un sprite
     * @param sprite de type Sprite le sprite sur lequel on vérifie si la collision a lieu
     * @return true si la collision a lieu, false sinon
     */
    @Override
    public boolean isCollide(Sprite sprite){
        if(!this.finish && this.start){
            return super.isCollide(sprite);
        }return false;
    }

    
}
