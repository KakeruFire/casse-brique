package org.openjfx;

import javax.swing.ButtonGroup;

import org.openjfx.Sprites.Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Button extends Sprite{
    
    public Button(int posX, int posY, int width, int height, String imgName){
        super(posX, posY, width, height, imgName);
    }
    public Button(int posX, int posY, int width, int height){
        this(posX, posY, width, height,"");
    }

    @Override
    public void draw(GraphicsContext gc, Color c, String text){
        super.draw(gc);
        gc.fillText("Jouer", this.width/2, this.posY + 40);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(30));
        gc.setTextAlign(TextAlignment.CENTER);
    }

}
