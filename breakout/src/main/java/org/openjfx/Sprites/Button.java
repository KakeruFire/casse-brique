package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
 * La classe Button représente un bouton graphique utilisé dans les menus du jeu.
 * 
 * <p>
 * Chaque bouton est défini par ses coordonnées (position X, position Y), sa largeur,
 * sa hauteur et son état (activé ou désactivé). La classe offre des méthodes pour 
 * dessiner le bouton, vérifier si la souris est au-dessus, et mettre à jour l'état 
 * du bouton.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>draw(GraphicsContext gc, String text, String color)</strong> : Dessine le bouton
 * avec le texte et la couleur spécifiés.</li>
 * <li><strong>isMouseOver(int mouseX, int mouseY)</strong> : Vérifie si la position de la souris
 * est au-dessus du bouton.</li>
 * <li><strong>setDisable(boolean isDisabled)</strong> : Modifie l'état du bouton (activé ou désactivé).</li>
 * </ul>
 * 
 * <p>
 * Cette classe étend la classe Sprite, ce qui permet de gérer la position, la taille et l'image du bouton.
 * </p>
 * 
 * @author Catherine Lin 
 * @version 2.0
 */
public class Button extends Sprite{
    private boolean disabled = false; // Nouvelle variable pour les boutons qui seront activés (donc cliquable)
                                        // ici, le bouton est d'office cliquable

    /**
     * Constructeur de la classe Button avec image.
     * 
     * @param posX    La position en X du bouton.
     * @param posY    La position en Y du bouton.
     * @param width   La largeur du bouton.
     * @param height  La hauteur du bouton.
     * @param imgName Le nom de l'image du bouton.
     */
    public Button(int posX, int posY, int width, int height, String imgName){
        super(posX, posY, width, height, imgName);
    }

    /**
     * Constructeur de la classe Button sans image.
     * 
     * @param posX   La position en X du bouton.
     * @param posY   La position en Y du bouton.
     * @param width  La largeur du bouton.
     * @param height La hauteur du bouton.
     */
    public Button(int posX, int posY, int width, int height){
        this(posX, posY, width, height, ""); // Pour les boutons
    }

    /**
     * Dessine le bouton avec le texte spécifié et la couleur de fond.
     *
     * @param gc Le contexte graphique utilisé pour dessiner le bouton.
     * @param text Le texte à afficher sur le bouton.
     * @param hexa La couleur de fond du bouton.
     */
    public void draw(GraphicsContext gc, String text, String hexa){
        String fillColor = disabled ? "#999998" : hexa; // Gris si désactivé, sinon couleur normale
        
        if(this.image == null){
            gc.setFill(Color.web(fillColor)); // Couleur de fond du bouton
            gc.fillRect(this.posX, this.posY, this.width, this.height); // de où à où
        } else {
            super.draw(gc);
        }
        gc.setFill(Color.WHITE); // Couleur du texte
        gc.setFont(Font.font(this.height * 0.5)); // Taille du texte
        gc.setTextAlign(TextAlignment.CENTER); // Texte au milieu du bouton
        gc.fillText(text, this.posX + this.width / 2, this.posY + this.height / 2 + (this.height * 0.2));
    }

    /**
     * Vérifie si le bouton a été cliqué en fonction des coordonnées de la souris.
     * 
     * @param mouseX La position en X de la souris.
     * @param mouseY La position en Y de la souris.
     * @return true si le bouton a été cliqué, false sinon.
     */
    public boolean isButtonClicked(double mouseX, double mouseY) {
        if (this.disabled){
            return false;
        }
        return mouseX >= this.posX && mouseX <= this.posX + this.width && mouseY >= this.posY && mouseY <= this.posY + this.height;
    }

    /**
     * Modifie l'état du bouton (activé ou désactivé).
     *
     * @param isDisabled true pour désactiver le bouton, false pour l'activer.
     */
    public void setDisable(boolean disabled) {
        this.disabled = disabled;
    }

    /**
     * Retourne l'état du bouton.
     *
     * @return true si le bouton est désactivé, false sinon.
     */
    public boolean isDisabled() {
        return disabled;
    }

    /**
     * Retourne la position X du bouton.
     *
     * @return la position X.
     */
    public double getX(){
        return this.posX;
    }

    /**
     * Retourne la position Y du bouton.
     *
     * @return la position Y.
     */
    public double getY(){
        return this.posY;
    }
}
