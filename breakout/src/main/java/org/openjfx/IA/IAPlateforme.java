package org.openjfx.IA;

import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;

public class IAPlateforme extends Plateforme {

    private static final int width = 1024;
    private static final int height = 768;
    private int difficulty;

    private ReseauNeuronal reseau;

    public IAPlateforme(String ImageName, int difficulty) { // la difficulté n'est pas encore utilisé
        super(width / 2, height / 2, ImageName);
        if (difficulty < 1) {
            this.difficulty = 1;
        } else if (difficulty > 3) {
            this.difficulty = 3;
        } else {
            this.difficulty = difficulty; // C'est ici qu'il faut assigner la valeur correctement
        }
        reseau = new ReseauNeuronal(3); // Réseau avec 3 neurones
    }

    public void moveAI(Balle balle) {
        double[] entrées = {
                balle.getPosX() - this.posX, // Distance en X
                balle.getPosY() - this.posY, // Distance en Y
                Math.random() // Bruit aléatoire
        };

        double décision = reseau.decider(entrées);
        System.out.println("Décision : " + décision); // Log pour observer la décision

        double reward;
        if (this.posY < balle.getPosY()) {
            if (Math.abs((balle.getPosX()+ getWidth())/2 - this.posX) > balle.getPosX()) {
                reward = 1; // Récompense positive
            } else if (Math.abs((balle.getPosX()+ getWidth())/2 - this.posX) > balle.getPosX() + 30) {
                reward = 0.5; // Récompense neutre
            } else {
                reward = -0.5; // Récompense négative
            }
        } else {
            reward = -0.5; // Récompense négative
        }

        reward = Math.max(-1, Math.min(reward, 1.5));

        reseau.ajusterPoids(reward);

        double distance = Math.abs(balle.getPosX() - this.posX);
        double vitesse = Math.min(2, distance / 20); // Ajustement de la vitesse

        if (this.posY + this.getHeight() < balle.getPosY()) {
            if (décision > 0) {
                this.posX -= vitesse; // Se déplace à gauche
            } else {
                this.posX += vitesse; // Se déplace à droite
            }
        } else if (this.posX <= balle.getPosX() && this.posX + this.getWidth() >= balle.getPosX()) {
            if (balle.getPosX() < 0) {
                this.posX += vitesse; // Se déplace à droite
            } else{
                this.posX -= vitesse; // Se déplace à gauche
            }
        } else {
            this.posX += 0;
        }

        // Garder la plateforme dans les limites
        if (this.posX < 0)
            this.posX = 0;
        if (this.posX + getPWidth() > width)
            this.posX = width - getPWidth();
    }

    private final int aiDelay = 1;
    private int aiDelayCounter = aiDelay;

    // Déplacement de l'ordinateur en fonction de la balle
    public void moveCP(Balle balle) {
        // Temps de réaction
        if (aiDelayCounter > 0) {
            aiDelayCounter--;
            return;
        }

        // Reset de aiDelayCounter
        aiDelayCounter = aiDelay;

        // Calcul de balle.posX en fonction de l'IA
        int cibleX = balle.getPosX() - getPWidth() / 2;
        int cibleY = balle.getPosY() - getPHeight() / 2;

        // La plateforme se rapproche de la balle si elle est dessus
        if (cibleX < this.posX && cibleY > this.posY) {
            this.posX -= 1; // Bouge à gauche
        } else if (cibleX > this.posX && cibleY > this.posY) {
            this.posX += 1; // Bouge à droite
        }

        // La plateforme s'éloigne de la balle si elle est dessous
        if (cibleX < this.posX && cibleY < this.posY) {
            this.posX += 2; // Bouge à droite
        } else if (cibleX > this.posX && cibleY < this.posY) {
            this.posX -= 2; // Bouge à gauche
        }

        // Ne dépasse pas les côtés
        if (this.posX < 0) {
            this.posX = 0;
        } else if (this.posX + getPWidth() > width) {
            this.posX = width - getPWidth();
        }
    }

}