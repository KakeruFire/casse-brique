package org.openjfx;

import org.openjfx.Sprites.Plateforme;
import javafx.scene.input.KeyEvent;

/**
 * La classe Controller gère les entrées clavier pour déplacer une plateforme
 * (ou contrôleur) sur l'écran. Elle permet de déplacer la plateforme vers le haut
 * ou le bas en fonction des touches pressées.
 * 
 * Cette classe étend la classe Plateforme, qui représente une plateforme dans
 * le jeu.
 */
public class Controller extends Plateforme {

    // Indicateurs pour savoir si les touches de mouvement sont pressées
    private boolean left;
    private boolean right;

    /**
     * Constructeur pour initialiser un contrôleur avec ses coordonnées et dimensions.
     * 
     * @param up    boolean qui représente si le controller va en haut
     * @param down  boolean qui représente si le controller va en bas
     * 
     * @author Ibrir Mohamed
     */
    public Controller(int PosX, int PosY, int width, int Height, String name) {
        super(PosX, PosY, width, Height, name);
        this.right = false;
        this.left = false;
    }

    /**
     * Gère l'événement lorsqu'une touche est pressée. Cette méthode met à jour
     * les indicateurs de mouvement en fonction de la touche pressée.
     * 
     * @param e L'événement de la touche pressée.
     * @param isPlayer1 Vrai si c'est le contrôleur du joueur 1, sinon c'est le joueur 2.
     */
    public void handleKeyPress(KeyEvent e, boolean isPlayer1) {
        if (isPlayer1) {
            switch (e.getCode()) {
                case Q:
                    this.left = true;
                    break;
                case D:
                    this.right = true;
                    break;
                default:
                    break;
            }
        } else {
            switch (e.getCode()) {
                case LEFT:
                    this.left = true;
                    break;
                case RIGHT:
                    this.right = true;
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Gère l'événement lorsqu'une touche est relâchée. Cette méthode met à jour
     * les indicateurs de mouvement pour indiquer que la touche n'est plus pressée.
     * 
     * @param e L'événement de la touche relâchée.
     * @param isPlayer1 Vrai si c'est le contrôleur du joueur 1, sinon c'est le joueur 2.
     */
    public void handleKeyRelease(KeyEvent e, boolean isPlayer1) {
        if (isPlayer1) {
            switch (e.getCode()) {
                case Q:
                    this.left = false;
                    break;
                case D:
                    this.right = false;
                    break;
                default:
                    break;
            }
        } else {
            switch (e.getCode()) {
                case LEFT:
                    this.left = false;
                    break;
                case RIGHT:
                    this.right = false;
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Met à jour la position du contrôleur en fonction des touches pressées.
     * Si la touche "haut" est pressée, la plateforme se déplace vers le haut.
     * Si la touche "bas" est pressée, la plateforme se déplace vers le bas.
     * Cette méthode assure que la plateforme ne dépasse pas les bords de l'écran.
     */
    public void updatePosController() {
        if (this.left && this.getPosX() + width/4 > 0) {
            this.setPosX(this.getPosX() - 2);
        }
        if (this.right && this.getPosX() + 3*width/4 < MultiJoueur.getScreenWidth()) {
            this.setPosX(this.getPosX() + 2);
        }
    }

    /**
     * Retourne l'état de la touche "gauche" (si elle est pressée ou non).
     * 
     * @return Vrai si la touche "gauche" est pressée, sinon faux.
     */
    public boolean getLeft(){
        return this.left;
    }

    /**
     * Retourne l'état de la touche "droite" (si elle est pressée ou non).
     * 
     * @return Vrai si la touche "droite" est pressée, sinon faux.
     */
    public boolean getRight(){
        return this.right;
    }

}
