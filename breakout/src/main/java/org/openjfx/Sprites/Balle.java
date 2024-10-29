package org.openjfx.Sprites; // Déclaration du package contenant la classe

import org.openjfx.BreakOut; // Importation de la classe BreakOut
import javafx.scene.canvas.GraphicsContext; // Importation de GraphicsContext pour le dessin

public class Balle extends Sprite { // Déclaration de la classe Balle, qui hérite de Sprite
    private static final int largeur = BreakOut.getScreenWidth(); // Largeur de l'écran du jeu
    private static final int hauteur = BreakOut.getScreenHeight(); // Hauteur de l'écran du jeu
    private final int radius; // Rayon de la balle
    private int vy; // Vitesse verticale de la balle
    private int vx; // Vitesse horizontale de la balle
    private int speed;
    private int vmin; // Vitesse minimale de la balle, la valeur 1 est arbitraire.
    private int vmax; // Vitesse maximale de la balle, la valeur 5 est arbitraire.

    // Constructeur de la classe Balle
    public Balle(int speed) {
        super((largeur / 2), (hauteur / 2), 20, 20, ""); // Appel du constructeur de la classe parente (Sprite) pour
                                                         // initialiser la position et la taille de la balle
        this.vx = speed; // Initialisation de la vitesse horizontale
        this.vy = speed; // Initialisation de la vitesse verticale
        this.speed = speed;
        this.vmin = speed;
        this.vmax=(int) (1.5*speed);
        this.radius = this.width / 2; // Initialisation du rayon de la balle
    }

    // Méthode pour vérifier la collision avec la raquette
    public boolean checkCollisionWithRaquette(Plateforme plateform) {
        // Vérifie si la balle touche la raquette
        int raquettePosX = plateform.getPosX(); // Position horizontale de la raquette
        int raquettePosY = plateform.getPosY(); // Position verticale de la raquette
        int raquetteWidth = plateform.getWidth(); // Largeur de la raquette
        int raquetteHeight = plateform.getHeight(); // Hauteur de la raquette

        boolean toucheDroite = this.posX + radius >= raquettePosX; // Vérifie si la balle est à droite de la raquette
        boolean toucheGauche = this.posX - radius <= raquettePosX + raquetteWidth; // Vérifie si la balle est à gauche
                                                                                   // de la raquette
        boolean toucheDessus = this.posY + radius >= raquettePosY; // Vérifie si la balle est au-dessus de la raquette
        boolean toucheDessous = this.posY - radius <= raquettePosY + raquetteHeight; // Vérifie si la balle est
                                                                                     // en-dessous de la raquette

        return toucheDroite && toucheGauche && toucheDessus && toucheDessous; // Retourne vrai si toutes les conditions
                                                                              // de collision sont remplies
    }

    // Méthode pour vérifier la collision avec une brique
    public boolean isCollideWithBrick(Brick brique) {
        return this.posX + radius / 2 > brique.getPosX()
                && this.posX - radius / 2 < brique.getPosX() + brique.getWidth() &&
                this.posY + radius / 2 > brique.getPosY()
                && this.posY - radius / 2 < brique.getPosY() + brique.getHeight();
    }

