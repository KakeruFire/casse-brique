package org.openjfx.Sprites;
import java.io.File;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javax.swing.text.html.ImageView;

import com.sun.management.GcInfo;

public class Sprite {
        protected short posX, posY;
        protected short width, height;
        protected Image image;
        protected ImageView imgV;
    
        public Sprite(short posX, short posY, short width, short height, String imageName){
            this.posX = posX;
            this.posY = posY;
            this.width = width;
            this.height = height;
            this.setImage(imageName);
        }
        
        public short getPosX() {
            return posX;
        }
        public ImageView getImgvV(){
            return imgV;
        }
    
        public short getPosY() {
            return posY;
        }
    
        public short getWidth() {
            return width;
        }
        public short getHeight() {
            return height;
        }
        public void setPosX(short posX) {
            this.posX = posX;
        }
        public void setPosY(short posY) {
            this.posY = posY;
        }
        public void setWidth(short width) {
            this.width = width;
        }
        public void setHeight(short height) {
            this.height = height;
        }
        //Affiche le sprite
        public void draw(GraphicsContext gc){
            gc.drawImage(image, posX, posY, width, height);
        }
        public void setImage(String imageName){
            //Image
            try{
                this.image = new Image(Files.newInputStream(Paths.get("src\\main\\resources\\org\\openjfx\\Images\\"+ imageName)));

            }catch(Exception e){
                
            }
        }
}
