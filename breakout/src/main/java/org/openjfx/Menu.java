package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * La classe Menu gère l'affichage du menu principal et du menu des mondes
 * dans l'application JavaFX.
 * 
 * <p>
 * Elle permet de dessiner les boutons du menu principal et ceux du menu de
 * sélection des mondes. Chaque menu est affiché à l'aide des méthodes de
 * dessin dédiées.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>drawMenu(GraphicsContext gc)</strong> : Affiche le menu principal
 * avec les boutons "Play" et "Quit".</li>
 * <li><strong>drawWorldMenu(GraphicsContext gc)</strong> : Affiche le menu des
 * mondes avec les boutons pour chaque monde et un bouton de retour.</li>
 * </ul>
 * 
 * <p>
 * Les boutons sont centrés sur l'écran, et les dimensions peuvent être
 * ajustées en modifiant la largeur et la hauteur des boutons.
 * </p>
 * 
 * @author Catherine Lin
 * @version 1.0
 */
public class Menu {

    private static final int width = BreakOut.getScreenWidth();
	private static final int height = BreakOut.getScreenHeight();

    int btnWidth = width / 5;
    int btnHeight = height / 10;

    // Création des boutons nécessaires
    Button btnPlay = new Button((width-btnWidth)/2, 300, btnWidth, btnHeight); 
    Button btnQuit = new Button((width-btnWidth)/2, 400, btnWidth, btnHeight);

    Button btnMUn = new Button((width-btnWidth)/2, 250, btnWidth, btnHeight);
    Button btnMDeux = new Button((width-btnWidth)/2, 350, btnWidth, btnHeight);
    Button btnMTrois = new Button((width-btnWidth)/2, 450, btnWidth, btnHeight);
    Button btnRetour = new Button(10, 150, btnWidth - 50, btnHeight - 20);

    /**
     * Affiche le menu principal avec les boutons "Jouer" et "Quitter".
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     */
    public void drawMenu(GraphicsContext gc) {
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnPlay.draw(gc, "Jouer", "#402E2A");
        btnQuit.draw(gc, "Quitter", "#402E2A");
    }

    /**
     * Affiche le menu de sélection des mondes avec les boutons pour chaque monde et
     * un bouton de retour.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     */
    public void drawWorldMenu(GraphicsContext gc){
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnMUn.draw(gc, "Monde 1", "#402E2A");
        btnMDeux.draw(gc, "Monde 2", "#402E2A");
        btnMTrois.draw(gc, "Monde 3", "#402E2A"); 
        btnRetour.draw(gc, "Retour","#402E2B");
    }

    /**
     * Affiche le menu de sélection des niveaux avec les boutons pour chaque niveau et
     * un bouton de retour.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     */
    public void drawLvlMenu(GraphicsContext gc){
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        // * Je vais rajouter les boutons pas la suite comme il y en a 10...
        btnRetour.draw(gc, "Retour", "#402E2A");
    }

    /**
     * Vérifie si le bouton "Retour" a été cliqué en fonction des coordonnées de la souris.
     * 
     * @param mouseX La position X de la souris lors du clic.
     * @param mouseY La position Y de la souris lors du clic.
     * @return `1` si le bouton "Retour" a été cliqué, `0` sinon.
     */
    public int retour(double mouseX, double mouseY) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            return 1; // y'a des chances qu'il y aura plus de if pour permettre le changement de menu dans les différents menus de niveaux de monde diff
        }
        return 0;
    }

}
