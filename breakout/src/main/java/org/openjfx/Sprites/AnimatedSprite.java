package org.openjfx.Sprites;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class AnimatedSprite extends Sprite{
    private Image[] frames;
    private int fps;
    private int currentFrame = 0;

    public AnimatedSprite(int posX, int posY, int width, int height, String imagesPath, int fps, int nbImages){
        super(posX, posY, width, height);
        this.fps = fps;
        this.frames = new Image[nbImages];
        setFrames();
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
    private void setFrames(){
        //TODO
    }
    public void draw(GraphicsContext gc, int loop){
        //TODO avec current frame
        super.draw(gc);
    }
}
