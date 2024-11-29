package org.openjfx.IA;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Sprite;

/**
 * La classe {@code IAPlateforme} représente une plateforme contrôlée par une
 * intelligence artificielle (IA)
 * qui suit la position d'une balle. Elle utilise un réseau neuronal pour
 * adapter ses mouvements et décider
 * de sa trajectoire en fonction de la position de la balle.
 * <p>
 * La classe permet le déplacement de la plateforme en fonction de la position
 * de la balle en utilisant
 * des méthodes pour ajuster sa position sur les axes X et Y. Le niveau de
 * difficulté peut être spécifié,
 * bien que ce dernier ne soit pas encore utilisé dans cette version.
 * </p>
 * 
 * @author Ibrir Mohamed
 */

public class IAPlateforme extends Sprite {

    private static final int screenWidth = BreakOut.getScreenWidth();
    private static final int screenHeight = BreakOut.getScreenHeight();

    private ReseauNeuronal reseau;

    /**
     * Initialise une nouvelle instance d'{@code IAPlateforme} avec le nom de
     * l'image et le niveau de difficulté.
     *
     * @param ImageName  le nom de l'image de la plateforme
     * @param difficulty le niveau de difficulté (1 à 3)
     */

    public IAPlateforme(int width, int height, String ImageName) { // la difficulté n'est pas encore utilisé
        super(screenWidth / 2, screenHeight / 2, width, height, ImageName);
        reseau = new ReseauNeuronal(3); // Réseau avec 3 neurones

    }
    private void moveLeft(int vitesse){
        this.setPosX(this.posX - vitesse);
    }
    private void moveRight(int vitesse){
        this.setPosX(this.posX + vitesse);
    }

    /**
     * Effectue le déplacement de la plateforme en fonction de la position de la
     * balle.
     *
     * @param balle la balle dont la position est utilisée pour guider la plateforme
     */

    public void moveAI(Balle balle) {
        // Appel des méthodes de mouvement
        if (this.posY < balle.getPosY()) {
            moveIAX(balle);
        } else {
            moveIAY(balle);
        }
    }

    /**
     * Déplace la plateforme IA sur l'axe X en fonction de la position de la balle
     * et des décisions
     * prises par le réseau neuronal. Utilise un système de récompenses pour ajuster
     * le poids des neurones
     * en fonction de la distance à la balle.
     *
     * @param balle la balle dont la position est utilisée pour guider la plateforme
     */
    private void moveIAX(Balle balle) {
        double[] entrées = {
                balle.getPosX() - this.posX, // Distance en X
                balle.getPosY() - this.posY, // Distance en Y
                Math.random() // Bruit aléatoire
        };

        double decision = reseau.decider(entrées);

        double reward = 0;

        if (Math.abs((balle.getPosX() + this.width) / 2 - this.posX) > balle.getPosX()) {
            reward = 1; // Récompense positive
        } else if (Math.abs((balle.getPosX() + this.width) / 2 - this.posX) > balle.getPosX() + 30) {
            reward = 0.5; // Récompense positive
        } else {
            reward = -0.5; // Récompense négative
        }

        reward = Math.max(-1, Math.min(reward, 1));

        reseau.ajusterPoids(reward);

        int distance = Math.abs(balle.getPosX() - this.posX);
        int vitesse = Math.min(2, distance / 20); // Ajustement de la vitesse

        if (this.posY + this.getHeight() < balle.getPosY()) {
            if (decision > 0) {
                this.moveLeft(vitesse); // Se déplace à gauche
            } else {
                this.moveRight(vitesse); // Se déplace à droite
            }
        } else {
            if (decision > 0) {
                this.moveRight(vitesse); // Se déplace à droite
            } else {
                this.moveLeft(vitesse);// Se déplace à gauche
            }
        }

        
        if (this.posX < 0)
            this.setPosX(0);
        if (this.posX + this.width > screenWidth)
            this.setPosX(screenWidth - this.width);
    }

    /**
     * Déplace la plateforme IA sur l'axe Y en fonction de la position de la balle.
     * Ce déplacement est conçu pour éviter la balle si elle est directement
     * au-dessus de la plateforme
     * en se recentrant ou en s'éloignant latéralement.
     *
     * @param balle la balle dont la position est utilisée pour guider la plateforme
     */

     private void moveIAY(Balle balle) {
        int positionCentrale = screenWidth / 2 - this.width / 2; // Centre de l'écran
        int vitesseMax = 5; // Vitesse maximale pour éviter
        double seuilProximiteX = 40; // Seuil de proximité pour éviter en X
        double seuilProximiteY = 150; // Limite de proximité verticale pour éviter en Y
    
        // Si la balle est proche en X et au-dessus de la plateforme
        if (Math.abs(balle.getPosX() - this.posX) < seuilProximiteX && balle.getPosY() < this.posY && balle.getPosY() > this.posY - seuilProximiteY) {
            // Se déplace pour éviter la balle
            if (balle.getPosX() < this.posX ) {
                this.moveRight(vitesseMax); // Balle à gauche, déplacer à droite
            } else {
                this.moveLeft(vitesseMax); // Balle à droite, déplacer à gauche
            }
        } else {
            // Recentrer la plateforme si la balle n'est pas une menace immédiate
            if (this.posX < positionCentrale) {
                this.setPosX(this.posX + Math.min(vitesseMax, positionCentrale - this.posX));
            } else if (this.posX > positionCentrale) {
                this.setPosX(this.posX - Math.min(vitesseMax, - this.posX - positionCentrale));
            }
        }
    
       
        if (this.posX < 0) {
            this.setPosX(0);
        }
        if (this.posX + this.width > screenWidth) {
            this.setPosX(screenWidth - this.width);
        }
    }
    

    private final int aiDelay = 1;
    private int aiDelayCounter = aiDelay;

    /**
     * Contrôle le déplacement de la plateforme en mode "ordinateur" en fonction de
     * la position de la balle,
     * avec un délai de réaction défini. Ce mode permet à la plateforme de se
     * rapprocher de la balle
     * lorsqu'elle est au-dessus et de s'éloigner lorsqu'elle est en dessous.
     *
     * @param balle la balle dont la position est utilisée pour ajuster la position
     *              de la plateforme
     */

    public void moveCP(Balle balle) {
        // Temps de réaction
        if (aiDelayCounter > 0) {
            aiDelayCounter--;
            return;
        }

        // Reset de aiDelayCounter
        aiDelayCounter = aiDelay;

        // Calcul de balle.posX en fonction de l'IA
        int cibleX = balle.getPosX() - this.width / 2;
        int cibleY = balle.getPosY() - this.width / 2;

        // La plateforme se rapproche de la balle si elle est dessus
        if (cibleX < this.posX && cibleY > this.posY) {
            this.moveLeft(1); // Bouge à gauche
        } else if (cibleX > this.posX && cibleY > this.posY) {
            this.moveRight(1); // Bouge à droite
        }

        // La plateforme s'éloigne de la balle si elle est dessous
        if (cibleX < this.posX && cibleY < this.posY) {
            this.moveRight(2); // Bouge à droite
        } else if (cibleX > this.posX && cibleY < this.posY) {
            this.moveLeft(2); // Bouge à gauche
        }

        // Ne dépasse pas les côtés
        if (this.posX < 0) {
            this.setPosX(0);
        } else if (this.posX + this.width > screenWidth) {
            this.setPosX(screenWidth - this.width);
        }
    }

}