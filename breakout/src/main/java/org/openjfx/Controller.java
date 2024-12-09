package org.openjfx;

import org.openjfx.Sprites.Plateforme;
import javafx.scene.input.KeyEvent;

/**
 * La classe Controller gère les entrées clavier pour déplacer une plateforme
 * (ou contrôleur) sur l'écran. Elle permet de déplacer la plateforme vers le
 * haut
 * ou le bas en fonction des touches pressées.
 * 
 * Cette classe étend la classe Plateforme, qui représente une plateforme dans
 * le jeu.
 */
public class Controller extends Plateforme {

    // Indicateurs pour savoir si les touches de mouvement sont pressées
    private boolean up;
    private boolean down;

    /**
     * Constructeur pour initialiser un contrôleur avec ses coordonnées et
     * dimensions.
     * 
     * @param up   boolean qui représente si le controller va en haut
     * @param down boolean qui représente si le controller va en bas
     * 
     * @author Ibrir Mohamed
     */
    public Controller(int PosX, int PosY, int width, int Height, String name) {
        super(PosX, PosY, width, Height, name);
        this.up = false;
        this.down = false;
    }

    /**
     * Gère l'événement lorsqu'une touche est pressée. Cette méthode met à jour
     * les indicateurs de mouvement en fonction de la touche pressée.
     * 
     * @param e         L'événement de la touche pressée.
     * @param isPlayer1 Vrai si c'est le contrôleur du joueur 1, sinon c'est le
     *                  joueur 2.
     */
    public void handleKeyPress(KeyEvent e, boolean isPlayer1) {
        if (isPlayer1) {
            switch (e.getCode()) {
                case Z:
                    this.up = true;
                    break;
                case S:
                    this.down = true;
                    break;
                default:
                    break;
            }
        } else {
            switch (e.getCode()) {
                case UP:
                    this.up = true;
                    break;
                case DOWN:
                    this.down = true;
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
     * @param e         L'événement de la touche relâchée.
     * @param isPlayer1 Vrai si c'est le contrôleur du joueur 1, sinon c'est le
     *                  joueur 2.
     */
    public void handleKeyRelease(KeyEvent e, boolean isPlayer1) {
        if (isPlayer1) {
            switch (e.getCode()) {
                case Z:
                    this.up = false;
                    break;
                case S:
                    this.down = false;
                    break;
                default:
                    break;
            }
        } else {
            switch (e.getCode()) {
                case UP:
                    this.up = false;
                    break;
                case DOWN:
                    this.down = false;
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
        if (this.up && this.getPosY() + height / 4 > 0) {
            this.setPosY(this.getPosY() - 2);
        }
        if (this.down && this.getPosY() + 3 * height / 4 < MultiJoueur.getScreenHeight()) {
            this.setPosY(this.getPosY() + 2);
        }
    }

    /**
     * Retourne l'état de la touche "haut" (si elle est pressée ou non).
     * 
     * @return Vrai si la touche "haut" est pressée, sinon faux.
     */
    public boolean getup() {
        return this.up;
    }

    /**
     * Retourne l'état de la touche "bas" (si elle est pressée ou non).
     * 
     * @return Vrai si la touche "bas" est pressée, sinon faux.
     */
    public boolean getdown() {
        return this.down;
    }

}
