package org.openjfx.Sprites;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * La classe ProgressBar représente une barre de progression liée au nombre de briques cassées.
 * Elle permet d'afficher une jauge qui se remplit progressivement en fonction des briques cassées.
 * La jauge atteint sa pleine capacité lorsque le nombre de briques cassées atteint un seuil défini.
 * @author Marc Younan
 * @version 2.0
 */
public class ProgressBar {
    
    private int bricksBroken;    // Compte des briques cassées
    private final int requiredBricks = 10;  // Nombre de briques nécessaires pour remplir la jauge
    private boolean isFull;      // Indique si la jauge est pleine
    private boolean finalFlashActive ;

    /**
     * Constructeur de la classe ProgressBar.
     * Initialise le compteur de briques cassées à zéro et la jauge comme étant vide.
     */
    public ProgressBar () {
        this.bricksBroken = 0;
        this.isFull = false;
        this.finalFlashActive = false ;
    }

    /**
     * Incrémente le nombre de briques cassées.
     * Si la jauge n'est pas encore pleine, la méthode augmente le compteur de briques cassées.
     * Lorsque le nombre de briques cassées atteint le seuil requis, la jauge est considérée comme pleine.
     */
    public void incrementBricksBroken() {
        if (!isFull && !finalFlashActive) {
            bricksBroken++;
            if (bricksBroken >= requiredBricks) {
                isFull = true;
            }
        }
    }

    /**
     * Vérifie si la jauge est pleine.
     *
     * @return true si la jauge est pleine, false sinon
     */
    public boolean isFull() {
        return isFull;
    }

    /**
     * Active finalFlahActive.
     *
     */
    public void setActive() {
        this.finalFlashActive=true;
        System.out.println("Final Flash est ACTIVE.");
    }

    /**
     * Descative finalFlahActive.
     *
     */
    public void deactivate() {
        this.finalFlashActive = false;
        System.out.println("Final Flash est désactivé.");
    }

    /**
     * Réinitialise la jauge après utilisation.
     * Remet le compteur de briques cassées à zéro et marque la jauge comme vide.
     */
    public void reset() {
        this.bricksBroken = 0;
        this.isFull = false;
        this.finalFlashActive = false;
    }

    /**
     * Renvoie le pourcentage de remplissage de la barre de progression.
     * Ce pourcentage est utilisé pour déterminer la taille de la barre remplie en fonction des briques cassées.
     *
     * @return un double représentant le pourcentage de remplissage de la barre de progression
     */
    public double getProgressPercentage() {
        return (double) bricksBroken / requiredBricks;
    }

    /**
     * Remplit immédiatement la barre de progression, marquant la jauge comme pleine.
     */
    public void fill () {
        isFull = true ;
    }

    /**
     * Dessine la barre de progression sur un contexte graphique (GraphicsContext).
     * La barre est remplie en fonction du nombre de briques cassées.
     * Une bordure est ajoutée autour de la barre.
     *
     * @param gc le GraphicsContext sur lequel dessiner la barre de progression
     */
    public void drawProgressBar(GraphicsContext gc) {
        double width = 150;  
        double height = 15;  
        double x = 700;
        double y = 27; 
        
        // Dessiner le fond de la barre
        gc.setFill(Color.GRAY);
        gc.fillRect(x, y, width, height);

        // Dessiner la partie remplie de la barre en fonction du pourcentage
        gc.setFill(Color.GREEN);
        gc.fillRect(x, y, width * getProgressPercentage(), height);

        // Ajouter une bordure grise foncée autour de la barre
        gc.setStroke(Color.DARKGRAY);  
        gc.setLineWidth(2); 
        gc.strokeRect(x, y, width, height);
    }
}