    /**
     * Méthode qui modifie la trajectoire de la balle selon l'endroit d'impact et la trajectoire initiale;
     */
    public void changeTrajectory(Brick brique) {
        // Calculer les points de contact
        int ballCenterX = this.posX + radius / 2;
        int ballCenterY = this.posY + radius / 2;

        // Calculer les bords de la brique
        int briqueGauche = brique.getPosX();
        int briqueDroite = brique.getPosX() + brique.getWidth();
        int briqueHaut = brique.getPosY();
        int briqueBas = brique.getPosY() + brique.getHeight();

        // Calculer les distances entre le centre de la balle et les bords de la brique
        double distanceGauche = Math.abs(ballCenterX - briqueGauche);
        double distanceDroite = Math.abs(ballCenterX - briqueDroite);
        double distanceHaut = Math.abs(ballCenterY - briqueHaut);
        double distanceBas = Math.abs(ballCenterY - briqueBas);

        // Trouver la plus petite distance pour déterminer le côté de collision
        double minDistance = Math.min(Math.min(distanceGauche, distanceDroite),
                Math.min(distanceHaut, distanceBas));

        // Changer la trajectoire en fonction du côté de collision
        if (minDistance == distanceGauche || minDistance == distanceDroite) {
            // Collision sur les côtés - inverser la vitesse horizontale
            this.vx = -this.vx;
        } else if (minDistance == distanceHaut || minDistance == distanceBas) {
            // Collision sur le haut/bas - inverser la vitesse verticale
            this.vy = -this.vy;
        }

        // Gestion des coins
        if (distanceGauche < radius && distanceHaut < radius) {
            // TODO: Coin supérieur gauche
            if (this.vy > 0) {
                if (this.vx < 0) {
                    this.vy = -Math.abs(this.vy);
                    System.out.println("BLEU");
                }
                this.vx = -Math.abs(this.vx);
                System.out.println("Collision gaucheSup vers les cotés");
            } else {
                this.vx = -Math.abs(this.vx);
                System.out.println("Collision droiteSup vers haut");
            }

        } else if (distanceDroite < radius && distanceHaut < radius) {
            // TODO: Coin supérieur droit
            if (this.vx < 0) {
                this.vx = Math.abs(this.vx);
                if (this.vy < 0) {
                    this.vy = Math.abs(this.vy);
                    System.out.println("ROUGE");
                }
                System.out.println("Collision droiteSup vers les cotés");
            } else {
                this.vy = -Math.abs(this.vy);
                System.out.println("Collision droiteSup vers haut");
            }

        } else if (distanceGauche < radius && distanceBas < radius) {
            // TODO: Coin inférieur gauche
            if (this.vx < 0) {
                this.vy = -Math.abs(this.vy);
                System.out.println("GaucheInfUp");
            } else {
                this.vx = -Math.abs(this.vx);
                this.vy = Math.abs(this.vy);
                System.out.println("GaucheInfDown");
            }
            

        } else if (distanceDroite < radius && distanceBas < radius) {
            // TODO: Coin inférieur droit
            if (this.vx < 0) {
                this.vx = Math.abs(this.vx);
                if (this.vy > 0) {
                    this.vy = -Math.abs(this.vy);
                    System.out.println("TEST");
                }
                System.out.println("DroiteInfUp");
            } else {
                this.vy = -Math.abs(this.vy);
                System.out.println("DroiteInfDown");

            }

        }
    }

    /**
     * Change la trajectoire de la balle en fonction de l'endroit où elle touche la plateforme.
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
     * Change la trajectoire de la balle en fonction de la section touchée sur la plateforme.
     * @param section Le numéro de la section touchée (1 à 8).
     */
    public void changeTrajectory(int section) {
        switch (section) {
            case 1:
                this.vx*=2%-this.speed; // Section 1
                break;
            case 2:
                this.vx*=1%-this.speed; // Section 2
                break;
            case 3: 
                this.vy*=1%-this.speed;// Section 3
                break;
            case 4:
                this.vy*=2%-this.speed; // Section 4
                break;
            case 5:
                this.vy*=2%-this.speed; // Section 5
                break;
            case 6:
                this.vy*=1%-this.speed; // Section 6
                break;
            case 7:
                this.vx*=2%this.speed; // Section 7
                break;
            case 8:
                this.vx*=1%this.speed; // Section 8
                break;
            default:
                this.vx=this.vx%this.speed;
                this.vy=this.vy%this.speed;
                break;
        }
    }


