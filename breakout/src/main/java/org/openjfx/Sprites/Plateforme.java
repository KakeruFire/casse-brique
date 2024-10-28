package org.openjfx.Sprites;

public class Plateforme extends Sprite {

    private static final int Pwidth = 100;
    private static final int Pheight = 10;

    public Plateforme(int posX, int posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    public static int getPWidth() {
        return Pwidth;
    }

    public static int getPHeight() {
        return Pheight;
    }

    // Vérifie si la balle est sortie du jeu (descend sous la raquette)
    public boolean endgame(Balle balle) {
        return balle.getPosY() + balle.getRad() >= posY + height / 2;
    }

    // Gère la collision avec la plateforme
    public boolean checkCollision(Balle balle) {
        int balleGauche = balle.getPosX() - balle.getRad();
        int balleDroite = balle.getPosX() + balle.getRad();
        int balleHaut = balle.getPosY() - balle.getRad();
        int balleBas = balle.getPosY() + balle.getRad();
    
        // Vérifie si la balle touche la plateforme
        boolean collisionHorizontale = balleDroite >= posX && balleGauche <= posX + width;
        boolean collisionVerticale = balleBas >= posY && balleHaut <= posY + height;
    
        if (collisionHorizontale && collisionVerticale) {
            // Si la balle vient du haut, on inverse la vitesse verticale
            if (balle.getPosY() + balle.getRad() < posY) {
                balle.reboundVertical(); // Utilise la méthode existante de la classe Balle
                // Change la trajectoire de la balle en fonction de l'endroit où elle touche la plateforme
                balle.changeTrajectory(this);
            }
    
            // Calcule le point de collision sur la plateforme
            double collisionPoint = balle.getPosX() - this.posX; // Position relative
            // Appelle la méthode de déviation
            balle.deviate(collisionPoint, this.width);
            while(!(balle.getVmin()<Math.sqrt(balle.getVy()*balle.getVy() + balle.getVx()*balle.getVx())&&Math.sqrt(balle.getVy()*balle.getVy() + balle.getVx()*balle.getVx())<balle.getVmax())){
                balle.limitSpeed(); // Tant que la vitesse de la balle n'est pas comprise entre vmin et vmax, on l'adapte.
            }

            
            
            return true;
        }
    
        return false;
    }
    
     /**
     * Détermine la section de la plateforme touchée par la balle.
     * 
     * @param balle La balle à vérifier.
     * @return Le numéro de la section touchée (1 à 8).
     */
    public int getSectionTouched(Balle balle) {
        double sectionWidth = this.width / 8;

        for (int i = 0; i < 8; i++) {
            double sectionStart = this.posX + i * sectionWidth;
            double sectionEnd = sectionStart + sectionWidth;
            if (balle.getPosX() >= sectionStart && balle.getPosX() < sectionEnd) {
                return i + 1; // Sections numérotées de 1 à 8
            }
        }
        return 0; // Pas de section touchée
    }

}
