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
        protected double posX, posY;
        protected double width, height;
        protected Image image;
        protected ImageView imgV;
    
        public Sprite(double posX, double posY, double width, double height, String imageName){
            this.posX = posX;
            this.posY = posY;
            this.width = width;
            this.height = height;
            this.setImage(imageName);
            
            
        }
        
        public double getPosX() {
            return posX;
        }
        public ImageView getImgvV(){
            return imgV;
        }
    
        public double getPosY() {
            return posY;
        }
    
        public double getWidth() {
            return width;
        }
        public double getHeight() {
            return height;
        }
        public void setPosX(double posX) {
            this.posX = posX;
        }
        public void setPosY(double posY) {
            this.posY = posY;
        }
        public void setWidth(int width) {
            this.width = width;
        }
        public void setHeight(int height) {
            this.height = height;
        }
        //Affiche le sprite
        public void draw(GraphicsContext gc){
            gc.drawImage(image, posX, posY, width, height);
        }
        public void setImage(String imageName){
            //Image
            try{
                this.image = new Image(Files.newInputStream(Paths.get("Images/"+ imageName)));

            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
}
