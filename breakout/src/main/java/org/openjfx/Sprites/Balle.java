package org.openjfx.Sprites;

import java.util.Random;

import org.openjfx.gameHandler.BreakOut;

public class Balle extends AnimatedSprite {
    private static final int largeur = BreakOut.getScreenWidth();
    private static final int hauteur = BreakOut.getScreenHeight();
    private int vy;
    private int vx;
    private int speed;
    private static boolean isStuck = true;

    /**
     * Constructeur de la classe Balle
     * 
     * @param speed la vitesse initiale de la balle
     * 
     * @author Khatiri Mohamed
     * @version 2.0
     */
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 11, 11, "balle/ballemasterclass", ".png", 6, 4);
        this.vx = 0;
        this.vy = -Math.abs(speed);
        this.speed = speed;
    }

    // Méthodes d'accès pour avoir la valeur de isStuck
    public static boolean isStuck() {
        return isStuck;
    }

    // Méthodes d'accès pour récupérer les vitesses verticale et horizontale
    public int getVy() {
        return this.vy;
    }

    public int getSpeed() {
        return speed;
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

    /*
     * Méthode qui inverse la vitesse horizontale de la balle
     */
    public void reverseVx() {
        if (vx > 0) {
            this.vx = -Math.abs(this.speed);
        } else {
            this.vx = Math.abs(this.speed);
        }
    }

    /*
     * Méthode qui inverse la vitesse verticale de la balle
     */
    public void reverseVy() {
        if (this.vy > 0) {
            this.vy = -Math.abs(this.speed);
        } else {
            this.vy = Math.abs(this.speed);
        }
    }

    /**
     * Modifie la trajectoire de la balle en fonction de l'impact avec une brique
     * 
     * @param collider de type BallCollider qui est le sprite qui se fait heurté par
     *                 la balle
     */
    public boolean changeTrajectory(BallCollider collider) {

        if (this.isCollide(collider)) {
            //Si la balle arrive à la verticale
            if (this.vx == 0) {
                return colliderWithUpDown(collider);
            }
            //Si la balle arrive à l'horizontal:
            if(this.vy == 0){
                return collideWithSide(collider);
            }
            // Collision avec les côté
            if(!collideWithSide(collider)){
                return colliderWithUpDown(collider);
            }else {
                return true;
            }
        }
        return false;
    }
    /**
     * Méthode qui gère la collision avec les côté gauche et droit d'un ballCollider
     * @param collider le ballCollider avec qui la balle rentre en collision
     * @return true si la collision a lieu, false sinon
     */
    private boolean collideWithSide(BallCollider collider){
        if (this.isCollide(collider.getLeft())) {
            this.vx = -Math.abs(this.vx);
            return true;
        } else if (this.isCollide(collider.getRight())) {
            this.vx = Math.abs(this.vx);
            return true;
        }
        return false;
    }
    /**
     * Méthode qui gère la collision avec les côté haut et bas d'un ballCollider
     * @param collider le ballCollider avec qui la balle rentre en collision
     * @return true si la collision a lieu, false sinon
     */
    private boolean colliderWithUpDown(BallCollider collider){
        // Collision avec le haut et le bas
        if (this.isCollide(collider.getUp())) {
            this.vy = -Math.abs(this.vy);
            return true;
        } else if (this.isCollide(collider.getDown())) {
            this.vy = Math.abs(this.vy);
            return true;
        }return false;
    }

    /**
     * Vérifie la collision avec les murs horizontaux (gauche et droite)
     * 
     * @return true si collision avec les murs latéraux détectée, sinon false
     */
    public boolean checkCollisionWithWallHori() {
        // Vérifie si la balle touche les bords gauche ou droit de l'écran
        if (this.posX - this.width <= 0 || this.posX >= BreakOut.getScreenWidth() - this.width * 2) { // Si la balle est
                                                                                                      // à gauche ou à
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
     * Vérifie si la balle est tombée au sol
     * 
     * @return true si la balle est sous la plateforme, sinon false
     */
    public boolean checkCollisionWithGround() {
        // Vérifie si la balle touche le sol
        if (this.posY > BreakOut.getScreenHeight()) {
            return true;
        } // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /**
     * Inverse la direction horizontale de la balle, lui permettant de rebondir
     * lorsqu'elle touche un objet ou un mur.
     * 
     * Si la balle est immobile horizontalement (vx == 0), elle commence à se
     * déplacer
     * à la vitesse de la balle (speed). Ensuite, elle inverse sa direction
     * horizontale.
     */
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed; // Si la balle est immobile, elle commence à se déplacer.
        }
        this.vx = -vx; // Inverse la direction horizontale de la balle.
    }

    /**
     * Annule le mouvement horizontal de la balle, la rendant immobile
     * horizontalement.
     * Cela est généralement utilisé lorsque la balle doit être stoppée ou
     * réinitialisée
     * dans une position spécifique.
     */
    public void reboundMilieu() {
        this.vx = 0;
        this.vy = -this.vy;
    }

    /**
     * Inverse la direction horizontale de la balle vers la gauche.
     * Si la vitesse horizontale de la balle est actuellement nulle, elle est
     * définie
     * sur la valeur négative de la vitesse initiale.
     * Sinon, la vitesse horizontale est inversée pour être négative.
     */
    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx); // Assure que la vitesse horizontale est positive (vers la gauche)
        }
        this.vy = -this.vy;
    }

    /**
     * Inverse la direction horizontale de la balle vers la droite.
     * Si la vitesse horizontale de la balle est actuellement nulle, elle est
     * définie
     * sur la valeur positive de la vitesse initiale.
     * Sinon, la vitesse horizontale est inversée pour être positive.
     */
    public void reboundHorizontalDroite() {
        if (this.vx == 0) {
            this.vx = speed;
        } else {
            this.vx = Math.abs(vx);// Assure que la vitesse horizontale est négative (vers la droite)
        }
        this.vy = -this.vy;
    }

    /**
     * Inverse la direction verticale de la balle.
     * Cela est généralement utilisé lorsqu'un impact se produit, par exemple,
     * avec une brique ou un mur.
     */
    public void reboundVertical() {
        this.vy = -vy;
    }

    /**
     * Met à jour la position de la balle en fonction de sa vitesse.
     * 
     * Si le jeu n'est pas en mode multijoueur et que la balle est bloquée
     * (`isStuck` est true), elle est repositionnée au-dessus de la plateforme.
     * Sinon, la position de la balle est mise à jour selon ses vecteurs de vitesse
     * horizontale (vx) et verticale (vy).
     * 
     * En mode multijoueur, la position de la balle est toujours mise à jour
     * indépendamment de l'état de `isStuck`.
     * 
     * @param plateforme  la plateforme utilisée pour repositionner la balle si elle
     *                    est bloquée.
     * @param multijoueur true si le jeu est en mode multijoueur, false sinon.
     */
    public void updatePosition(Plateforme plateforme, boolean multijoueur) {
        if (!multijoueur) {
            if (!isStuck) {
                this.setPosX(this.posX + this.vx);
                this.setPosY(this.posY + this.vy);
            } else {
                this.resetPosition(plateforme);
            }
        } else {
            this.setPosX(this.posX + this.vx);
            this.setPosY(this.posY + this.vy);
        }
    }

    /**
     * Libère la balle de son état bloqué sur la plateforme, permettant son
     * mouvement.
     */
    public static void release() {
        isStuck = false;
    }

    /**
     * Vérifie si la balle est actuellement bloquée sur la plateforme.
     * 
     * @return true si la balle est bloquée, false sinon.
     */
    public static boolean getisStuck() {
        return isStuck;
    }

    /**
     * Définit l'état de la balle comme bloqué ou libéré.
     * 
     * @param estBloque true pour bloquer la balle sur la plateforme, false pour la
     *                  libérer.
     */
    public static void setIsStuck(boolean estBloque) {
        isStuck = estBloque;
    }

    /**
     * Lance la balle si le paramètre `start` est défini à true.
     * Si `start` est false, aucune action n'est effectuée.
     * 
     * @param start true pour lancer la balle, false pour ne rien faire.
     */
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

    /**
     * Arrête le mouvement de la balle en mettant ses vitesses horizontale (vx) et
     * verticale (vy) à zéro.
     * 
     * Utilisé pour mettre en pause la balle, par exemple lors d'un arrêt temporaire
     * du jeu.
     */
    public void pause() {
        this.vy = 0;
        this.vx = 0;
    }

    /**
     * Réinitialise les vitesses de la balle pour lui redonner un mouvement vertical
     * vers le haut
     * et annule tout mouvement horizontal.
     * 
     * Utilisé lorsque la balle doit être repositionnée et relancée avec une
     * trajectoire initiale standard.
     */
    public void replaceBall() {
        this.vy = -Math.abs(this.speed);
        this.vx = 0;
    }

    public void multiLaunch() {
        this.setPosX(BreakOut.getScreenWidth() / 2);
        this.setPosY(BreakOut.getScreenHeight() / 2);
        Random rand = new Random();
        int a = rand.nextInt(1);
        int b = rand.nextInt(1);
        if (a == 0) {
            this.setVy(this.speed);
        } else {
            this.setVy(-this.speed);
        }
        if (b == 0) {
            this.setVx(this.speed);
        } else {
            this.setVx(-this.speed);
        }
    }

}
