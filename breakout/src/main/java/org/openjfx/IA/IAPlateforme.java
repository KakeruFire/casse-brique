package org.openjfx.IA;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.Plateforme;

public class IAPlateforme extends Plateforme{

    private static final int width = 1024;
    private static final int height = 768;
    /*private final int aiDelay = 1;
    private int aiDelayCounter = aiDelay;    
    
    public IAPlateforme(String ImageName){
        super(width/2, height/2 , ImageName);
        
    }

    //Déplacement de l'IA
    public void moveAI(Balle balle) {
        //Temps de react
        if (aiDelayCounter > 0) {
            aiDelayCounter--;
            return;
        }
        
        //reset de aiDelayCounter
        aiDelayCounter = aiDelay;

        //Calcul de  balle.posX en fonction de l'IA
        int cibleX = balle.getPosX() - getPWidth()/2;
        int cibleY = balle.getPosY() - getPHeight()/2;

        //La plateforme se rapproche de la balle si elle est dessus
        if (cibleX < this.posX && cibleY > this.posY ) {
            this.posX -= 2; //Bouge a gauche
        } else if (cibleX > this.posX && cibleY > this.posY) {
            this.posX += 2; // Bouge a droite
        }

        //La plateforme s'éloigne de la balle si elle est dessus
        if(cibleX < this.posX && cibleY < this.posY ){
            this.posX += 2; // Bouge a droite
        }else if(cibleX > this.posX && cibleY < this.posY){
            this.posX -= 2; //Bouge a gauche
        }

        //Dépasse pas les cotés
        if (this.posX < 0) {
            this.posX = 0;
        } else if (this.posX + getPWidth() > width) {
            this.posX = width - getPWidth();
        }
    }*/

    private RéseauNeuronal réseau;

    public IAPlateforme(String ImageName) {
        super(width / 2, height / 2, ImageName);
        réseau = new RéseauNeuronal(3); // Réseau avec 3 neurones
    }

    public void moveAI(Balle balle) {
        double[] entrées = {
            balle.getPosX() - this.posX,     // Distance en X
            balle.getPosY() - this.posY,     // Distance en Y
            Math.random()                    // Bruit aléatoire pour varier le comportement
        };

        double décision = réseau.décider(entrées);

        // Utilisation de la sortie du réseau pour décider du mouvement
        if (décision > 0) {
            this.posX -= 2;
        } else {
            this.posX += 2;
        }

        // Ajustement du réseau en fonction de la distance de la balle
        if (Math.abs(balle.getPosX() - this.posX) < 30) {
            réseau.ajusterPoids(1);  // Récompense positive
        } else {
            réseau.ajusterPoids(-1); // Récompense négative
        }

        // Garde la plateforme dans les limites
        if (this.posX < 0) this.posX = 0;
        if (this.posX + getPWidth() > width) this.posX = width - getPWidth();
    } 

}