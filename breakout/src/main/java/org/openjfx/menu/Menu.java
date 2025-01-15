package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;

/**
 * La classe Menu gère les différents menus d'une application JavaFX, notamment
 * :
 * le menu principal, le menu des mondes, le menu de sélection des niveaux, le
 * menu de pause, le menu de fin de partie et le menu du boss.
 *
 * <p>
 * Elle fournit des méthodes pour dessiner chaque menu à l'écran et gérer les
 * clics de l'utilisateur,
 * permettant ainsi la navigation entre les menus et les actions associées.
 * </p>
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
    static Button btnRetour = new Button(300, 210, 50, 50, "back.png");

    // Espaces entre colonnes et lignes pour les boutons des niveaux
    protected static int gapX = 20; // Espace entre les colonnes
    protected static int gapY = 15; // Espace entre les lignes

    /**
     * Représente les différents types de menus (qui seront reconnus en tant qu'indice pour le code).
     */
    public enum MenuType{
        MAIN_MENU(0), // Menu Principal
        WORLD_MENU(1), // Menu Des Modes de jeu (ou Menu des Mondes)
        LVL_WORLD1_MENU(2), // Menu des Niveaux du Monde 1
        LVL_WORLD2_MENU(3), // Menu des Niveaux du Monde 2
        BOSSFIGHT_MENU(4), // Menu du Boss Fight
        GAMEOVER_MENU(5), // Menu Game Over (qui s'affichera uniquement à la victoire ou la défaite d'un niveau/mode de jeu)
        PAUSE_MENU(6); // Menu de Pause 

        private final int indexMenu; // Indice associé au type de menu

        /**
         * Constructeur pour associer un indice au type de menu.
         *
         * @param index L'indice du menu.
         */
        MenuType(int index){
            this.indexMenu = index;
        }

        /**
         * Renvoie l'indice associé au type de menu.
         * 
         * @return indexMenu, l'indice associé au menu
         */
        public int getIndex(){
            return indexMenu;
        }

        /**
         * Renvoie le type de menu donné par l'indice associé.
         * 
         * @param indexMenu L'indice du menu.
         * @return Le type de menu correspondant.
         * @throws IllegalArgumentException Si l'indice ne correspond à aucun menu.
         */
        public static MenuType fromIndex(int indexMenu) {
            for (MenuType type : values()) {
                if (type.getIndex() == indexMenu) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Index de menu invalide : " + indexMenu);
        }
    }

    /**
     * Gère le clic sur le bouton de retour pour naviguer dans les menus.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleRetourClick(double mouseX, double mouseY) {
        btnRetour.action(mouseX, mouseY, () -> {
            MenuType currentMenu = MenuType.fromIndex(BreakOut.getInWhichMenu());
            switch (currentMenu) {
                case WORLD_MENU:
                    BreakOut.setInWhichMenu(MenuType.MAIN_MENU.getIndex());
                    break;
                default:
                    BreakOut.setInWhichMenu(MenuType.WORLD_MENU.getIndex());
                    break;
            }
        });
    }

    /**
     * Gère l'événement de clic de la souris en fonction du menu actuellement
     * affiché.
     * 
     * @param mouseX La position X de la souris lors du clic.
     * @param mouseY La position Y de la souris lors du clic.
     */
    public static void handleClick(double mouseX, double mouseY) {
        switch (MenuType.fromIndex(BreakOut.getInWhichMenu())) {
            case MAIN_MENU:
                MainMenu.handleMenuPrinc(mouseX, mouseY);
                break;
            case WORLD_MENU:
                WorldMenu.handleWorldMenu(mouseX, mouseY);
                break;
            case BOSSFIGHT_MENU:
                BossMenu.handleBossButton(mouseX, mouseY);
                break;
            case GAMEOVER_MENU:
                GameOverMenu.handleGameOverMenu(mouseX, mouseY);
                break;
            case PAUSE_MENU:
                PauseMenu.handlePauseMenu(mouseX, mouseY);
                break;
            default:
                LvlMenu.handleLvlMenu(mouseX, mouseY);
        }
    }

    /**
     * Méthode qui modifie les variables gameStarted et inMenu pour dire qu'on est dans un menu.
     * isGameStarted = false ; inMenu = true
     */
    public static void notInGame(){
        BreakOut.setGameStarted(false);
        BreakOut.setInMenu(true);
    }

    /**
     * Méthode qui modifie les variables gameStarted et inMenu pour dire qu'on est en jeu.
     * isGameStarted = true ; inMenu = false
     */
    public static void inGame(){
        BreakOut.setGameStarted(true);
        BreakOut.setInMenu(false);
    }
}
