package org.openjfx.Sprites;
import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class AnimatedSprite extends Sprite{
    private Image[] frames;
    private int fps;
    private int currentFrame = 0;

    public AnimatedSprite(int posX, int posY, int width, int height, String imagesPath, String extension, int fps, int nbImages, Hitbox hitbox){
        super(posX, posY, width, height, hitbox);
        this.fps = fps;
        setFrames(imagesPath, extension, nbImages);
        if(nbImages != 0){
            this.image = frames[0];
        }
    }
    public AnimatedSprite(int posX, int posY, int width, int height, String imagesPath, String extension, int fps, int nbImages){
        this(posX, posY, width, height, imagesPath, extension, fps, nbImages, null);
    } 
    public int getFps() {
        return fps;
    }
    public void setFps(int fps) {
        this.fps = fps;
    }
    public Image[] getFrames() {
        return frames;
    }
    public int getCurrentFrame() {
        return currentFrame;
    }
    public void setCurrentFrame(int currentFrame) {
        this.currentFrame = currentFrame;
    }
    /**
     * Méthode qui rempli le tableau frames des images du Sprite
     * @param imagesPath un String qui est le nom du dossier ou sont rangés les images dans Images + le nom de l'image
     */
    public void setFrames(String imagesPath, String imagesExtension, int nbImages){
        this.frames = new Image[nbImages];
        this.currentFrame = 0;
        for(int i = 0; i < frames.length; i++){
            try {
                this.frames[i] = new Image(Files.newInputStream(Paths.get("src/main/resources/org/openjfx/Images/" + imagesPath + "-" + i + imagesExtension)));
            } catch (Exception e) {
                e.getMessage();
                return;
            }
        }
    }
    /**
     * Méthode qui déssine l'animation selon son nombre de fps
     * @param gc le GraphicsContext ou sera déssiné l'animation
     * @param loop un entier étant le tour de boucle actuel
     */
    public void drawAnimation(GraphicsContext gc, long loop){
        super.draw(gc);
        if(loop % (100/fps) == 0){
            this.image = this.frames[this.currentFrame];
            this.currentFrame++;
        }
        if(this.currentFrame >= this.frames.length){
            this.currentFrame = 0;
        }
    }
    @Override
    /**
     * Méthode qui déssine l'image de la frame courante si elle existe
     * @param gc le GraphicsContext ou sera déssiné le sprite
     */
    public void draw(GraphicsContext gc){
        super.draw(gc);
    }
    public boolean isComplete(){
        return this.currentFrame == this.frames.length - 1;
    }
}
