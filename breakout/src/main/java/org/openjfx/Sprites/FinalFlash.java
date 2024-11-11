package org.openjfx.Sprites;

import javafx.util.Duration;

import org.openjfx.BreakOut;
import javafx.animation.PauseTransition;
import javafx.scene.input.KeyEvent;

/**
 * La class Final Flash représente l'attaque spéciale Final Flash du jeu
 * <h4>Voici les principales méthodes de la classe:</h4>
 * 
 * <ul>
 * <li><strong>cPressed(KeyEvent event, Plateform plateform)</strong> Méthode
 * qui informe de si la touche C a été préssé.</li>
 * <li><strong>finalFlash(Plateforme plateforme)</strong> Méthode qui fait
 * fonctionner le Final Flash.</li>
 * <li><strong>boolean isCollide(Sprite sprite)</strong> Méthode qui test la
 * collision entre le Final Flash et un sprite</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 2.2
 */
public class FinalFlash extends Sprite {
    private boolean finish; // Si il est fini
    private boolean start; // Si il a commencé
    private int vy = 4; // La vitesse en y de la hitbox du Final Flash
    private boolean kCPressed; // Pour vérifier si la touche c a été préssé
    private boolean cutIn = false;// Si le cutIn est fini ou non
    private long cIStart;// le tour de boucle à lequel le final flash a été activé
    private int startPos;// dernière position en x de la plateforme au moment ou le final flash a été
                         // lancé

    /**
     * Constructeur de la classe FinalFlash
     * Initialialise les attributs d'instance de la classe
     * 
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle va
     *                   être tiré le finalFlash
     */
    public FinalFlash(Plateforme plateforme) {
        super(0, BreakOut.getScreenHeight() / 2 - ((407 * BreakOut.getScreenWidth()) / 847) / 2,
                BreakOut.getScreenWidth(), (407 * BreakOut.getScreenWidth()) / 847, "finalFlashCutIn.gif",
                new Hitbox(plateforme.posX, (plateforme.posY - Brick.getBrickHeight()),
                        (int) (Brick.getBrickWidth() * 1.25), Brick.getBrickHeight()));
        this.finish = true;
        this.start = false;
        this.kCPressed = false;
        this.resetCutInPos();
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ cutIn
     * 
     * @return un booléen qui informe de si le cut-in n'a pas commencé
     */
    public boolean isCutIn() {
        return cutIn;
    }

    /**
     * Méthode qui permet d'obtenir le champ cIStart
     * 
     * @return un entier qui est le tour de boucle à lequel le final flash a été
     *         activé
     */
    public long getcIStart() {
        return cIStart;
    }

    /**
     * Méthode qui modifie le champ cutIn
     * 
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
     * 
     * @param startPos un entier qui sera le nouveau startPos
     */
    public void setStartPos(int startPos) {
        this.startPos = startPos;
    }

    /**
     * Méthode qui permet de modifier le champ cIStart
     * 
     * @param startPos un entier qui sera le nouveau cIStart
     */
    public void setcIStart(long cIStart) {
        this.cIStart = cIStart;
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
     * 
     * @return startPos de type int qui est la position ou doit se lancer le final
     *         flash après le cut-in
     */
    public int getStartPos() {
        return startPos;
    }

    /**
     * Méthode qui rénitialise la position et la dimension du Sprite pour le cut-in
     */
    public void resetCutInPos() {
        this.posX = 0;
        this.posY = BreakOut.getScreenHeight() / 2 - ((407 * BreakOut.getScreenWidth()) / 847) / 2;
        this.width = BreakOut.getScreenWidth();
        this.height = (407 * BreakOut.getScreenWidth()) / 847;

    }

    /**
     * Méthode qui rénitialise la position et la dimension du Sprite pour l'attaque
     * 
     * @param plateforme de type Plateforme qui est la plateforme ou est lancé le
     *                   final flash
     */
    public void resetFF() {
        this.posX = this.startPos - 25;
        this.posY = 50;
        this.width = (int) ((Brick.getBrickWidth() * 1.5) * 1.5);
        this.height = (int) (((591 * (Brick.getBrickWidth() * 1.5)) / 208) * 1.5);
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
     * Méthode qui si la Hitbox du Final Flash est sorti de l'écran met finish à
     * true et rénitialise la position de la hitbox du Final Flash.
     * 
     * @param plateforme de type Plateforme qui est la plateforme sur laquelle le
     *                   Final Flash est tiré.
     */
    private void setIsFinish(Plateforme plateforme) {
        // Si la hitbox est sortie de l'écran
        if (this.hitbox.getPosY() - this.hitbox.getHeight() <= 0) {
            this.finish = true;
            this.kCPressed = false;
            this.start = false;
            this.cutIn = false;
            this.setImage("finalFlashCutIn.gif");
            this.resetCutInPos();
        }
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
     * Méthode qui inform de si la touche C a été préssé.
     * 
     * @param event     de type KeyEvent la touche qui a été préssé.
     * @param plateform de type plateforme qui est la plateforme ou le Final Flash
     *                  va être tiré.
     * @return true si c'est le cas, false sinon.
     */
    public void cPressed(KeyEvent event, Plateforme plateforme, long loop) {
        if (event != null && event.getCode() == javafx.scene.input.KeyCode.C) {
            if (!this.kCPressed) {
                this.activate();
                if (plateforme != null) {
                    this.resetHitboxPosition(plateforme);
                }
                this.kCPressed = true;
                this.cIStart = loop;
                this.startPos = plateforme.getPosX();
            }
        }
    }

    /**
     * Méthode qui active le Final Flash
     */
    private void activate() {
        this.start = true;
        this.finish = false;
        BreakOut.getEffect().playSound(4);
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(event -> BreakOut.getEffect().playSound(6));
        delay.play();
    }

    /**
     * Méthode qui fait fonctionner le Final Flash.
     * 
     * @param plateform de type Plateform qui est la plateforme sur laquelle le
     *                  final flash va être tiré.
     */
    public void finalFlash(Plateforme plateforme, long loop) {
        if (this.start && !this.finish) {
            this.cutIn(loop);
            if (cutIn) {
                this.move();
            }
            this.setIsFinish(plateforme);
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
     * Méthode qui permet de savoir quand le cut-in doit s'arrêter. Si c'est le
     * moment il affiche le final flash
     * 
     * @param loop       un entier étant le tour de boucle actuel
     * @param plateforme de type Plateform qui est la plateforme sur laquelle le
     *                   final flash va être tiré.
     */
    private void cutIn(long loop) {
        if (loop != 0 && loop % (cIStart + 270) == 0 && !cutIn) {
            resetFF();
            this.setImage("finalFlash.gif");
            this.cutIn = true;
        }
    }

}
