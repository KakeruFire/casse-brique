package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Sprites.Button;

/**
 * La classe Menu gère les différents menus d'une application JavaFX, notamment
 * :
 * le menu principal, le menu des mondes, le menu de sélection des niveaux et le
 * menu de fin de partie.
 *
 * <p>
 * Elle fournit des méthodes pour dessiner chaque menu à l'écran et gérer les
 * clics de l'utilisateur,
 * permettant ainsi la navigation entre les menus et les actions associées.
 * </p>
 *
 * <p>
 * Les principales fonctionnalités de cette classe incluent :
 * </p>
 * <ul>
 * <li><strong>drawMenuPrinc(GraphicsContext gc)</strong> : Affiche le menu
 * principal avec les boutons "Jouer" et "Quitter".</li>
 * <li><strong>drawWorldMenu(GraphicsContext gc)</strong> : Affiche le menu de
 * sélection des mondes avec les boutons pour chaque monde et un bouton de
 * retour.</li>
 * <li><strong>drawLvlMenu(GraphicsContext gc)</strong> : Affiche le menu de
 * sélection des niveaux avec les boutons pour chaque niveau et un bouton de
 * retour.</li>
 * <li><strong>drawGameOverMenu(GraphicsContext gc, boolean isGameOver)</strong>
 * : Affiche le menu de fin de jeu selon l'état du jeu (victoire ou
 * défaite).</li>
 * <li><strong>handleClick(double mouseX, double mouseY)</strong> : Gère les
 * clics de la souris en fonction du menu actuellement affiché.</li>
 * </ul>
 *
 * <p>
 * Les boutons sont centrés dans l'interface et peuvent être ajustés en
 * modifiant
 * les dimensions prédéfinies dans la classe, comme la largeur et la hauteur des
 * boutons.
 * </p>
 * 
 * @author Catherine Lin
 * @version 3.1
 */
public abstract class Menu {

    // Largeur et Hauteur de l'écran de jeu
    protected static final int width = BreakOut.getScreenWidth();
    protected static final int height = BreakOut.getScreenHeight();

    // Dimensions des boutons
    public final static int btnWidth = width / 5;
    public final static int btnHeight = height / 10;

    // Création du bonton Retour utilisé dans plusieurs menus
    protected static Button btnRetour = new Button(10, 150, btnWidth - 50, btnHeight - 20);

    // Espaces entre colonnes et lignes pour les boutons des niveaux
    protected static int gapX = 20; // Espace entre les colonnes
    protected static int gapY = 15; // Espace entre les lignes

    /**
     * Vérifie si le bouton "Retour" a été cliqué en fonction des coordonnées de la
     * souris
     * et renvoie une valeur pour ajuster le menu en conséquence.
     * 
     * @param mouseX      La position X de la souris lors du clic.
     * @param mouseY      La position Y de la souris lors du clic.
     * @param inWhichMenu Le menu actif au moment de l'appel de la méthode.
     */
    public static void retour(double mouseX, double mouseY) {
        if (BreakOut.getInWhichMenu() == 3) { // On est dans Menu Monde 2 (niveaux)
            BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 1); // Après cette ligne, on est techniquement dans le
                                                                    // Menu Monde 1 (niveaux)
        } else if (BreakOut.getInWhichMenu() == 4) {
            BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 2);
        }
        BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 1); // Et avec ça on sera dans le bon menu
    }

    /**
     * Gère le clic sur le bouton de retour pour naviguer dans les menus.
     * 
     * @param btnRetour Le bouton de retour.
     * @param mouseX    La position X du clic de la souris.
     * @param mouseY    La position Y du clic de la souris.
     * @param menuIndex L'indice du menu actuel pour revenir en arrière.
     */
    public static void handleRetourClick(Button btnRetour, double mouseX, double mouseY, int menuIndex) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            retour(mouseX, mouseY);
        }
    }

    /**
     * Gère l'événement de clic de la souris en fonction du menu actuellement
     * affiché.
     * 
     * @param mouseX La position X de la souris lors du clic.
     * @param mouseY La position Y de la souris lors du clic.
     */
    public static void handleClick(double mouseX, double mouseY) {
        switch (BreakOut.getInWhichMenu()) {
            case 0:
                MenuPrincipale.handleMenuPrinc(mouseX, mouseY);
                break;
            case 1:
                MenuMonde.handleWorldMenu(mouseX, mouseY);
                break;
            case 4:
                MenuBoss.handleBossButton(mouseX, mouseY);
            case 5:
                MenuGameOver.handleGameOverMenu(mouseX, mouseY);
                break;
            case 6:
                MenuPause.handlePauseMenu(mouseX, mouseY);
                break;
            default:
                MenuLvl.handleLvlMenu(mouseX, mouseY);
        }
    }

}
