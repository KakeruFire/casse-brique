package org.openjfx.Sprites;

import org.openjfx.BreakOut;

import javafx.scene.canvas.GraphicsContext;

//import javafx.scene.canvas.GraphicsContext;

public class Balle extends Sprite{
    private static final short largeur = BreakOut.getWidth();
	private static final short hauteur = BreakOut.getHeight();
    private final byte radius;
    private byte vy;
	private byte vx;
    private byte vmin;
    private byte vmax;

        
    public Balle(byte speed, byte vmin, byte vmax) {
        super((short) (largeur / (short)2), (short) (hauteur / (short)2) , (short) 20, (short) 20, "");
        this.vx = speed;
        this.vy = speed;
        this.vmin = vmin;
        this.vmax = vmax;
        this.radius = 12;
    }
    

    // Méthode pour gérer la collision avec la raquette
    public boolean checkCollisionWithRaquette(Plateforme plateform) {
        if (this.posX + radius >= plateform.getPosX() && this.posX - radius <= plateform.getPosX() + plateform.getWidth() &&
            this.posY + radius >= plateform.getPosY() && this.posY - radius <= plateform.getPosY() + plateform.getHeight()) return true;
        return false;
    }

    public boolean checkCollisionWithBrique(Brick brique) {
        // Collision sur la brique
        return this.posX + this.radius >= brique.getPosX() && this.posX <= brique.getPosX() + brique.getWidth() && this.posY + this.radius >= brique.getPosY() && this.posY <= brique.getPosY() + brique.getHeight();
    }

    public boolean checkCollisionBrickX(short brickX, short brickWidth){
        //Vérifie la collision de la balle sur la largeur de la brique
        return this.posX + this.radius - this.vx < brickX || this.posX - this.vx > brickX + brickWidth;
    }

    
    // Méthode pour gérer la collision avec le mur
    public boolean checkCollisionWithWallHori(short largeur) {
        // Collision avec les bords gauche et droit
        if (posX <= 0 || posX >= largeur - radius) return true;
        return false;
    }

    // Méthode pour gérer la collision avec le plafond
    public boolean checkCollisionWithWallVerti() {
        // Collision avec les bords supérieur
        if (this.posY - radius <= 0) return true;
        return false;
    }

    // Méthode pour gérer la collision avec le sol
    public boolean checkCollisionWiththeground(Plateforme plateforme){
        if(this.posY > plateforme.getPosY()) return true;
        return false;
    }

    // Inverser la direction horizontale
    public void reboundHorizontal() {
        this.vx = (byte) -vx;  // Inverser la vitesse horizontale
    }

    // Inverser la direction verticale
    public void reboundVertical() {
        this.vy = (byte) -vy;  // Inverser la vitesse verticale
    }

    // Méthode pour mettre à jour la position de la balle
    public void updatePosition(byte deltaTime) {
        // Mettre à jour la position en fonction de la vitesse
        this.posX += vx * deltaTime;
        this.posY += vy * deltaTime;
    }
    /*
    public void adjustSpeed() {
        // Modifier la vitesse horizontale (vx)
        if (Math.abs(vx) < vmin) {
            vx = (vx < 0) ? -vmin : vmin;  // Si vx est trop petit, l'ajuster
        } else if (Math.abs(vx) > vmax) {
            vx = (vx < 0) ? -vmax : vmax;  // Si vx est trop grand, l'ajuster
        }
    
        // Modifier la vitesse verticale (vy)
        if (Math.abs(vy) < vmin) {
            vy = (vy < 0) ? -vmin : vmin;  // Si vy est trop petit, l'ajuster
        } else if (Math.abs(vy) > vmax) {
            vy = (vy < 0) ? -vmax : vmax;  // Si vy est trop grand, l'ajuster
        }
    }
    

    // Méthode pour vérifier les collisions avant d'appliquer le mouvement
    public void checkFutureCollisionWithWall(short hauteurmur, short largeurmur, byte deltaTime) {
        // Calcul de la position prédite
        short nextX = (short) (this.posX + vx * deltaTime);
        short nextY = (short) (this.posY + vy * deltaTime);

        // Collision avec les bords gauche et droit
        if (nextX - radius < 0 || nextX + radius > largeurmur) {
            reboundHorizontal();
            // Réinitialiser la position après avoir rebondi
            if (nextX - radius < 0) {
                this.posX = radius;
            } else if (nextX + radius > largeurmur) {
                this.posX = largeurmur - radius;
            }
        }

        // Collision avec les bords supérieur et inférieur
        if (nextY - radius < 0 || nextY + radius > hauteurmur) {
            reboundVertical();
            // Réinitialiser la position après avoir rebondi
            if (nextY - radius < 0) {
                this.posY = radius;
            } else if (nextY + radius > hauteurmur) {
                this.posY = hauteurmur - radius;
            }
        }
    }*/

    // Mise à jour de la balle à chaque frame (garder si on en a besoin)
    /*public void update(short deltaTime, int hauteurmur, int largeurmur, Plateforme raquette, Brick[] briques, short x, short y, short h, short w) {
        // Vérifier la future collision avant de mettre à jour la position
        checkFutureCollisionWithWall(hauteurmur, largeurmur, deltaTime);

        // Mettre à jour la position après avoir géré les collisions
        updatePosition(deltaTime);

        // Vérification des collisions avec la raquette
        checkCollisionWithRaquette(raquette);

        // Ajustement de la vitesse de la balle
        adjustSpeed();

        // Vérification des collisions avec les briques
        for (int i = 0; i < briques.length; i++) {
            if (checkCollisionWithBriqueHeight(briques[i], x, y, h, w)) {
                briques[i] = null; // Enlever la brique si collision
                break;
            }if(checkCollisionWithBriqueWidth(briques[i], x, y, h, w)){
                briques[i] = null; // Enlever la brique si collision
                break;
            }
        }
    }*/
    

    /*public static void main(String[] args) {
        launch(args);
    }*/

    private static void launch(String[] args) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'launch'");
    }

    public byte getvy(){
        return this.vy;
    }

    public byte getvx(){
        return this.vx;
    }

    public short getrad(){
        return this.radius;
    }

    public void resetPosition() {
        this.posX = (short) ((short) largeur / 2);
        this.posY = (short) ((short) hauteur / 2);
        this.vx = vmin; // Redémarrer avec la vitesse minimale ou initiale
        this.vy = vmin;
    }

    public void drawball(GraphicsContext gc){
        gc.fillOval(posX, posY, radius, radius);
    }
    
}
