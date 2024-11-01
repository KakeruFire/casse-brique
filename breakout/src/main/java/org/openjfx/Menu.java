package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Button;
import org.w3c.dom.events.MouseEvent;

/**
 * La classe Menu gère l'affichage du menu principal et du menu des mondes
 * dans l'application JavaFX.
 * 
 * <p>
 * Elle permet de dessiner les boutons du menu principal ainsi que ceux du menu de sélection
 * des mondes. Chaque menu est affiché à l'aide de méthodes de dessin dédiées.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>drawMenuPrinc(GraphicsContext gc)</strong> : Affiche le menu principal
 * avec les boutons "Jouer" et "Quitter".</li>
 * <li><strong>drawWorldMenu(GraphicsContext gc)</strong> : Affiche le menu de sélection
 * des mondes avec les boutons pour chaque monde et un bouton de retour.</li>
 * <li><strong>drawLvlMenu(GraphicsContext gc, boolean[] lvlUnlocked)</strong> : Affiche
 * le menu de sélection des niveaux avec les boutons pour chaque niveau et un bouton de retour.</li>
 * <li><strong>drawGameOverMenu(GraphicsContext gc, boolean isGameOver)</strong> : Affiche
 * le menu de fin de jeu selon l'état du jeu (victoire ou défaite).</li>
 * </ul>
 * 
 * <p>
 * Les boutons sont centrés sur l'écran, et les dimensions peuvent être
 * ajustées en modifiant la largeur et la hauteur des boutons.
 * </p>
 * 
 * @author Catherine Lin
 * @version 2.0
 */
public class Menu {

    private static final int width = BreakOut.getScreenWidth();
	private static final int height = BreakOut.getScreenHeight();

    public final int btnWidth = width / 5;
    public final int btnHeight = height / 10;

    // Création des boutons du menu principal
    Button btnPlay = new Button((width-btnWidth)/2, 300, btnWidth, btnHeight); 
    Button btnQuit = new Button((width-btnWidth)/2, 400, btnWidth, btnHeight);
    // Création des boutons du menu des mondes
    Button btnMUn = new Button((width-btnWidth)/2, 250, btnWidth, btnHeight);
    Button btnMDeux = new Button((width-btnWidth)/2, 350, btnWidth, btnHeight);
    Button btnMTrois = new Button((width-btnWidth)/2, 450, btnWidth, btnHeight);

    Button btnRetour = new Button(10, 150, btnWidth - 50, btnHeight - 20);

    // Variables utiles pour les niveaux
    int gapX = 20; // Espace entre les colonnes
    int gapY = 15; // Espace entre les lignes

