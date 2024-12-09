package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Balle;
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
    private boolean keyUp;
    private boolean keyDown;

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
        this.keyUp = false;
        this.keyDown = false;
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
                    this.keyUp = true;
                    break;
                case S:
                    this.keyDown = true;
                    break;
                default:
                    break;
            }
        } else {
            switch (e.getCode()) {
                case UP:
                    this.keyUp = true;
                    break;
                case DOWN:
                    this.keyDown = true;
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
                    this.keyUp = false;
                    break;
                case S:
                    this.keyDown = false;
                    break;
                default:
                    break;
            }
        } else {
            switch (e.getCode()) {
                case UP:
                    this.keyUp = false;
                    break;
                case DOWN:
                    this.keyDown = false;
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
        if (this.keyUp && this.getPosY() + height / 4 > 0) {
            this.setPosY(this.getPosY() - Plateforme.speed);
        }
        if (this.keyDown && this.getPosY() + 3 * height / 4 < MultiJoueur.getScreenHeight()) {
            this.setPosY(this.getPosY() + Plateforme.speed);
        }
    }

    /**
     * Retourne l'état de la touche "haut" (si elle est pressée ou non).
     * 
     * @return Vrai si la touche "haut" est pressée, sinon faux.
     */
    public boolean getup() {
        return this.keyUp;
    }

    /**
     * Retourne l'état de la touche "bas" (si elle est pressée ou non).
     * 
     * @return Vrai si la touche "bas" est pressée, sinon faux.
     */
    public boolean getdown() {
        return this.keyDown;
    }

    /**
     * Gère la collision entre la balle et la plateforme
     * 
     * @param balle La balle à vérifier.
     */
    public void collision(Balle balle, boolean isPlayer1) {
        int ballePosY = balle.getPosY();
        int ballePosX = balle.getPosX();

        int upperPart = this.posY;
        int middle = this.posY + this.height / 3;
        int lowerPart = this.posY + (2 * this.height) / 3;

        boolean corner;
        boolean corner2;

        if (isPlayer1) {
            corner = balle.isCollide(this.c1);
            corner2 = balle.isCollide(this.c3);

            if (balle.isCollide(this.getRight()) || balle.isCollide(this.getLeft())) {
                balle.setVy(-balle.getVy());
            }

            if (Math.abs(ballePosX - this.getPosX()) <= balle.getRad()) {
                if (ballePosY >= upperPart && ballePosY < middle) {
                    balle.setVx(-balle.getSpeed()); // Haut
                } else if (ballePosY >= middle && ballePosY < lowerPart) {
                    // Milieu
                    balle.setVx(-balle.getSpeed()); // Inverse la direction horizontale
                } else if (ballePosY >= lowerPart && ballePosY <= this.posY + this.height) {
                    balle.setVy(balle.getSpeed()); // Bas
                }
            }

            if (corner || corner2) {
                balle.reverseVy();
            }

        } else {
            corner = balle.isCollide(this.c2);
            corner2 = balle.isCollide(this.c4);

            if (balle.isCollide(this.up) || balle.isCollide(this.down)) {
                balle.setVy(-balle.getVy());
            }

            if (Math.abs(ballePosX - this.getPosX()) <= balle.getRad()) {
                if (ballePosY >= upperPart && ballePosY < middle) {
                    balle.setVy(-balle.getSpeed()); // Haut
                } else if (ballePosY >= middle && ballePosY < lowerPart) {
                    // Milieu
                    balle.setVx(-balle.getSpeed()); // Inverse la direction horizontale
                } else if (ballePosY >= lowerPart && ballePosY <= this.posY + this.height) {
                    balle.setVy(balle.getSpeed()); // Bas
                }
            }

            if (corner || corner2) {
                balle.reverseVy();
            }

        }

    }

}
