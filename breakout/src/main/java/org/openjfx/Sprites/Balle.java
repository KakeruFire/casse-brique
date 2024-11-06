package org.openjfx.Sprites;

import org.openjfx.BreakOut;

import javafx.scene.canvas.GraphicsContext;

public class Balle extends Sprite {
    private static final int largeur = BreakOut.getScreenWidth();
    private static final int hauteur = BreakOut.getScreenHeight();
    private final int radius;
    private int vy;
    private int vx;
    private int speed;
    private int vitesse;
    private static boolean isStuck = true;
    private int vmin; // Vitesse minimale de la balle, la valeur 1 est arbitraire.
    private int vmax; // Vitesse maximale de la balle, la valeur 5 est arbitraire.

    /**
     * Constructeur de la classe Balle
     * 
     * @param speed la vitesse initiale de la balle
     */
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 16, 16, "");
        this.vx = speed;
        this.vy = speed;
        this.speed = speed;
        this.vmin = speed;
        this.vmax = (int) (1.5 * speed);
        this.radius = this.width / 2; // Initialisation du rayon de la balle
    }

    /**
     * @return La vitesse verticale actuelle (vy).
     */
    public int getVy() {
        return this.vy;
    }

    /**
     * @return La vitesse horizontale actuelle (vx).
     */
    public int getVx() {
        return this.vx;
    }

    /**
     * Définit la vitesse verticale de la balle.
     * 
     * @param vy La vitesse verticale à définir.
     */
    public void setVy(int vy) {
        this.vy = vy;
    }

    /**
     * Définit la vitesse horizontale de la balle.
     * 
     * @param vx La vitesse horizontale à définir.
     */
    public void setVx(int vx) {
        this.vx = vx;
    }

    /**
     * @return Le rayon de la balle.
     */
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

    public int[] checkCollisionWithRaquetteExemple(Plateforme plateforme) {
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

        if (toucheDroite && toucheGauche && toucheDessus && toucheDessous) {
            // Si la balle touche la raquette, calculer le point de contact
            int contactX = Math.min(Math.max(this.posX, raquettePosX), raquettePosX + raquetteWidth);
            int contactY = raquettePosY; // Le point de contact est à la position Y de la raquette

            return new int[] { contactX, contactY }; // Retourne les coordonnées du point de contact
        }

        return null; // Pas de collision
    }

    /**
     * Vérifie la collision avec un sprite (comme une brique)
     * 
     * @param sprite le sprite à vérifier
     * @return true si collision détectée, sinon false
     */
    public boolean isCollideWithSprite(Sprite sprite) {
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
                if (b) {
                    this.vy = -this.vy;
                }
            }
        }
    }

    /**
     * Vérifie la collision avec les murs horizontaux (gauche et droite)
     * 
     * @param largeur largeur de l'écran de jeu
     * @return true si collision avec les murs latéraux détectée, sinon false
     *         Change la trajectoire de la balle en fonction de l'endroit où elle
     *         touche la plateforme.
     * @param plateforme La plateforme avec laquelle la balle entre en collision.
     */
    public void changeTrajectory(Plateforme plateforme) {
        int raquettePosX = plateforme.getPosX();
        int raquetteWidth = plateforme.getWidth();
        int sectionWidth = raquetteWidth / 8;

        if (this.posX < raquettePosX + sectionWidth) {
            // 0 - width/8: Déviation à gauche
            this.vx = -Math.abs(this.vx); // Fait rebondir vers la gauche
            this.vy = -Math.abs(this.vy); // Change aussi la direction verticale
        } else if (this.posX < raquettePosX + 3 * sectionWidth) {
            // width/8 - width/4: Déviation à gauche modérée
            this.vx = (int) (-Math.abs(this.vx) * 0.75); // Déviation légère vers la gauche
            this.vy = -Math.abs(this.vy); // Change aussi la direction verticale
        } else if (this.posX < raquettePosX + 5 * sectionWidth) {
            // width/4 - width/2: Direction verticale
            this.vy = -Math.abs(this.vy); // Reste vertical
        } else if (this.posX < raquettePosX + 7 * sectionWidth) {
            // width/2 - 3width/4: Déviation à droite modérée
            this.vx = (int) (Math.abs(this.vx) * 0.75); // Déviation légère vers la droite
            this.vy = -Math.abs(this.vy); // Change aussi la direction verticale
        } else {
            // 3width/4 - width: Déviation à droite
            this.vx = Math.abs(this.vx); // Fait rebondir vers la droite
            this.vy = -Math.abs(this.vy); // Change aussi la direction verticale
        }
    }

    /**
     * Change la trajectoire de la balle en fonction de la section touchée sur la
     * plateforme.
     * 
     * @param section Le numéro de la section touchée (1 à 8).
     */
    public void changeTrajectory(int section) {
        switch (section) {
            case 1:
                this.vx = -Math.abs(this.vmin * 2); // Déviation forte à gauche
                break;
            case 2:
                this.vx = -Math.abs((int) (this.vmin * 1.5)); // Déviation modérée à gauche
                break;
            case 3:
                this.vy = -Math.abs(this.vmin); // Déviation légère
                break;
            case 4:
                this.vy = -Math.abs((int) (this.vmin * 1.2)); // Déviation modérée
                break;
            case 5:
                this.vy = -Math.abs((int) (this.vmin * 1.2)); // Déviation modérée
                break;
            case 6:
                this.vy = -Math.abs(this.vmin); // Déviation légère
                break;
            case 7:
                this.vx = Math.abs((int) (this.vmin * 1.5)); // Déviation modérée à droite
                break;
            case 8:
                this.vx = Math.abs(this.vmin * 2); // Déviation forte à droite
                break;
            default:
                break;
        }
        ;
        if (this.vy == 0) {
            this.vy = -this.vmin;
        }
    }

    /*
     * Méthode pour vérifier la collision avec les murs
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
        // Si la balle est au-dessus du plafond (50 pour qu'elle ne rentre pas
        // dans la scorebar)
        return this.posY - this.radius * 2 <= 50;
    }

    /**
     * Vérifie si la balle est tombée au sol (sous la plateforme)
     * 
     * @param plateforme la plateforme du jeu
     * @return true si la balle est sous la plateforme, sinon false
     */
    public boolean checkCollisionWithGround(Plateforme plateforme) {
        // Vérifie si la balle touche le sol
        // Si la balle est en dessous de la plateforme
        return this.posY > plateforme.getPosY();
    }

    /**
     * Inverse la direction horizontale de la balle.
     */
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed;
        }
        this.vx = -vx;
    }

    /**
     * Annule le mouvement horizontal de la balle.
     */
    public void reboundMilieu() {
        this.vx = 0;
    }

    /**
     * Inverse la direction horizontale vers la gauche.
     */
    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx);
        }
    }

    /**
     * Inverse la direction horizontale vers la droite.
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
     */
    public void reboundVertical() {
        this.vy = -vy;
    }

    /**
     * Met à jour la position de la balle en fonction de sa vitesse
     * 
     * @param plateforme la plateforme à laquelle la balle est liée (si elle est
     *                   bloquée)
     */
    public void updatePosition(Plateforme plateforme) {
        if (!isStuck) {
            this.posX += vx;
            this.posY += vy;
        } else {
            this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
            this.posY = plateforme.getPosY() - this.radius - 2;
        }
    }

    /**
     * Libère la balle de sa position bloquée.
     */
    public static void release() {
        isStuck = false;
    }

    /**
     * Définit si la balle est bloquée ou non.
     * 
     * @param estBloque true si la balle doit être bloquée, sinon false.
     */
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
        this.posX = plateforme.getPosX() + (plateforme.getWidth() / 2);
        this.posY = plateforme.getPosY() - this.radius - 2;
        this.vx = Math.abs(vx);
        this.vy = Math.abs(vy);
    }

    /**
     * Dessine la balle sur le contexte graphique
     * 
     * @param gc le contexte graphique pour dessiner la balle
     */
    public void draw(GraphicsContext gc) {
        gc.fillOval(posX, posY, radius, radius);
    }

    /**
     * Arrête le mouvement de la balle.
     */
    public void pause() {
        this.vy = 0;
        this.vx = 0;
    }

    /**
     * Reprend le mouvement de la balle avec sa vitesse initiale.
     */
    public void resume() {
        this.vy = this.speed;
        this.vx = this.speed;
    }

    /**
     * Ajuste la vitesse horizontale (vx) et verticale (vy) de la balle pour
     * qu'elles
     * restent dans les limites définies par vmin et vmax.
     * 
     * Si la vitesse horizontale ou verticale est inférieure à vmin, elle est
     * augmentée
     * jusqu'à atteindre cette valeur. De même, si elle dépasse vmax, elle est
     * réduite
     * pour rester dans la limite.
     * 
     * La méthode conserve la direction initiale de la vitesse (positive ou
     * négative)
     * après ajustement.
     */
    public void adjustSpeed() {
        // Ajuster vx pour qu'il reste dans les limites de vitesse
        if (Math.abs(vx) < vmin) {
            vx = vmin * (vx < 0 ? -1 : 1); // Assure que vx respecte vmin en gardant le signe
        } else if (Math.abs(vx) > vmax) {
            vx = vmax * (vx < 0 ? -1 : 1); // Assure que vx respecte vmax en gardant le signe
        }

        // Ajuster vy pour qu'il reste dans les limites de vitesse
        if (Math.abs(vy) < vmin) {
            vy = vmin * (vy < 0 ? -1 : 1); // Assure que vy respecte vmin en gardant le signe
        } else if (Math.abs(vy) > vmax) {
            vy = vmax * (vy < 0 ? -1 : 1); // Assure que vy respecte vmax en gardant le signe
        }
    }

    /**
     * Augmente la vitesse de la balle d'une unité, jusqu'à la valeur maximale
     * définie (vmax).
     * Cette méthode est appelée lors d'une collision avec une brique, augmentant
     * ainsi la difficulté
     * en augmentant la vitesse de la balle à chaque collision.
     * 
     * La vitesse est ajustée dans les limites définies pour éviter que la balle
     * devienne trop rapide.
     */
    public void increaseSpeed() {
        int newSpeed = Math.min(Math.abs(vx) + 1, vmax);
        this.vx = (vx < 0) ? -newSpeed : newSpeed;
        this.vy = (vy < 0) ? -newSpeed : newSpeed;
    }

    /**
     * Diminue la vitesse de la balle d'une unité, jusqu'à la valeur minimale
     * définie (vmin).
     * Cette méthode est appelée lors d'une collision avec un mur ou le plafond,
     * permettant de
     * réduire légèrement la vitesse de la balle dans ces cas.
     * 
     * La vitesse est ajustée dans les limites définies pour éviter que la balle ne
     * devienne trop lente.
     */
    public void decreaseSpeed() {
        int newSpeed = Math.max(Math.abs(vx) - 1, vmin);
        this.vx = (vx < 0) ? -newSpeed : newSpeed;
        this.vy = (vy < 0) ? -newSpeed : newSpeed;
    }

    /**
     * @return int return the speed
     */
    public void deviate(double collisionPoint, double platformWidth) {
        double sectionWidth = platformWidth / 8;
        if (this.vx == 0) {
            this.vx = (this.vx < 0) ? -this.vmin : this.vmin;
        }
        if (collisionPoint < sectionWidth) {
            this.vx = (int) (-Math.abs(vx) * 1.8);
        } else if (collisionPoint < sectionWidth * 2) {
            this.vx = (int) (-Math.abs(vx) * 1.2);
        } else if (collisionPoint < sectionWidth * 3) {
            this.vx = -Math.abs(vx);
        } else if (collisionPoint < sectionWidth * 5) {
            this.vx = 0;
        } else if (collisionPoint < sectionWidth * 6) {
            this.vx = Math.abs(vx);
        } else if (collisionPoint < sectionWidth * 7) {
            this.vx = (int) (Math.abs(vx) * 1.2);
        } else {
            this.vx = (int) (Math.abs(vx) * 1.8);
        }
    }

    /**
     * @return La vitesse actuelle de la balle.
     */
    public int getSpeed() {
        return speed;
    }

    /**
     * @param speed the speed to set
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /**
     * @return int return the vmin
     */
    /**
     * Ajuste la vitesse de la balle pour rester entre les limites définies de
     * {@code vmin} et {@code vmax}.
     * <p>
     * La vitesse est calculée comme la norme de ses composantes {@code vx} et
     * {@code vy}.
     * Si la vitesse de la balle est inférieure à {@code vmin}, elle est légèrement
     * augmentée
     * en ajustant les composantes {@code vx} et {@code vy}. Si elle dépasse
     * {@code vmax},
     * les composantes de vitesse sont réduites pour limiter la vitesse maximale.
     * </p>
     */
    public void limitSpeed() {
        int ballSpeed = (int) Math.sqrt(vy * vy + vx * vx);
        if (ballSpeed < vmin) {
            double scale = (double) vmin / ballSpeed;
            this.vx *= scale;
            this.vy *= scale;
        } else if (ballSpeed > vmax) {
            double scale = (double) vmax / ballSpeed;
            this.vx *= scale;
            this.vy *= scale;
        }
    }

    /**
     * @return La vitesse minimale (vmin).
     */
    public int getVmin() {
        return vmin;
    }

    /**
     * @param vmin the vmin to set
     */
    public void setVmin(int vmin) {
        this.vmin = vmin;
    }

    /**
     * @return int return the vmax
     */
    public int getVmax() {
        return vmax;
    }

    /**
     * @param vmax the vmax to set
     */
    public void setVmax(int vmax) {
        this.vmax = vmax;
    }

    /**
     * Réinitialise la vitesse de la balle avec sa vitesse initiale.
     */
    public void resetSpeed() {
        this.vx = (vx < 0) ? -this.speed : this.speed;
        this.vy = (vy < 0) ? -this.speed : this.speed;
    }

    public void setPosition(int i, int j) {
        setPosX(i);
        setPosY(j);
    }

    /**
     * Ajuste la vitesse verticale (`vy`) de la balle pour garantir qu'elle reste
     * au-dessus d'un seuil minimum. Si `vy` est actuellement égal à 0, il sera
     * réinitialisé à la valeur définie par `vmin` pour maintenir le mouvement.
     *
     * Cette méthode permet d'éviter que la balle s'arrête complètement dans le
     * sens vertical, en assurant qu'elle conserve toujours une vitesse minimale.
     *
     * Conditions préalables :
     * - vmin doit être défini et représenter une vitesse minimale positive et non
     * nulle.
     *
     * Effets :
     * - vy sera égal à `vmin` s'il était auparavant nul.
     */
    public void adjustVy() {
        if (this.vy == 0) {
            this.vy = this.vmin;
        }
    }

}
