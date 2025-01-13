package org.openjfx.Sprites;

import org.openjfx.gameHandler.BreakOut;

import javafx.scene.input.KeyEvent;

/**
 * La class Final Flash représente l'attaque spéciale Final Flash du jeu
 * <h4>Voici les principales méthodes de la classe:</h4>
 * 
 * <ul>
 * <li><strong>cPressed(KeyEvent event, Plateform plateform)</strong> Méthode
 * qui informe de si la touche C a été préssé.</li>
 * <li><strong>finalFlash()</strong> Méthode qui fait
 * fonctionner le Final Flash.</li>
 * <li><strong>reset()</strong> Méthode qui rénitialise les attributs du finalFlash</li>
 * <li><strong>boolean isCollide(Sprite sprite)</strong> Méthode qui test la
 * collision entre le Final Flash et un sprite</li>
 * <li><strong>resetCutInPos()(Sprite sprite)</strong> Méthode qui rénitialise la position et la dimension du Sprite pour le cut-in</li>
 * <li><strong>resetFF()</strong> Méthode qui rénitialise la position et la dimension du Sprite pour l'attaque</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 2.5
 */
public class FinalFlash extends AnimatedSprite {
    private boolean finish; // Si il est fini
    private boolean start; // Si il a commencé
    private int vy = 4; // La vitesse en y de la hitbox du Final Flash
    private boolean kCPressed; // Pour vérifier si la touche c a été préssé
    private boolean cutIn = false;//Si le cutIn est fini ou non
    private int startPos;//dernière position en x de la plateforme au moment ou le final flash a été lancé

