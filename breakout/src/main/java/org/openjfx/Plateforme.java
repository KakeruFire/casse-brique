package org.openjfx; 

import javafx.scene.canvas.GraphicsContext; //permet de dessiner des formes ici la plateforme

public class Plateforme {
    private double xPos; // position horizontale de la plateforme
    private double yPos; // position verticale de la plateforme
    private int width; // largeur de la plateforme
    private int height; // longueur de la plateforme

    public Plateforme(double xPos, double yPos, int width, int height) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.width = width;
        this.height = height;
    }

    //Accesseurs : 

    public double getXPos() {
        return xPos;
    }

    public void setXPos(double xPos) {
        this.xPos = xPos;
    }

    public double getYPos() {
        return yPos;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void draw(GraphicsContext gc) { // dessine la platefrome sous forme d'un rectangle rempli avec la couleur définie dans gc
        gc.fillRect(xPos - width / 2, yPos - height / 2, width, height);
    } 

    public boolean checkCollision(double ballX, double ballY, double ballSize) {
        return ballY + ballSize >= yPos - height / 2 && ballX + ballSize >= xPos - width / 2 && ballX <= xPos + width / 2;
    }
}
