package org.openjfx.Sprites;
/**
 * La classe PLateforme represente une plateforme dans le jeu
 * <p>
 * Elle permet de gérer la position, la taille et les interactions
 * de la plateforme avec d'autres objets, notamment la balle.
 * La classe Plateforme étend la classe Sprite pour hériter des propriétés
 * et des méthodes nécessaires à la gestion graphique et à la détection
 * de collisions, facilitant ainsi la création d'objets de jeu.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>getPWidth()</strong> : retourne la largeur de la plateforme.</li>
 * <li><strong>getPHeight()</strong> : retourne la hauteur de la plateforme.</li>
 * <li><strong>Endgame(Balle balle)</strong> : vérifie si la balle est tombée
 * en dessous de la plateforme, ce qui indique la fin du jeu.</li>
 * <li><strong>checkCollision(Balle balle)</strong> : vérifie si la balle entre
 * en collision avec la plateforme.</li>
 * <li><strong>checkCollisionHeight(Balle balle)</strong> : vérifie si la
 * balle est en dehors des limites horizontales de la plateforme.</li>
 * </ul>
 * 
 * @author Marc Younan
 * @version 1.0
 */
public class Plateforme extends Sprite {

    private static double Pwidth = 100.;
    private static double Pheight = 10.;

    /**
     * Constructeur de la classe Plateforme.
     * 
     * @param posX     La position X de la plateforme.
     * @param posY     La position Y de la plateforme.
     * @param imageName Le nom de l'image à afficher pour la plateforme.
     */
    public Plateforme(double posX, double posY, String imageName) {
        super(posX, posY, Pwidth, Pheight, imageName);
    }

    /**
     * Retourne la largeur de la plateforme.
     * 
     * @return La largeur de la plateforme.
     */
    public static double getPWidth() {
        return Plateforme.Pwidth;
    }

    /**
     * Retourne la hauteur de la plateforme.
     * 
     * @return La hauteur de la plateforme.
     */
    public static double getPHeight() {
        return Plateforme.Pheight;
    }

    /**
     * Vérifie si le jeu est terminé en fonction de la position de la balle.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle est en dessous de la plateforme, false sinon.
     */
    public boolean Endgame(Balle balle) {
        return balle.getPosY() - balle.getrad() >= posY + height || balle.getPosX() + balle.getrad() - balle.getvx() < this.posX || balle.getPosX() - balle.getvx() >= this.posX + this.width;
    }

     /**
     * Vérifie si la balle entre en collision avec la plateforme.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle entre en collision, false sinon.
     */
    public boolean checkCollision(Balle balle) {
        if (balle.getPosX() + balle.getrad() >= posX && balle.getPosX() -
                balle.getrad() <= posX + width &&
                balle.getPosY() + balle.getrad() >= posY && balle.getPosY() - balle.getrad() <= posY + height)
            return true;
        return false;
    }

    /**
     * Vérifie si la balle se trouve en dehors de la plateforme horizontalement.
     * 
     * @param balle La balle à vérifier.
     * @return true si la balle est en dehors de la plateforme horizontalement, false sinon.
     */
    public boolean checkCollisionHeight(Balle balle){
        return balle.getPosX() + balle.getrad() - balle.getvx() <= this.posX || balle.getPosX() - balle.getvx() >= this.posX + this.width;
    }

}
