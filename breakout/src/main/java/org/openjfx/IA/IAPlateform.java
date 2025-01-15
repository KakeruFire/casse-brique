package org.openjfx.IA;

import org.openjfx.Sprites.BallCollider;
import org.openjfx.Sprites.Ball;
import org.openjfx.gameHandler.BreakOut;

/**
 * La classe {@code IAPlateform} représente une plateforme contrôlée par une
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

public class IAPlateform extends BallCollider {

    private static final int screenWidth = BreakOut.getScreenWidth();
    private static final int screenHeight = BreakOut.getScreenHeight();

    private NeuronalNetwork network;

    /**
     * Initialise une nouvelle instance d'{@code IAPlateform} avec le nom de
     * l'image et le niveau de difficulté.
     *
     * @param ImageName  le nom de l'image de la plateforme
     * @param difficulty le niveau de difficulté (1 à 3)
     */

    public IAPlateform(int width, int height, String ImageName) { // la difficulté n'est pas encore utilisé
        super(screenWidth / 2, screenHeight / 2, width, height, ImageName);
        network = new NeuronalNetwork(3); // Réseau avec 3 neurones

    }

    /**
     * Méthode permettant de déplacer la plateforme à gauche
     * 
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveLeft(int speed) {
        this.setPosX(this.posX - speed);
    }

    /**
     * Méthode permettant de déplacer la plateforme à droite
     * 
     * @param speed un entier qui est la vitesse du déplacement
     */
    private void moveRight(int speed) {
        this.setPosX(this.posX + speed);
    }

    /**
     * Méthode pour empêcher la plateforme de dépasser les côtés
     */
    private void outOfBound() {
        if (this.posX < 0) {
            this.setPosX(0);
        }
        if (this.posX + this.width > screenWidth) {
            this.setPosX(screenWidth - this.width);
        }
    }

    /**
     * Effectue le déplacement de la plateforme en fonction de la position de la
     * balle.
     *
     * @param ball la balle dont la position est utilisée pour guider la plateforme
     */

    public void moveIA(Ball ball) {
        // Appel des méthodes de mouvement
        if (this.posY < ball.getPosY()) {
            moveIAX(ball);
        } else {
            moveIAY(ball);
        }
    }

    /**
     * Déplace la plateforme IA sur l'axe X en fonction de la position de la balle
     * et des décisions
     * prises par le réseau neuronal. Utilise un système de récompenses pour ajuster
     * le poids des neurones
     * en fonction de la distance à la balle.
     *
     * @param ball la balle dont la position est utilisée pour guider la plateforme
     */
    private void moveIAX(Ball ball) {
        double[] entrées = {
                ball.getPosX() - this.posX, // Distance en X
                ball.getPosY() - this.posY, // Distance en Y
                Math.random() // Bruit aléatoire
        };

        double decision = network.decide(entrées);

        double reward = 0;

        if (Math.abs((ball.getPosX() + this.width) / 2 - this.posX) > ball.getPosX()) {
            reward = 1; // Récompense positive
        } else if (Math.abs((ball.getPosX() + this.width) / 2 - this.posX) > ball.getPosX() + 30) {
            reward = 0.5; // Récompense positive
        } else {
            reward = -0.5; // Récompense négative
        }

        reward = Math.max(-1, Math.min(reward, 1));

        network.ajustWeight(reward);

        int distance = (int) Math.abs(ball.getPosX() - this.posX);
        int speed = (int) Math.min(2, distance / 20); // Ajustement de la vitesse

        if (decision > 0) {
            this.moveLeft(speed); // Se déplace à gauche
        } else {
            this.moveRight(speed); // Se déplace à droite
        }
        outOfBound();
    }

    /**
     * Déplace la plateforme IA sur l'axe Y en fonction de la position de la balle.
     * Ce déplacement est conçu pour éviter la balle si elle est directement
     * au-dessus de la plateforme
     * en se recentrant ou en s'éloignant latéralement.
     *
     * @param ball la balle dont la position est utilisée pour guider la plateforme
     */

    private void moveIAY(Ball ball) {
        int centralPosition = screenWidth / 2 - this.width / 2; // Centre de l'écran
        int maxSpeed = 3; // Vitesse maximale pour éviter
        double proximityThresholdX = 40; // Seuil de proximité pour éviter en X
        double proximityThresholdY = 150; // Limite de proximité verticale pour éviter en Y

        // Si la balle est proche en X et au-dessus de la plateforme
        if (Math.abs(ball.getPosX() - this.posX) < proximityThresholdX && ball.getPosY() < this.posY
                && ball.getPosY() > this.posY - proximityThresholdY) {
            // Se déplace pour éviter la balle
            if (ball.getPosX() < this.posX) {
                this.moveRight(maxSpeed); // Balle à gauche, déplacer à droite
            } else {
                this.moveLeft(maxSpeed); // Balle à droite, déplacer à gauche
            }
        } else {
            // Recentrer la plateforme si la balle n'est pas une menace immédiate
            if (this.posX < centralPosition) {
                this.moveRight((int) Math.min(maxSpeed, centralPosition - this.posX));
            } else if (this.posX >= centralPosition) {
                this.moveLeft( (int) Math.min(maxSpeed, this.posX - centralPosition));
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
     * @param ball la balle dont la position est utilisée pour ajuster la position
     *              de la plateforme
     * @param speed la vitesse du déplacement de la plateforme
     */

    public void moveCP(Ball ball, int speed) {
        // Temps de réaction
        if (aiDelayCounter > 0) {
            aiDelayCounter--;
            return;
        }

        // Reset de aiDelayCounter
        aiDelayCounter = aiDelay;

        // Calcul de balle.posX en fonction de l'IA
        int targetX = (int) ball.getPosX() - this.width / 2;
        int targetY = (int) ball.getPosY() - this.width / 2;

        // La plateforme se rapproche de la balle si elle est dessus
        if (targetX < this.posX && targetY > this.posY) {
            this.moveLeft(speed); // Bouge à gauche
        } else if (targetX > this.posX && targetY > this.posY) {
            this.moveRight(speed); // Bouge à droite
        }

        // La plateforme s'éloigne de la balle si elle est dessous
        if (targetX < this.posX && targetY < this.posY) {
            this.moveRight(speed + 1); // Bouge à droite
        } else if (targetX > this.posX && targetY < this.posY) {
            this.moveLeft(speed + 1); // Bouge à gauche
        }
        outOfBound();
    }

}