    /**
     * Constructeur de la classe FinalFlash
     * Initialialise les attributs d'instance de la classe
     * 
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle va
     *                   être tiré le finalFlash
     */
    public FinalFlash(Plateforme plateforme) {
        super(0, BreakOut.getScreenHeight() / 2 - ((407 * BreakOut.getScreenWidth()) / 847)/2, BreakOut.getScreenWidth() , (407 * BreakOut.getScreenWidth()) / 847, "finalFlashCutIn/finalFlashCutIn",".png",33,63, new Hitbox(plateforme.posX, (plateforme.posY - Brick.getBrickHeight()), (int) (Brick.getBrickWidth() * 1.25), Brick.getBrickHeight()));
        this.finish = true;
        this.start = false;
        this.kCPressed = false;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ cutIn
     * @return un booléen qui informe de si le cut-in n'a pas commencé 
     */
    public boolean isCutIn() {
        return cutIn;
    }
    /**
     * Méthode qui modifie le champ cutIn
     * @param cutIn de type booléen qui est le nouveau cutIn
     */
    public void setCutIn(boolean cutIn) {
        this.cutIn = cutIn;
    }

    /**
     * Méthode pour obtenir le champ finish
     * 
     * @return un booléen qui est la valeur de finish
     */
    public boolean isFinish() {
        return finish;
    }

    /**
     * Méthode pour obtenir le champ start
     * 
     * @return un booléen qui est la valeur de start
     */
    public boolean isStart() {
        return start;
    }
    /**
     * Méthode qui permet de modifier le champ startPos
     * @param startPos un entier qui sera le nouveau startPos
     */
    public void setStartPos(int startPos) {
        this.startPos = startPos;
    }

    /**
     * Méthode pour obtenir le champ kCPressed
     * 
     * @return un booléen qui est la valeur de kCPressed
     */
    public boolean iskCPressed() {
        return kCPressed;
    }

    /**
     * Méthode pour obtenir le champ vy
     * 
     * @return un entier qui est la valeur de vy
     */
    public int getVy() {
        return vy;
    }

    /**
     * Méthode qui modifie le champ finish
     * 
     * @param finish un booléen qui est le nouveau finish
     */
    public void setFinish(boolean finish) {
        this.finish = finish;
    }

    /**
     * Méthode qui modifie le champ start
     * 
     * @param start un booléen qui est le nouveau start
     */
    public void setStart(boolean start) {
        this.start = start;
    }
    /**
     * Méthode qui permet d'obtenir le chamt startPos
     * @return startPos de type int qui est la position ou doit se lancer le final flash après le cut-in
     */
    public int getStartPos() {
        return startPos;
    }
    /**
     * Méthode qui modifie le champ kCPressed
     * 
     * @param finish un booléen qui est le nouveau kCPressed
     */
    public void setkCPressed(boolean kCPressed) {
        this.kCPressed = kCPressed;
    }
    /**
     * Méthode qui rénitialise la position et la dimension du Sprite pour le cut-in
     */
    public void resetCutInPos() {
        this.posX = 0;
        this.posY = BreakOut.getScreenHeight() / 2 - ((407 * BreakOut.getScreenWidth()) / 847)/2;
        this.width = BreakOut.getScreenWidth();
        this.height = (407 * BreakOut.getScreenWidth()) / 847;
        this.setFrames("finalFlashCutIn/finalFlashCutIn", ".png", 63);
        this.setFps(33);
        this.setCurrentFrame(0);

    }
    /**
     * Méthode qui rénitialise la position et la dimension du Sprite pour l'attaque
     * @param plateforme de type Plateforme qui est la plateforme ou est lancé le final flash
     */
    public void resetFF() {
        this.posX = this.startPos - 25;
        this.posY = 50;
        this.width = (int) ((Brick.getBrickWidth() * 1.5) * 1.5);
        this.height = (int) (((591 * (Brick.getBrickWidth() * 1.5)) / 208) * 1.5);
        this.setFrames("finalFlash/finalFlash", ".png", 12);
        this.setFps(33);
        this.setCurrentFrame(0);
    }

    /**
     * Méthode qui si la Hitbox du Final Flash est sorti de l'écran met finish à
     * true et rénitialise la position de la hitbox du Final Flash.
     * 
     */
    private void setIsFinish() {
        // Si la hitbox est sortie de l'écran
        if (this.hitbox.getPosY() - this.hitbox.getHeight() <= 0) {
            this.reset();
        }
    }
    /**
     * Méthode permettant de rénitialiser les attributs du final flash
     */
    public void reset(){
        this.finish = true;
        this.kCPressed = false;
        this.start = false;
        this.cutIn = false;
        this.resetCutInPos();
    }

    /**
     * Méthode qui rénitialise la position de la hitbox du final flash
     * 
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle le
     *                   final flash va être tiré
     */
    private void resetHitboxPosition(Plateforme plateforme) {
        this.hitbox.posX = plateforme.posX;
        this.hitbox.posY = (int) (this.height * 1.5);
    }

    /**
     * Méthode qui fait avancer la hitbox du Final Flash selon vy
     */
    private void move() {
        this.hitbox.posY -= this.vy;
    }

    /**
     * Méthode qui informe de si la touche C a été préssé.
     * 
     * @param event     de type KeyEvent la touche qui a été préssé.
     * @param plateform de type plateforme qui est la plateforme ou le Final Flash
     *                  va être tiré.
     * @return true si c'est le cas, false sinon.
     */
    public void cPressed(KeyEvent event, Plateforme plateforme) {
        if (event != null && event.getCode() == javafx.scene.input.KeyCode.C) {
            if (!this.kCPressed) {
                this.activate();
                if (plateforme != null) {
                    this.resetHitboxPosition(plateforme);
                }
                this.kCPressed = true;
                this.startPos = (int) plateforme.getPosX();
                this.resetCutInPos();
                BreakOut.getEffect().playSound(4);
                BreakOut.getProgress().reset();
            }
        }
    }
    
    /**
     * Méthode qui active le Final Flash
     */
    private void activate() {
        this.start = true;
        this.finish = false;
    }

    /**
     * Méthode qui fait fonctionner le Final Flash.
     * 
     */
    public void finalFlash() {
        if (this.start && !this.finish) {
            this.cutIn();
            if (cutIn) {
                this.move();
            }
            this.setIsFinish();
        }
    }

    /**
     * Méthode qui test la collision entre le Final Flash et un sprite
     * 
     * @param sprite de type Sprite le sprite sur lequel on vérifie si la collision
     *               a lieu
     * @return true si la collision a lieu, false sinon
     */
    @Override
    public boolean isCollide(Sprite sprite) {
        if (!this.finish && this.start) {
            return super.isCollide(sprite);
        }
        return false;
    }
    /**
     * Méthode qui permet de savoir quand le cut-in doit s'arrêter. Si c'est le moment il affiche le final flash
     * @param loop un entier étant le tour de boucle actuel
     * @param plateforme de type Plateform qui est la plateforme sur laquelle le
     *                  final flash va être tiré.
     */
    private void cutIn() {
        if (this.isComplete() && !cutIn) {
            BreakOut.getEffect().playSound(6);
            resetFF();
            this.cutIn = true;
        }
    }

}
