package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
 * La classe Button gère l'affichage et l'interaction des boutons dans
 * l'application JavaFX.
 * 
 * <p>
 * Elle permet de créer des boutons personnalisés avec ou sans image, de
 * dessiner le bouton avec un texte et de vérifier si le bouton a été cliqué.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>draw(GraphicsContext gc, String text)</strong> : Dessine le bouton à l'écran avec le texte spécifié.</li>
 * <li><strong>isButtonClicked(double mouseX, double mouseY)</strong> : Vérifie si le bouton a été cliqué en fonction des coordonnées de la souris.</li>
 * </ul>
 * 
 * <p>
 * Cette classe étend la classe Sprite, ce qui permet de gérer la position, la taille et l'image du bouton.
 * </p>
 * 
 * @author Catherine Lin 
 * @version 1.0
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
     * Dessine le bouton à l'écran avec un fond et le texte spécifié.
     * Si le bouton a une image, l'image est utilisée à la place.
     * 
     * @param gc   Le contexte graphique utilisé pour dessiner.
     * @param text Le texte à afficher sur le bouton.
     */
    public void draw(GraphicsContext gc, String text, String hexa){
        String fillColor = disabled ? "#999998" : hexa; // Gris si désactivé, sinon couleur normale
        
        if(this.image == null){
            gc.setFill(Color.web(fillColor)); // Couleur de fond du bouton
            gc.fillRect(this.posX, this.posY, this.width, this.height); // de où à où
        } else {
            super.draw(gc);
        }
        gc.setFill(Color.BLACK); // Couleur du texte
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

    public void setDisable(boolean disabled) {
        this.disabled = disabled;
    }

    public boolean isDisabled() {
        return disabled;
    }
}
