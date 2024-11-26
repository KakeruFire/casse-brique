package org.openjfx.Sprites;

import org.openjfx.BreakOut;

public class Balle extends AnimatedSprite {
    private static final int largeur = BreakOut.getScreenWidth();
    private static final int hauteur = BreakOut.getScreenHeight();
    private final int radius;
    private int vy;
    private int vx;
    private int speed;
    private int vmin;
    private int vmax;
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
        this.radius = this.width;
    }

    // Méthodes d'accès pour avoir la valeur de isStuck
    public static boolean isStuck() {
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
        return this.radius;
    }

    /**
     * Vérifie la collision avec la plateforme
     * 
     * @param plateforme la plateforme avec laquelle vérifier la collision
     * @return true si collision détectée, sinon false
     */
    public boolean checkCollisionWithRaquette(Plateforme plateforme) {
        // Vérifie si la balle touche la raquette
        int raquettePosX = plateforme.getPosX(); // Position horizontale de la raquette
        int raquettePosY = plateforme.getPosY(); // Position verticale de la raquette
        int raquetteWidth = plateforme.getWidth(); // Largeur de la raquette
        int raquetteHeight = plateforme.getHeight(); // Hauteur de la raquette

        boolean toucheDroite = this.posX + radius >= raquettePosX; // Vérifie si la balle est à droite de la raquette
        boolean toucheGauche = this.posX - radius <= raquettePosX + raquetteWidth; // Vérifie si la balle est à gauche
                                                                                   // de la raquette
        boolean toucheDessus = this.posY + radius >= raquettePosY; // Vérifie si la balle est au-dessus de la raquette
        boolean toucheDessous = this.posY - radius <= raquettePosY + raquetteHeight; // Vérifie si la balle est
                                                                                     // en-dessous de la raquette

        return toucheDroite && toucheGauche && toucheDessus && toucheDessous; // Retourne vrai si toutes les conditions
                                                                              // de collision sont remplies
    }

    /**
     * Vérifie la collision avec un sprite (comme une brique)
     * 
     * @param sprite le sprite à vérifier
     * @return true si collision détectée, sinon false
     */

    /**
     * Vérifie la collision avec un sprite (comme une brique)
     * 
     * @param sprite le sprite à vérifier
     * @return true si collision détectée, sinon false
     */
    public boolean isCollideWithSprite(Hitbox sprite) {
        return this.posX + radius / 2 > sprite.getPosX()
                && this.posX - radius / 2 < sprite.getPosX() + sprite.getWidth() &&
                this.posY + radius > sprite.getPosY() && this.posY - radius / 2 < sprite.getPosY() + sprite.getHeight();
    }

    /**
     * Modifie la trajectoire de la balle en fonction de l'impact avec une brique
     * 
     * @param brique la brique touchée
     */
    public void changeTrajectory(Brick brique) {
        if (this.isCollideWithSprite(brique)) {
            // Collision avec le haut et le bas
            boolean b = false;
            if (this.isCollideWithSprite(brique.getUp()) || this.isCollideWithSprite(brique.getDown())) {
                this.vy = -this.vy;
                b = true;
            }
            // Collision avec les côté
            if (this.isCollideWithSprite(brique.getLeft()) || this.isCollideWithSprite(brique.getRight())) {
                this.vx = -this.vx;
                if (b)
                    this.vy = -this.vy;
            }
            if (this.vx == 0) {
                if (this.isCollideWithSprite(brique.getUp())) {
                    this.vy = -Math.abs(this.vy);
                } else {
                    this.vy = Math.abs(this.vy);
                }
            }
        }
    }

    /**
     * Vérifie la collision avec les murs horizontaux (gauche et droite)
     * 
     * @param largeur largeur de l'écran de jeu
     * @return true si collision avec les murs latéraux détectée, sinon false
     */
    public boolean checkCollisionWithWallHori(int largeur) {
        // Vérifie si la balle touche les bords gauche ou droit de l'écran
        if (this.posX - this.radius <= 0 || this.posX >= largeur - this.radius * 2) { // Si la balle est à gauche ou à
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
        if (this.posY - this.radius * 2 <= 55) // Si la balle est au-dessus du plafond (55 pour qu'elle ne rentre pas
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

        //! Ce message concerne la fonction du dessus et du dessous, on fera en sorte que dans breakout quand la balle dépasse le sol
        //! Le jeu s'arrete car la pour l'istant c'est pas le cas de breakout
        //! laissez pour l'instant comme ça je vais m'en charger plus tard

    /**
     * Vérifie si la balle a touché le sol.
     * Cette méthode compare la position verticale de la balle avec la hauteur de l'écran
     * pour déterminer si la balle est au-dessous du niveau du sol.
     * 
     * @return true si la balle touche le sol, sinon false.
     */
    public boolean checkCollisionWithGround() {
        // Vérifie si la balle touche le sol
        if (this.posY + 2 * radius > hauteur) { // Si la balle est au niveau du sol
            return true; // Retourne vrai si collision
        }
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /**
     * Inverse la direction horizontale de la balle, lui permettant de rebondir
     * lorsqu'elle touche un objet ou un mur.
     * 
     * Si la balle est immobile horizontalement (vx == 0), elle commence à se déplacer
     * à la vitesse de la balle (speed). Ensuite, elle inverse sa direction horizontale.
     */
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed; // Si la balle est immobile, elle commence à se déplacer.
        }
        this.vx = -vx; // Inverse la direction horizontale de la balle.
    }

    /**
     * Annule le mouvement horizontal de la balle, la rendant immobile horizontalement.
     * Cela est généralement utilisé lorsque la balle doit être stoppée ou réinitialisée
     * dans une position spécifique.
     */
    public void reboundMilieu() {
        this.vx = 0;
    }

    /**
     * Inverse la direction horizontale de la balle vers la gauche.
     * Si la vitesse horizontale de la balle est actuellement nulle, elle est définie
     * sur la valeur négative de la vitesse initiale.
     * Sinon, la vitesse horizontale est inversée pour être négative.
     */
    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx);
        }
    }

    /**
     * Inverse la direction horizontale de la balle vers la droite.
     * Si la vitesse horizontale de la balle est actuellement nulle, elle est définie
     * sur la valeur positive de la vitesse initiale.
     * Sinon, la vitesse horizontale est inversée pour être positive.
     */
    public void reboundHorizontalDroite() {
        if (this.vx == 0) {
            this.vx = speed;
        } else {
            this.vx = Math.abs(vx);
        }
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
                this.posX += vx;
                this.posY += vy;
            } else {
                this.resetPosition(plateforme);
            }
        } else {
            this.posX += vx;
            this.posY += vy;
        }
    }

    /**
     * Libère la balle de son état bloqué sur la plateforme, permettant son mouvement.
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
     * @param estBloque true pour bloquer la balle sur la plateforme, false pour la libérer.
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
        this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
        this.posY = (plateforme.getPosY() - this.radius - 2) - 10;
    }

    /**
     * Arrête le mouvement de la balle en mettant ses vitesses horizontale (vx) et verticale (vy) à zéro.
     * 
     * Utilisé pour mettre en pause la balle, par exemple lors d'un arrêt temporaire du jeu.
     */
    public void pause() {
        this.vy = 0;
        this.vx = 0;
    }


    /**
     * Réinitialise les vitesses de la balle pour lui redonner un mouvement vertical vers le haut 
     * et annule tout mouvement horizontal.
     * 
     * Utilisé lorsque la balle doit être repositionnée et relancée avec une trajectoire initiale standard.
     */
    public void replaceBall() {
        this.vy = -Math.abs(this.speed);
        this.vx = 0;
    }

}
