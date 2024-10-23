package org.openjfx;

import javax.swing.ButtonGroup;

import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Button extends Sprite{
    
    public static int ratio = 16/7;
    public int dim;
    public Button(int posX, int posY, int dim, String imgName){
        super(posX, posY, (dim + 40)*ratio, dim*ratio, imgName);
        this.dim = dim;
    }
    public Button(int posX, int posY, int dim){
        this(posX, posY, dim,"");
    }

    public void draw(GraphicsContext gc, String text){
        if(this.image == null){
            gc.setFill(Color.YELLOW);
            gc.fillRect(this.posX, this.posY, this.width, this.height);
        }else super.draw(gc);
        gc.setFill(Color.RED);
        gc.setFont(Font.font(ratio*dim/2));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(text, this.posX + this.width/2, this.posY + 9 + this.height/2); // ? Ici je ne sais pas pk le texte ne se met pas complètement au milieu même en hauteur
        
    }

    // Méthodes pour vérifier si un bouton a été cliqué
    public boolean isButtonClicked(double mouseX, double mouseY) {
        return mouseX >= this.posX && mouseX <= this.posX + this.width && mouseY >= this.posY && mouseY <= this.posY + this.height;
    }

    /* Prochaine idée : Mettre un entier qui désignera l'endroit où le joueur sera quand il se baladera dans les menus */
}
