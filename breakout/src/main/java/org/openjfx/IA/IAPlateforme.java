package org.openjfx.IA;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.BallCollider;
import org.openjfx.Sprites.Balle;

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

public class IAPlateforme extends BallCollider{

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
    /*public void initHitboxes()){
        //Hitboxs de la Brique
        //réglages des dimensions
        lRWidth = this.width/10;
        lRHeight = this.height/6;
        int cWidth = lRWidth/2;
        int c = (this.posX + this.width) - cWidth;
        int d = (this.posY + this.height) - this.lRHeight;

        up = new Hitbox(this.posX, this.posY, this.width, this.height/2);
        down = new Hitbox(this.posX, this.posY + this.height/2, this.width, this.height/2);

        left = new Hitbox(this.posX, this.posY + this.lRHeight, this.lRWidth, this.height - 2*this.lRHeight);
        right = new Hitbox(this.posX + 9*this.lRWidth, this.posY + this.lRHeight, this.lRWidth, this.height - 2*this.lRHeight);

        c1 = new Hitbox(this.posX, this.posY, cWidth, this.lRHeight);
        c2 = new Hitbox(c, this.posY, cWidth, this.lRHeight);
        c3 = new Hitbox(this.posX, d, cWidth, this.lRHeight);
        c4 = new Hitbox(c, d, cWidth, this.lRHeight);
    }*/
    /**
     * Méthode permettant de déplacer la plateforme à gauche
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveLeft(int speed){
        this.setPosX(this.posX - speed);
    }
    /**
     * Méthode permettant de déplacer la plateforme à droite
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveRight(int speed){
        this.setPosX(this.posX + speed);
    }
    /**
     * Méthode pour empêcher la plateforme de dépasser les côtés
     */
    private void outOfBound(){
        if (this.posX < 0){
            this.setPosX(0);
        }
        if (this.posX + this.width > screenWidth){
            this.setPosX(screenWidth - this.width);
        }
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
        int vitesse = Math.min(3, distance / 20); // Ajustement de la vitesse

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
        outOfBound();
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
        int vitesseMax = 3; // Vitesse maximale pour éviter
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
                this.moveRight(Math.min(vitesseMax, positionCentrale - this.posX));
            } else if (this.posX > positionCentrale) {
                this.moveLeft(Math.min(vitesseMax, this.posX - positionCentrale));
            }
        }
        outOfBound();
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
     * @param speed la vitesse du déplacement de la plateforme
     */

    public void moveCP(Balle balle, int speed) {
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
            this.moveLeft(speed); // Bouge à gauche
        } else if (cibleX > this.posX && cibleY > this.posY) {
            this.moveRight(speed); // Bouge à droite
        }

        // La plateforme s'éloigne de la balle si elle est dessous
        if (cibleX < this.posX && cibleY < this.posY) {
            this.moveRight(speed + 1); // Bouge à droite
        } else if (cibleX > this.posX && cibleY < this.posY) {
            this.moveLeft(speed + 1); // Bouge à gauche
        }
        outOfBound();
    }

}