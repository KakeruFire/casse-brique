package org.openjfx;

import javax.swing.ButtonGroup;

import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Button extends Sprite{

    public Button(int posX, int posY, int width, int height, String imgName){
        super(posX, posY, width, height, imgName);
    }
    public Button(int posX, int posY, int width, int height){
        this(posX, posY, width, height,"");
    }

    public void draw(GraphicsContext gc, String text){
        if(this.image == null){
            gc.setFill(Color.web("#F6D4B4"));
            gc.fillRect(this.posX, this.posY, this.width, this.height);
        }else super.draw(gc);
        gc.setFill(Color.web("#402E2A"));
        gc.setFont(Font.font());
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText(text, this.posX + this.width/2, this.posY + ( + this.height)/2); // ? Ici je ne sais pas pk le texte ne se met pas complètement au milieu même en hauteur
        
    }

    // Méthodes pour vérifier si un bouton a été cliqué
    public boolean isButtonClicked(double mouseX, double mouseY) {
        return mouseX >= this.posX && mouseX <= this.posX + this.width && mouseY >= this.posY && mouseY <= this.posY + this.height;
    }
}
