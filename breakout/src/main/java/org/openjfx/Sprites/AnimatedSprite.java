package org.openjfx.Sprites;

import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * La classe AnimatedSprite hérite de Sprite et permet de créer des sprites
 * animé.
 * 
 * <h4>Voici les principales méthodes de la classe:</h4>
 * 
 * <ul>
 * <li><strong>drawAnimation(GraphicsContext gc, long loop)</strong> Méthode qui
 * déssine l'animation selon son nombre de fps</li>
 * <li><strong>setFrames(String imagesPath, String imagesExtension, int
 * nbImages)</strong> Méthode qui rempli le tableau frames des images du
 * Sprite</li>
 * <li><strong>draw(GraphicsContext gc)</strong> Méthode qui déssine l'image de
 * la frame courante si elle existe</li>
 * <li><strong>isComplete()</strong> Méthode qui informe de si l'animation est
 * complète ou non. C'est à dire si l'image courante et la dernière du
 * dossier</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 1.2
 * 
 */
public class AnimatedSprite extends Sprite {
    private Image[] frames; // Les images qui composent l'animation
    private int fps; // Le nombre de fps de l'animation
    private int currentFrame = 0; // la frame courante

    /**
     * Constructeur de la classe AnimatedSprite
     * Il initialise tous les attributs de la classe
     * 
     * @param posX      La position en X du Sprite
     * @param posY      La position en Y du Sprite
     * @param width     La longueur du Sprite
     * @param height    La hauteur du Sprite
     * @param imagePath le dossier où sont rangés les images/le nom de l'image.
     *                  (mondossier/nomImage, nomImage ne doit pas être avec son
     *                  extension et dans le dossier il faut que le nom des images
     *                  soient ainsi: nomImage-frame.extension)
     * @param extension l'extension de l'image (.jpg, .png, .gif)
     * @param fps       le nombre de fps de l'animation
     * @param nbImages  le nombre d'images que va contenir l'animation
     * @param hitbox    la hitbox du Sprite
     */
    <<<<<<<HEAD

    public AnimatedSprite(int posX, int posY, int width, int height, String imagesPath, String extension, int fps,
            int nbImages, Hitbox hitbox) {
=======

    public AnimatedSprite(double posX, double posY, int width, int height, String imagesPath, String extension, int fps, int nbImages, Hitbox hitbox){
>>>>>>> 698e544f6931ac8d627873a686440388dbd56fc5
        super(posX, posY, width, height, hitbox);
        this.fps = fps;
        setFrames(imagesPath, extension, nbImages);
        if (nbImages != 0) {
            this.image = frames[0];
        }
    }

    /**
     * Constructeur de la classe AnimatedSprite mais sans hitbox
     * 
     * @param posX      La position en X du Sprite
     * @param posY      La position en Y du Sprite
     * @param width     La longueur du Sprite
     * @param height    La hauteur du Sprite
     * @param imagePath le dossier où sont rangés les images/le nom de l'image.
     *                  (mondossier/nomImage, nomImage ne doit pas être avec son
     *                  extension et dans le dossier il faut que le nom des images
     *                  soient ainsi: nomImage-frame.extension)
     * @param extension l'extension de l'image (.jpg, .png, .gif)
     * @param fps       le nombre de fps de l'animation
     * @param nbImages  le nombre d'images que va contenir l'animation
     */
    <<<<<<<HEAD

    public AnimatedSprite(int posX, int posY, int width, int height, String imagesPath, String extension, int fps,
            int nbImages) {
=======

    public AnimatedSprite(double posX, double posY, int width, int height, String imagesPath, String extension, int fps, int nbImages){
>>>>>>> 698e544f6931ac8d627873a686440388dbd56fc5
        this(posX, posY, width, height, imagesPath, extension, fps, nbImages, null);
    }

    /**
     * Méthode qui donne la valeur du champ fps
     * 
     * @return un entier qui est le nombre de fps de l'animation
     */
    public int getFps() {
        return fps;
    }

    /**
     * Méthode qui modifie le champ fps
     * 
     * @param fps un entier qui est le nouveau fps de l'animation
     */
    public void setFps(int fps) {
        this.fps = fps;
    }

    /**
     * Méthode qui renvoie la valeur du champ frames qui est le tableau contenant
     * les images de l'animation
     * 
     * @return la valeur de frame qui est un tableau d'image
     */
    public Image[] getFrames() {
        return frames;
    }

    /**
     * Méthode qui permet d'obtenir la valeur du champ currentFrame qui est le
     * numéro de la frame actuelle
     * 
     * @return un entier qui est la valeur du champ currentFrame
     */
    public int getCurrentFrame() {
        return currentFrame;
    }

    /**
     * Méthode qui permet de modifier le champ currentFrame qui est le numéro de la
     * frame actuelle
     * 
     * @param currentFrame un entier qui est le nouveau currentFrame
     */
    public void setCurrentFrame(int currentFrame) {
        this.currentFrame = currentFrame;
    }

    /**
     * Méthode qui rempli le tableau frames des images du Sprite
     * 
     * @param imagesPath un String qui est le dossier où sont rangés les images/le
     *                   nom de l'image. (mondossier/nomImage, nomImage ne doit pas
     *                   être avec son extension et dans le dossier il faut que le
     *                   nom des images soient ainsi: nomImage-frame.extension)
     */
    public void setFrames(String imagesPath, String imagesExtension, int nbImages) {
        this.frames = new Image[nbImages];
        this.currentFrame = 0;
        for (int i = 0; i < frames.length; i++) {
            try {
                this.frames[i] = new Image(Files.newInputStream(
                        Paths.get("src/main/resources/org/openjfx/Images/" + imagesPath + "-" + i + imagesExtension)));
            } catch (Exception e) {
                e.getMessage();
                return;
            }
        }
    }

    /**
     * Méthode qui déssine l'animation selon son nombre de fps
     * 
     * @param gc   le GraphicsContext ou sera déssiné l'animation
     * @param loop un entier étant le tour de boucle actuel
     */
    public void drawAnimation(GraphicsContext gc, long loop) {
        super.draw(gc);
        if (loop % (100 / fps) == 0) {
            this.image = this.frames[this.currentFrame];
            this.currentFrame++;
        }
        if (this.currentFrame >= this.frames.length) {
            this.currentFrame = 0;
        }
    }<<<<<<<HEAD

    @Override =======>>>>>>>698e544f 6931 ac8d627873a686440388dbd56fc5/**
                                                                       * Méthode qui déssine l'image de la frame
                                                                       * courante si elle existe
                                                                       * 
                                                                       * @param gc le GraphicsContext ou sera déssiné le
                                                                       *           sprite
                                                                       */

    @Override
    public void draw(GraphicsContext gc) {
        super.draw(gc);
    }

    /**
     * Méthode qui informe de si l'animation est complète ou non. C'est à dire si
     * l'image courante et la dernière du dossier
     * 
     * @return true si c'est le cas, false sinon
     */
    public boolean isComplete() {
        return this.currentFrame == (this.frames.length - 1);
    }
}
