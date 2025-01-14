package org.openjfx.Multiplayer;

import org.openjfx.ScoreBar;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Hitbox;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.gameHandler.BreakOut;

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
        this.hitbox = new Hitbox(PosX, PosY, width, Height);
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
        if (this.keyUp && this.getPosY() > ScoreBar.scorebarHeight) {
            this.setPosY(this.getPosY() - Plateforme.speed);
        }
        if (this.keyDown && this.getPosY() + this.getHeight() < BreakOut.getScreenHeight()) {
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
    public void collision(Balle balle, boolean joueur1) {
        if (balle.getHitbox().isCollide(this.hitbox)) {
            // Collision avec les côté
            if (balle.isCollide(this.getLeft()) || balle.isCollide(this.getRight())) {
                balle.reverseVx();
            } else {
                // Collision avec le haut et le bas
                if (balle.isCollide(this.getUp()) || balle.isCollide(this.getC1()) || balle.isCollide(this.getC2())) {
                    if (this.keyUp) {
                        if (joueur1) {
                            balle.setPosX(balle.getPosX() + this.width + 1);
                            balle.setPosY(balle.getPosY() + balle.getVy());
                            // balle.setVy(balle.getVy());
                        } else {
                            balle.setPosX(balle.getPosX() - (this.width + 1));
                            balle.setPosY(balle.getPosY() + balle.getVy());
                            // balle.setVy(balle.getVy());
                        }
                        System.out.println("Test Haut");
                    } else {
                        balle.setVy(-balle.getVy());
                    }
                } else if (balle.isCollide(this.getDown()) || balle.isCollide(this.getC3())
                        || balle.isCollide(this.getC4())) {
                    if (this.keyDown) {
                        if (joueur1) {
                            balle.setPosX(balle.getPosX() - (this.width + 10));
                            balle.setPosY(balle.getPosY() - balle.getVy());
                            // balle.setVy(-balle.getVy());
                            System.out.println("test joueur 1");
                        } else {
                            balle.setPosX(balle.getPosX() + (this.width + 1));
                            balle.setPosY(balle.getPosY() - balle.getVy());
                            // balle.setVy(-balle.getVy());
                            System.out.println("test joueur 2");
                        }
                        System.out.println("Test Bas");
                    } else {
                        balle.setVy(-balle.getVy());
                    }
                } else if (balle.isCollide(this.getDown()) || balle.isCollide(this.getUp())) {
                    if (this.keyUp || this.keyDown) {
                        balle.reboundHorizontal();
                    }
                    balle.setVy(-balle.getVy());
                }
            }
        } else if (balle.isCollide(this.getLeft()) && balle.isCollide(this.getRight())
                || balle.isCollide(this.getUp()) && balle.isCollide(this.getDown())
                || balle.isCollide(this.getUp()) && balle.isCollide(this.getLeft())
                || balle.isCollide(this.getUp()) && balle.isCollide(this.getRight())
                || balle.isCollide(this.getDown()) && balle.isCollide(this.getLeft())
                || balle.isCollide(this.getDown()) && balle.isCollide(this.getRight())
                || balle.isCollide(this.getLeft()) && balle.isCollide(this.getC1())
                || balle.isCollide(this.getLeft()) && balle.isCollide(this.getC3())
                || balle.isCollide(this.getRight()) && balle.isCollide(this.getC2())
                || balle.isCollide(this.getRight()) && balle.isCollide(this.getC4())) {
            balle.setPosX(this.posX + 10);
            balle.setPosY(this.posY);
        } else {
            if (Math.abs(balle.getVy()) == Math.abs(speed)) {
                if (balle.getVy() < 0) {
                    balle.setVy(balle.getSpeed());
                } else {
                    balle.setVy(-balle.getSpeed());
                }
            }
        }
    }
}