    // Création des boutons du menu des niveaux // ! Si vous avez un moyen de faire plus rapide et qui prend moins de lignes de code, allez-y
    Button[] lvlBtns = {
        new Button((width+btnWidth) / 4, 200, btnWidth, btnHeight),
        new Button(((width+btnWidth) / 4) + btnWidth + 20, 200, btnWidth, btnHeight),
        new Button((width+btnWidth) / 4, 200 + 15 + btnHeight, btnWidth, btnHeight),
        new Button(((width+btnWidth) / 4) + (btnWidth + 20), 200 + 15 + btnHeight, btnWidth, btnHeight),
        new Button((width+btnWidth) / 4, 200 + (15 + btnHeight) * 2, btnWidth, btnHeight),
        new Button(((width+btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 2, btnWidth, btnHeight),
        new Button((width+btnWidth) / 4, 200 + (15 + btnHeight) * 3, btnWidth, btnHeight),
        new Button(((width+btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 3, btnWidth, btnHeight),
        new Button((width+btnWidth) / 4, 200 + (15 + btnHeight) * 4, btnWidth, btnHeight),
        new Button(((width+btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 4, btnWidth, btnHeight)
    };

    // Création des boutons pour le GameOver
    Button btnMenuPrinc = new Button((width+btnWidth)/6 - (gapX*8), 600, btnWidth, btnHeight);
    Button btnRetry = new Button((width+btnWidth)/6 + (gapX*8), 600, btnWidth, btnHeight);
    Button btnLvlSuiv = new Button((width+btnWidth)/6 + 2*btnWidth + (gapX*6), 600, btnWidth, btnHeight);

    /**
     * Affiche le menu principal avec les boutons "Jouer" et "Quitter".
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     */
    public void drawMenuPrinc(GraphicsContext gc) {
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
        btnRetour.draw(gc, "Retour","#402E2E");
    }

    /**
     * Affiche le menu de sélection des niveaux avec les boutons pour chaque niveau
     * et un bouton de retour, en les répartissant sur deux colonnes.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     * @param lvlUnlocked Tableau indiquant quels niveaux sont déverrouillés (true) ou verrouillés (false).
     */
    public void drawLvlMenu(GraphicsContext gc) {
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnRetour.draw(gc, "Retour", "#402E2E");
        displayLvlBtns(gc); // Les boutons des niveaux seront débloqués ou pas au fur et à mesure
    }

    /**
     * Affiche le menu de fin de niveau, indiquant si le joueur a gagné ou perdu.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a perdu).
     */
    public void drawGameOverMenu(GraphicsContext gc, boolean isGameOver){ // isGameOver = true veut dire que le joueur a perdu, sinon il a gagné
        gc.setFill(Color.web("#951C01")); // Un peu Rouge Foncé => Background Color
        gc.fillRect(0, 0, width, height); // Permet de mettre le background de la couleur choisi avant
        btnMenuPrinc.draw(gc, "Home", "#11D3BC"); // Bleu (Cyan) Pour les couleurs : https://htmlcolorcodes.com/fr/
        btnRetry.draw(gc, "Retry", "#11D3BC"); // Bleu
        if(BreakOut.currentLvl < 10){
            if(!isGameOver){
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(height * 0.2));
                gc.fillText("Victoire !", width / 2, height / 4);
                btnLvlSuiv.setDisable(false); // le bouton est activé donc on peut cliquer dessus
                btnLvlSuiv.draw(gc, "Next Level", "#FF9700"); // Orange
            }else{
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(height * 0.2));
                gc.fillText("Game Over", width / 2, height / 4);
                btnLvlSuiv.setDisable(true);
                btnLvlSuiv.draw(gc, "Next Level", "#999998"); // Gris
            }
        }else{
            if(!isGameOver){
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(height * 0.2));
                gc.fillText("Victoire !", width / 2, height / 4);
            }else{
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(height * 0.2));
                gc.fillText("Game Over", width / 2, height / 4);
            }
        }
    }


    /**
     * Vérifie si le bouton "Retour" a été cliqué en fonction des coordonnées de la souris
     * et renvoie un indicateur pour ajuster le menu en conséquence.
     * 
     * @param mouseX La position X de la souris lors du clic.
     * @param mouseY La position Y de la souris lors du clic.
     * @param inWhichMenu  Le menu actif au moment de l'appel de la méthode (ex. 1 pour le menu des mondes, 
     *                     3 pour les niveaux du Monde 2, etc.).
     * @return Une valeur entière pour ajuster le menu :
     *         <ul>
     *         <li>`3` si le joueur est dans le menu des niveaux du Monde 2.</li>
     *         <li>`4` si le joueur est dans le menu des niveaux du Monde 3.</li>
     *         <li>`1` pour revenir au menu précédent (menu principal ou des mondes).</li>
     *         <li>`0` si aucun changement n'est nécessaire (le bouton "Retour" n'a pas été cliqué).</li>
     *         </ul>
     */
    public int retour(double mouseX, double mouseY, int inWhichMenu) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            if (inWhichMenu == 3){ // On est dans le menu des niveaux du monde 2
                return 2;
            } else if (inWhichMenu == 4){ // On est dans le menu des niveaux du monde 3
                return 3;
            }
            return 1;
        }
        return 0;
    }

    public int getWidth(){
        return width;
    }

    public int getHeight(){
        return height;
    }

    /**
     * Met à jour les boutons des niveaux.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les éléments à l'écran.
     */
    public void displayLvlBtns(GraphicsContext gc) {
        for (int i = 0; i < lvlBtns.length; i++) {
            Button lvlBtn = lvlBtns[i];            
            lvlBtn.draw(gc, String.valueOf(i + 1), "#402E2A");
        }
    }

    /**
    * Gère les clics dans le menu principal pour démarrer le jeu ou quitter l'application.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    */
    public void handleMenuPrinc(double mouseX, double mouseY) {
        if (btnPlay.isButtonClicked(mouseX, mouseY)) {
            BreakOut.inWhichMenu = 1;
            BreakOut.gameStarted = false; // Peut-être redondant mais au cas où
            BreakOut.inMenu = true;
            BreakOut.ost.loopMusic(5);
        } else if (btnQuit.isButtonClicked(mouseX, mouseY)) {
            System.exit(0);
        }
    }

