package org.openjfx.Sprites;

import org.openjfx.Actionner;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

/**
 * La classe Button représente un bouton graphique utilisé dans les menus du
 * jeu.
 * 
 * <p>
 * Chaque bouton est défini par ses coordonnées (position X, position Y), sa
 * largeur,
 * sa hauteur et son état (activé ou désactivé). La classe offre des méthodes
 * pour
 * dessiner le bouton, vérifier si la souris est au-dessus, et mettre à jour
 * l'état
 * du bouton.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>draw(GraphicsContext gc, String text, String color)</strong> :
 * Dessine le bouton
 * avec le texte et la couleur spécifiés.</li>
 * <li><strong>isMouseOver(int mouseX, int mouseY)</strong> : Vérifie si la
 * position de la souris
 * est au-dessus du bouton.</li>
 * <li><strong>setDisable(boolean isDisabled)</strong> : Modifie l'état du
 * bouton (activé ou désactivé).</li>
 * <li><strong>action(double mouseX, double mouseY, Actionner action)</strong> :La méthode action permet quand on clique sur le bouton d'éxécuter une action</li>
 * <li><strong>action(double mouseX, double mouseY)</strong> : La méthode action permet quand on clique sur le bouton d'éxécuter l'action du champ action</li>
 * </ul>
 * 
 * <p>
 * Cette classe étend la classe Sprite, ce qui permet de gérer la position, la
 * taille et l'image du bouton.
 * </p>
 * 
 * @author Catherine Lin
 * @version 2.0
 */
public class Button extends Sprite {
    private boolean disabled = false; // Nouvelle variable pour les boutons qui seront activés (donc cliquable)
                                      // ici, le bouton est d'office cliquable

    private Font customFont = Font.loadFont(getClass().getResourceAsStream("/org/openjfx/Fonts/Cookies1.ttf"),
            this.height * 0.4);
    private Actionner action;

    /**
     * Constructeur de la classe Button avec image.
     * 
     * @param posX    La position en X du bouton.
     * @param posY    La position en Y du bouton.
     * @param width   La largeur du bouton.
     * @param height  La hauteur du bouton.
     * @param imgName Le nom de l'image du bouton.
     */
    public Button(int posX, int posY, int width, int height, String imgName) {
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
    public Button(int posX, int posY, int width, int height, Actionner action) {
        this(posX, posY, width, height, ""); // Pour les boutons
        this.action = action;
    }

    /**
     * Constructeur de la classe Button avec image.
     * 
     * @param posX    La position en X du bouton.
     * @param posY    La position en Y du bouton.
     * @param width   La largeur du bouton.
     * @param height  La hauteur du bouton.
     * @param imgName Le nom de l'image du bouton.
     */
    public Button(int posX, int posY, int width, int height, String imgName, Actionner action) {
        super(posX, posY, width, height, imgName);
        this.action = action;
    }

    /**
     * Constructeur de la classe Button sans image.
     * 
     * @param posX   La position en X du bouton.
     * @param posY   La position en Y du bouton.
     * @param width  La largeur du bouton.
     * @param height La hauteur du bouton.
     */
    public Button(int posX, int posY, int width, int height) {
        this(posX, posY, width, height, ""); // Pour les boutons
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
    public double getX() {
        return this.posX;
    }

    /**
     * Retourne la position Y du bouton.
     *
     * @return la position Y.
     */
    public double getY() {
        return this.posY;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ action qui est l'action du bouton
     * @return la valeur du champ action de type Actionner
     */
    public Actionner getAction() {
        return action;
    }
    /**
     * Méthode qui permet de modifier la valeur du champ action qui est l'action du bouton
     * @parma action la nouvelle action
     */
    public void setAction(Actionner action) {
        this.action = action;
    }

    /**
     * Dessine le bouton avec le texte spécifié et la couleur de fond.
     *
     * @param gc   Le contexte graphique utilisé pour dessiner le bouton.
     * @param text Le texte à afficher sur le bouton.
     * @param hexa La couleur de fond du bouton.
     */
    public void draw(GraphicsContext gc, String text, String hexa) {
        double arcSize = 50;

        if (this.image == null) {
            gc.setFill(Color.web("#402E2E")); // Couleur de la bordure
            gc.fillRoundRect(this.posX - 5, this.posY - 5, this.width + 10, this.height + 10, arcSize, arcSize);
            gc.setFill(Color.web(hexa));
            gc.fillRoundRect(this.posX, this.posY, this.width, this.height, arcSize, arcSize);
        } else {
            super.draw(gc);

        }
        if (this.customFont != null) {
            gc.setFont(this.customFont); // Utiliser la police si elle a bien été chargée
        } else {
            gc.setFont(Font.font("Courier New", FontWeight.BOLD, this.height * 0.5));
        }
        gc.setFill(Color.BLACK); // Couleur du texte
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
        if (this.disabled) {
            return false;
        }
        return mouseX >= this.posX && mouseX <= this.posX + this.width && mouseY >= this.posY
                && mouseY <= this.posY + this.height;
    }
    /**
     * La méthode action permet quand on clique sur le bouton d'éxécuter une action
     * @param mouseX la position de la souris en x
     * @param mouseY la position de la souris en y
     * @param action l'action à éxécuté
     */
    public void action(double mouseX, double mouseY, Actionner action) {
        if (this.isButtonClicked(mouseX, mouseY)) {
            action.action();
        }
    }
    /**
     * La méthode action permet quand on clique sur le bouton d'éxécuter l'action du champ action
     * @param mouseX la position de la souris en x
     * @param mouseY la position de la souris en y
     */
    public void action(double mouseX, double mouseY) {
        if (this.isButtonClicked(mouseX, mouseY)) {
            if (this.action != null) {
                this.action.action();
            } else {
                System.out.println("Le champ action est null");
            }
        }
    }

}
