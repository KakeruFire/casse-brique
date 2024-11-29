package org.openjfx.Sprites;

import org.openjfx.IA.IAPlateforme;
import org.openjfx.Main.BreakOut;

public class Balle extends AnimatedSprite {
    private static final int largeur = BreakOut.getScreenWidth();
    private static final int hauteur = BreakOut.getScreenHeight();
    private int vy;
    private int vx;
    private int speed;
    //private int vmin;
    //private int vmax;
    private static boolean isStuck = true;

    /**
     * Constructeur de la classe Balle
     * 
     * @param speed la vitesse initiale de la balle
     */
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 11, 11, "balle/ballemasterclass", ".png", 6, 4);
        this.vx = 0;
        this.vy = -Math.abs(speed);
        this.speed = speed;
    }
    //Méthodes d'accès pour avoir la valeur de isStuck
    public static boolean isStuck(){
        return isStuck;
    }

    // Méthodes d'accès pour récupérer les vitesses verticale et horizontale
    public int getVy() {
        return this.vy;
    }

    public int getVx() {
        return this.vx;
    }

    // Méthodes pour définir les vitesses verticale et horizontale
    public void setVy(int vy) {
        this.vy = vy;
    }

    public void setVx(int vx) {
        this.vx = vx;
    }

    // Méthode pour récupérer le rayon de la balle
    public int getRad() {
        return this.width;
    }
    private void reverseVx(){
        if(vx > 0){
            this.vx = -Math.abs(this.speed);
        }else{
            this.vx = Math.abs(this.speed);
        }
    }
    private void reverseVy(){
        if(vy > 0){
            this.vy = -Math.abs(this.speed);
        }else{
            this.vy = Math.abs(this.speed);
        }
    }
    /**
     * Modifie la trajectoire de la balle en fonction de l'impact avec une brique
     * 
     * @param brick de type Brick qui est la brique qui se fait heurté par la balle
     */
    public boolean changeTrajectory(Brick brick) {
        if (this.isCollide(brick)) {
            if(this.vx == 0){
                if(this.isCollide(brick.getUp())){
                    this.vy = -Math.abs(this.vy);
                }else if(this.isCollide(brick.getDown())){
                    this.vy = Math.abs(this.vy);
                }return true;
            }
            // Collision avec les côté
            if (this.isCollide(brick.getLeft()) || this.isCollide(brick.getRight())) {
                this.reverseVx();
            }else{
                //Collision avec les coins
                if(this.isCollide(brick.getC1()) || this.isCollide(brick.getC2())|| this.isCollide(brick.getC3()) || this.isCollide(brick.getC4())){
                    this.reverseVy();
                    return true;
                }
                // Collision avec le haut et le bas
                if(this.isCollide(brick.getUp()) || this.isCollide(brick.getDown())) {
                    this.reverseVy();
                }return true;
            }
        }return false;
    }
    /**
     * Modifie la trajectoire de la balle en fonction de l'impact avec une brique
     * 
     * @param brick de type Boss qui est le boss qui se fait heurté par la balle
     */
    public boolean changeTrajectory(Boss boss) {
        if (this.isCollide(boss)) {
            if(this.vx == 0){
                if(this.isCollide(boss.getUp())){
                    this.vy = -Math.abs(this.vy);
                }else if(this.isCollide(boss.getDown())){
                    this.vy = Math.abs(this.vy);
                }return true;
            }
            // Collision avec les côté
            if (this.isCollide(boss.getLeft()) || this.isCollide(boss.getRight())) {
                this.reverseVx();
            }else{
                //Collision avec les coins
                if(this.isCollide(boss.getC1()) || this.isCollide(boss.getC2())|| this.isCollide(boss.getC3()) || this.isCollide(boss.getC4())){
                    this.reverseVy();
                    return true;
                }
                // Collision avec le haut et le bas
                if(this.isCollide(boss.getUp()) || this.isCollide(boss.getDown())) {
                    this.reverseVy();
                }return true;
            }
        }return false;
    }
    /**
     * Modifie la trajectoire de la balle en fonction de l'impact avec une brique
     * 
     * @param ia de type IAPlateforme qui est l'ia qui se fait heurté par la balle
     */
    public boolean changeTrajectory(IAPlateforme ia) {
        if (this.isCollide(ia)) {
            if(this.vx == 0){
                if(this.isCollide(ia.getUp())){
                    this.vy = -Math.abs(this.vy);
                }else if(this.isCollide(ia.getDown())){
                    this.vy = Math.abs(this.vy);
                }return true;
            }
            // Collision avec les côté
            if (this.isCollide(ia.getLeft()) || this.isCollide(ia.getRight())) {
                this.reverseVx();
            }else{
                //Collision avec les coins
                if(this.isCollide(ia.getC1()) || this.isCollide(ia.getC2())|| this.isCollide(ia.getC3()) || this.isCollide(ia.getC4())){
                    this.reverseVy();
                    return true;
                }
                // Collision avec le haut et le bas
                if(this.isCollide(ia.getUp()) || this.isCollide(ia.getDown())) {
                    this.reverseVy();
                }return true;
            }
        }return false;
    }

    /**
     * Vérifie la collision avec les murs horizontaux (gauche et droite)
     * 
     * @param largeur largeur de l'écran de jeu
     * @return true si collision avec les murs latéraux détectée, sinon false
     */
    public boolean checkCollisionWithWallHori(int largeur) {
        // Vérifie si la balle touche les bords gauche ou droit de l'écran
        if (this.posX - this.width <= 0 || this.posX >= largeur - this.width * 2) { // Si la balle est à gauche ou à
            // droite de l'écran
            return true; // Retourne vrai si collision
        }
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /**
     * Vérifie la collision avec le plafond
     * 
     * @return true si collision avec le plafond détectée, sinon false
     */
    public boolean checkCollisionWithWallVerti() {
        // Vérifie si la balle touche le plafond
        if (this.posY <= 50) // Si la balle est au-dessus du plafond (50 pour qu'elle ne rentre pas
                                               // dans la scorebar)
            return true; // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /**
     * Vérifie si la balle est tombée au sol (sous la plateforme)
     * 
     * @param plateforme la plateforme du jeu
     * @return true si la balle est sous la plateforme, sinon false
     */
    public boolean checkCollisionWithGround(Plateforme plateforme) {
        // Vérifie si la balle touche le sol
        if (this.posY > plateforme.getPosY()) { // Si la balle est en dessous de la plateforme
            return true;
        } // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    // Méthode pour inverser la direction horizontale de la balle
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed;
        }
        this.vx = -vx; // Inverse la vitesse horizontale de la balle
    }

    public void reboundMilieu() {
        this.vx = 0;
    }

    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx);
        } // Assure que la vitesse horizontale est positive (vers la gauche)
    }

    public void reboundHorizontalDroite() {
        if (this.vx == 0) {
            this.vx = speed;
        } else {
            this.vx = Math.abs(vx);// Assure que la vitesse horizontale est négative (vers la droite)
        }
    }

    public void reboundVertical() {
        this.vy = -vy; // Inverse la vitesse verticale de la balle
    }

    /**
     * Met à jour la position de la balle en fonction de sa vitesse
     * 
     * @param plateforme la plateforme à laquelle la balle est liée (si elle est
     *                   bloquée)
     */
    public void updatePosition(Plateforme plateforme) {
        if (!isStuck) {
            this.setPosX(posX + vx);
            this.setPosY(posY + vy);
        } else {
            this.setPosX(plateforme.getPosX() + (plateforme.getWidth() / 2));
            this.setPosY((plateforme.getPosY() - this.width - 2) -10);
        }
    }

    public static void release() {
        isStuck = false;
    }

    public static boolean getisStuck(){
        return isStuck;
    }

    public static void setIsStuck(boolean estBloque) {
        isStuck = estBloque;
    }

    public static void startingBall(boolean start) {
        if (start)
            release();
    }

    /**
     * Lance ou bloque la balle selon le paramètre isMoving.
     * 
     * @param isMoving - true pour lancer la balle, false pour la maintenir bloquée.
     */
    public static void launch(boolean isMoving) {
        if (isMoving) {
            release(); // Libère la balle pour qu'elle commence à se déplacer
        } else {
            setIsStuck(true); // Bloque la balle sur la plateforme
        }
    }

    /**
     * Réinitialise la position de la balle au-dessus de la plateforme
     * 
     * @param plateforme la plateforme pour positionner la balle
     */
    public void resetPosition(Plateforme plateforme) {
        this.setPosX(plateforme.getPosX() + (plateforme.getWidth() / 2));
        this.setPosY((plateforme.getPosY() - this.width - 2) - 10);
    }

    // Méthodes pour arrêter et reprendre la balle
    public void pause() {
        this.vy = 0;
        this.vx = 0;
    }

    public void resume() {
        this.vy = this.speed;
        this.vx = this.speed;
    }

    public void replaceBall() {
        this.vy = -Math.abs(this.speed);
        this.vx = 0;
    }
}
