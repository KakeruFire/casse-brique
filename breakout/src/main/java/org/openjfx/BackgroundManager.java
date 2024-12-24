
package org.openjfx;

import javafx.scene.image.Image;

import org.openjfx.gameHandler.BreakOut;

import javafx.scene.canvas.GraphicsContext;

/**
 * Classe BackgroundManager pour gérer l'affichage des arrière-plans
 * dans le jeu BreakOut. Permet de définir et dessiner une image
 * d'arrière-plan personnalisée.
 * 
 * @author Marc Younan
 * @version 1.0
 */
public class BackgroundManager {

    private Image background; // Image de l'arrière-plan

    /**
     * Définit une image d'arrière-plan à partir d'un chemin fourni.
     * 
     * @param path Le chemin de l'image à utiliser comme arrière-plan.
     */
    public void setBackground(String path) {
        background = new Image(path);
    }

    /**
     * Dessine l'arrière-plan sur le contexte graphique fourni.
     * Adapte automatiquement la taille de l'image aux dimensions
     * de l'écran définies par la classe principale BreakOut.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner l'arrière-plan.
     */
    public void drawBackground(GraphicsContext gc) {
        if (background != null) {
            gc.drawImage(background, 0, 0, BreakOut.getScreenWidth(), BreakOut.getScreenHeight());
        }
    }
}
