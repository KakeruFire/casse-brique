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
 * @version 4.0
 */
public abstract class Menu {

    // Largeur et Hauteur de l'écran de jeu
    protected static final int width = BreakOut.getScreenWidth();
    protected static final int height = BreakOut.getScreenHeight();

    // Dimensions des boutons
    public final static int btnWidth = width / 5;
    public final static int btnHeight = height / 10;

    protected static double menuWidth = width / 3.0; // Largeur du menu
    protected static double menuHeight = height / 2.0; // Hauteur du menu
    protected static double arcSize = 30; // Taille des coins arrondis

    // Dimension de la boîte centrale
    protected static double boxWidth = width * 0.6;
    protected static double boxHeight = height * 0.5;
    protected static double boxX = (width - boxWidth) / 2;
    protected static double boxY = (height - boxHeight) / 2;

    // Dimension de certains boutons
    protected static double btnSpacing = boxHeight * 0.1;
    protected static double btnMenuHeight = boxHeight * 0.15 - 5;
    protected static double btnMenuWidth = boxWidth * 0.6;
    protected static double btnX = (width - btnWidth) / 2 - 75;
    protected static double btnYStart = boxY + boxHeight * 0.4;

    // Création du bonton Retour utilisé dans plusieurs menus
    static Button btnRetour = new Button((width - btnWidth) / 2 - 50, 210, btnWidth - 177, btnHeight - 53, "back.png");

    // Espaces entre colonnes et lignes pour les boutons des niveaux
    protected static int gapX = 20; // Espace entre les colonnes
    protected static int gapY = 15; // Espace entre les lignes

    /**
     * Gère le clic sur le bouton de retour pour naviguer dans les menus.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleRetourClick(double mouseX, double mouseY) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            System.out.println(".");
            if (BreakOut.getInWhichMenu() == 1) {
                BreakOut.setInWhichMenu(0);
                return;
            }
            switch (MenuMonde.getInWichWorld()) {
                case 1:
                    BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 1);
                    break;
                case 2:
                    BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 2);
                    break;
                case 3:
                    BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 2);
                default:
                    BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - 1);
                    break;
            }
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
                break;
            case 5:

                break;
            case 6:
                MenuGameOver.handleGameOverMenu(mouseX, mouseY);
                break;
            case 7:
                MenuPause.handlePauseMenu(mouseX, mouseY);
                break;
            default:
                MenuLvl.handleLvlMenu(mouseX, mouseY);
        }
    }

}