    /**
    * Gère les clics dans le menu des mondes pour naviguer entre différents mondes du jeu.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    */
    public void handleWorldMenu(double mouseX, double mouseY) {
        Button[] worldBtns = {btnMUn, btnMDeux, btnMTrois};
        for (int i = 0; i < worldBtns.length; i++) {
            if (worldBtns[i].isButtonClicked(mouseX, mouseY)) {
                BreakOut.inWhichMenu += i + 1;
            }
        }
        handleRetourClick(btnRetour, mouseX, mouseY, 1);
        BreakOut.ost.loopMusic(0);
    }

    /**
    * Gère le clic sur le bouton de retour pour naviguer dans le menu.
    * 
    * @param btnRetour  Le bouton de retour.
    * @param mouseX     La position X du clic de la souris.
    * @param mouseY     La position Y du clic de la souris.
    * @param menuIndex  L'indice du menu actuel pour revenir en arrière.
    */
    public void handleRetourClick(Button btnRetour, double mouseX, double mouseY, int menuIndex) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            BreakOut.inWhichMenu -= retour(mouseX, mouseY, menuIndex);
        }
    }

    /**
    * Gère les clics dans le menu des niveaux pour sélectionner et lancer un niveau de jeu.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    */
    public void handleLvlMenu(double mouseX, double mouseY) {
        Button[] lvlBtns = this.lvlBtns;
        for (int i = 0; i < lvlBtns.length; i++) {
            if (lvlBtns[i].isButtonClicked(mouseX, mouseY)) {
                if (i+1<3) {
                    BreakOut.ost.loopMusic(3);
                }
                else if(i+1<5){
                    BreakOut.ost.loopMusic(6);
                }
                else if(i+1<7){
                    BreakOut.ost.loopMusic(2);
                }
                else if(i+1<9){
                    BreakOut.ost.loopMusic(1);
                }
                else{
                    BreakOut.ost.loopMusic(7);
                }
                BreakOut.currentLvl = i + 1;
                Brick.brickInit(i);
                BreakOut.gameStarted = true;
                BreakOut.inMenu = false;
                return;
            }
        }
        handleRetourClick(btnRetour, mouseX, mouseY, BreakOut.inWhichMenu);
    }

    /**
    * Gère les clics dans le menu Game Over pour redémarrer le niveau, revenir au menu principal
    * ou aller au niveau suivant.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    */
    public void handleGameOverMenu(double mouseX, double mouseY) {
        if (btnRetry.isButtonClicked(mouseX, mouseY)) {
            // On stoppe la musique GameOver et on démarre celle du niveau
            BreakOut.ost.stopMusic(); // Stoppe toute musique en cours
            playMusicLvl(BreakOut.currentLvl); // Joue la musique pour le niveau actuel
            System.out.println(BreakOut.currentLvl);
            Brick.brickInit(BreakOut.currentLvl);
            BreakOut.inMenu = false;
            BreakOut.gameStarted = true;
        } else if (btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            BreakOut.ost.loopMusic(0); // Remet la musique du menu principal
            BreakOut.inWhichMenu = 0;
            BreakOut.inMenu = true;
        } else if (!BreakOut.isGameOver && btnLvlSuiv.isButtonClicked(mouseX, mouseY)) {
            BreakOut.currentLvl++;
            playMusicLvl(BreakOut.currentLvl); // Joue la musique du niveau suivant
            Brick.brickInit(BreakOut.currentLvl);
            BreakOut.inMenu = false;
            BreakOut.gameStarted = true;
        }
    }
    
    // Méthode pour jouer la musique du niveau correspondant
    private void playMusicLvl(int lvl) {
        // Musique pour chaque niveau en fonction de la logique que vous aviez déjà
        if (lvl < 3) {
            BreakOut.ost.loopMusic(3);
        } else if (lvl < 5) {
            BreakOut.ost.loopMusic(6);
        } else if (lvl < 7) {
            BreakOut.ost.loopMusic(2);
        } else if (lvl < 9) {
            BreakOut.ost.loopMusic(1);
        } else {
            BreakOut.ost.loopMusic(7);
        }
    }

    /**
    * Gère l'événement de clic de la souris en fonction du menu actuel affiché.
    * 
    * @param event  L'événement de clic de la souris.
    */
    public void handleClick(double mouseX, double mouseY) {
        switch (BreakOut.inWhichMenu) {
            case 0 -> handleMenuPrinc(mouseX, mouseY);
            case 1 -> handleWorldMenu(mouseX, mouseY);
            case 5 -> handleGameOverMenu(mouseX, mouseY);
            default -> handleLvlMenu(mouseX, mouseY);
        }
    }
}
