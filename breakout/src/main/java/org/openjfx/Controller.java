package org.openjfx;

import org.openjfx.Sprites.Plateforme;
import javafx.scene.input.KeyEvent;

public class Controller extends Plateforme {

    private boolean up;
    private boolean down;

    public Controller(int PosX, int PosY, int width, int Height, String name) {
        super(PosX, PosY, width, Height, name);
        this.up = false;
        this.down = false;
    }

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

    public void updatePosController() {
        if (this.up && this.getPosY() + height/4 > 0) {
            this.setPosY(this.getPosY() - 2);
        }
        if (this.down && this.getPosY() + 3*height/4 < MultiJoueur.getScreenHeight()) {
            this.setPosY(this.getPosY() + 2);
        }
    }

}