    /* Méthode pour vérifier la collision avec les murs 
    */
    public boolean checkCollisionWithWallHori(int largeur) {
        // Vérifie si la balle touche les bords gauche ou droit de l'écran
        if (posX <= 0 || posX >= largeur - radius * 2){ // Si la balle est à gauche ou à droite de l'écran
            return true; // Retourne vrai si collision
        } 
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /* Méthode pour vérifier la collision avec le plafond */
    public boolean checkCollisionWithWallVerti() {
        // Vérifie si la balle touche le plafond
        if (this.posY - radius * 2 <= 0) // Si la balle est au-dessus du plafond
            return true; // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /* Méthode pour vérifier la collision avec le sol */
    public boolean checkCollisionWiththeground(Plateforme plateforme) {
        // Vérifie si la balle touche le sol
        if (this.posY > plateforme.getPosY()) // Si la balle est en dessous de la plateforme
            return true; // Retourne vrai si collision
        return false; // Retourne faux si aucune collision n'est détectée
    }

    /* Méthode pour vérifier la collision avec les murs */
    public void reboundHorizontal() {
        if (this.vx == 0) {
            this.vx = speed;
        }
        this.vx = -vx; // Inverse la vitesse horizontale de la balle
    }

    public void reboundMilieu() {
        this.vx = 0;
    }

    // Méthode pour inverser la direction horizontale de la balle (gauche)
    public void reboundHorizontalGauche() {
        if (this.vx == 0) {
            this.vx = -speed;
        } else {
            this.vx = -Math.abs(vx);
        } // Assure que la vitesse horizontale est positive (vers la gauche)
    }

    // Méthode pour inverser la direction horizontale de la balle (droite)
    public void reboundHorizontalDroite() {
        if (this.vx == 0) {
            this.vx = speed;
        } else {
            this.vx = Math.abs(vx);// Assure que la vitesse horizontale est négative (vers la droite)
        }
    }

    // Méthode pour inverser la direction verticale de la balle
    public void reboundVertical() {
        this.vy = -vy; // Inverse la vitesse verticale de la balle
    }

    // Méthode pour mettre à jour la position de la balle
    public void updatePosition() {
        // Met à jour la position de la balle en fonction de sa vitesse et du temps
        // écoulé
        this.posX += vx; // Mise à jour de la position horizontale
        this.posY += vy; // Mise à jour de la position verticale
    }

    // Méthodes d'accès pour récupérer la vitesse verticale
    public int getVy() {
        return this.vy; // Retourne la vitesse verticale
    }

    // Méthodes d'accès pour récupérer la vitesse horizontale
    public int getVx() {
        return this.vx; // Retourne la vitesse horizontale
    }

    // Méthode pour définir la vitesse verticale
    public void setVy(int vy) {
        this.vy = vy; // Définit la vitesse verticale
    }

    // Méthode pour définir la vitesse horizontale
    public void setVx(int vx) {
        this.vx = vx; // Définit la vitesse horizontale
    }

    // Méthode pour récupérer le rayon de la balle
    public int getRad() {
        return this.radius; // Retourne le rayon de la balle
    }

    // Méthode pour réinitialiser la position de la balle
    public void resetPosition() {
        this.posX = (largeur / 2); // Réinitialise la position horizontale au centre de l'écran
        this.posY = (hauteur / 2); // Réinitialise la position verticale au centre de l'écran
        this.vx = Math.abs(vx);
        this.vy = Math.abs(vy);
    }

    // Méthode pour dessiner la balle
    public void drawball(GraphicsContext gc) {
        gc.fillOval(posX, posY, radius, radius); // Dessine un ovale représentant la balle
    }

    public void deviate(double collisionPoint, double platformWidth) {
        // Diviser la plateforme en 8 sections
        double sectionWidth = platformWidth / 8;
        
        if(this.vx==0){
            if (this.vx<0){
                this.vx=-this.vmin;
            } else {
                this.vx=this.vmin;
            }
        }

        if (collisionPoint < sectionWidth) {
            // Section 1 : déviation forte à gauche
            this.vx = (int) (-Math.abs(vx) * 1.8); // Exemple : augmente l'angle
        } else if (collisionPoint < sectionWidth * 2) {
            // Section 2 : déviation modérée à gauche
            this.vx = (int) (-Math.abs(vx) * 1.2);
        } else if (collisionPoint < sectionWidth * 3) {
            // Section 3 : légère déviation à gauche
            this.vx = -Math.abs(vx);
        } else if (collisionPoint < sectionWidth * 5) {
            // Section 4 et 5 : déviation directe (milieu)
            this.vx*=0.5%this.vmin;
            // this.vy+=this.vmin%this.vmax;
        } else if (collisionPoint < sectionWidth * 6) {
            // Section 6 : légère déviation à droite
            this.vx = Math.abs(vx);
        } else if (collisionPoint < sectionWidth * 7) {
            // Section 7 : déviation modérée à droite
            this.vx = (int) (Math.abs(vx) * 1.2);
        } else {
            // Section 8 : déviation forte à droite
            this.vx = (int) (Math.abs(vx) * 1.8); // Exemple : augmente l'angle
        }
    }

    public int getSpeed() {
        return speed;
    }

        /**
     * Ajuste la vitesse de la balle pour rester entre les limites définies de {@code vmin} et {@code vmax}.
     * <p>
     * La vitesse est calculée comme la norme de ses composantes {@code vx} et {@code vy}.
     * Si la vitesse de la balle est inférieure à {@code vmin}, elle est légèrement augmentée
     * en ajustant les composantes {@code vx} et {@code vy}. Si elle dépasse {@code vmax},
     * les composantes de vitesse sont réduites pour limiter la vitesse maximale.
     * </p>
     */
    public void limitSpeed() {
        int ballSpeed = (int) Math.sqrt(vy * vy + vx * vx);
        if (ballSpeed < vmin) {
            vy += 1;
            vx += 1;
        } 
        if (ballSpeed > vmax) {
            vy -= 1;
            vx -= 1;
        }
    }


    public int getVmin() {
        return vmin;
    }

    public int getVmax() {
        return vmax;
    }

}
