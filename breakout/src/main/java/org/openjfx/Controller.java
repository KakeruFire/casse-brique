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

    public void handleKeyPressPlayer2(KeyEvent e) {
        switch (e.getCode()) {
            case UP: // Joueur 2 monte
                this.up = true;
                break;
            case DOWN: // Joueur 2 descend
                this.down = true;
                break;
            default:
                break;
        }
    }

    public void handleKeyPressPlayer1(KeyEvent e) {
        switch (e.getCode()) {
            case Z: // Joueur 1 monte
                this.up = true;
                break;
            case S: // Joueur 1 descend
                this.down = true;
                break;

        }
    }

    public void handleKeyReleasePlayer1(KeyEvent e) {
        switch (e.getCode()) {
            case Z:
                this.up = false;
                break;
            case S:
                this.down = false;
                break;
        }
    }

    public void handleKeyReleasePlayer2(KeyEvent e) {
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

    public void updatePosController() {
       if(this.up){
            this.setPosY(this.getPosY() - 2);
       }
       if(this.down){
        this.setPosY(this.getPosY() + 2);
   }
    }

}