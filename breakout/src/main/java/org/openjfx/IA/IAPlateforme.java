package org.openjfx.IA;

import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;

public class IAPlateforme extends Plateforme {

    private static final int width = 1024;
    private static final int height = 768;
    private int difficulty;

    private RéseauNeuronal réseau;

    public IAPlateforme(String ImageName, int difficulty) {
        super(width / 2, height / 2, ImageName);
        if (difficulty < 1) {
            this.difficulty = 1;
        } else if (difficulty > 3) {
            this.difficulty = 3;
        } else {
            this.difficulty = difficulty; // C'est ici qu'il faut assigner la valeur correctement
        }
        réseau = new RéseauNeuronal(3); // Réseau avec 3 neurones
    }

    public void moveAI(Balle balle) {

        double[] entrées = {
                balle.getPosX() - this.posX, // Distance en X
                balle.getPosY() - this.posY , // Distance en Y
                Math.random() // Bruit aléatoire pour varier le comportement
        };

        double décision = réseau.décider(entrées);

        if (Math.abs(balle.getPosX() - this.posX) < 20) {
            réseau.ajusterPoids(1); // Récompense positive
        }
        if (Math.abs(balle.getPosX() - this.posX) < 30) {
            réseau.ajusterPoids(0.5); // Récompense positive
        } else {
            réseau.ajusterPoids(-0.5); // Récompense négative
        }

        // Utilisation de la sortie du réseau pour décider du mouvement
        if (décision > 0) {
            this.posX -= 2; // Se déplace à gauche
        } else {
            this.posX += 2; // Se déplace à droite
        }

        // Garder la plateforme dans les limites
        if (this.posX < 0)
            this.posX = 0;
        if (this.posX + getPWidth() > width)
            this.posX = width - getPWidth();
    }

    private final int aiDelay = 1;
    private int aiDelayCounter = aiDelay;

    // Déplacement de l'IA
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