package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import org.openjfx.Sprites.Brick;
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
public class Menu {

    // Largeur et Hauteur de l'écran de jeu
    private static final int width = BreakOut.getScreenWidth();
    private static final int height = BreakOut.getScreenHeight();

    // Dimensions des boutons
    public final int btnWidth = width / 5;
    public final int btnHeight = height / 10;

    private int inWichWorld; //Informe dans quel monde on est

    /**
     * Méthode qui permet d'obtenir la valeur de inWichWorld qui informe dans quel monde on est
     * @return un entier étant la valeur de inWichWorld
     */
    public int getInWichWorld(){
        return inWichWorld;
    }

    // Création des boutons du menu principal
    Button btnPlay = new Button((width - btnWidth) / 2, 300, btnWidth, btnHeight);
    Button btnQuit = new Button((width - btnWidth) / 2, 400, btnWidth, btnHeight);
    // Création des boutons du menu des mondes
    Button btnMUn = new Button((width - btnWidth) / 2, 250, btnWidth, btnHeight);
    Button btnMDeux = new Button((width - btnWidth) / 2, 350, btnWidth, btnHeight);
    Button btnMTrois = new Button((width - btnWidth) / 2, 450, btnWidth, btnHeight);
    // Création du bonton Retour utilisé dans plusieurs menus
    Button btnRetour = new Button(10, 150, btnWidth - 50, btnHeight - 20);

    // Espaces entre colonnes et lignes pour les boutons des niveaux
    int gapX = 20; // Espace entre les colonnes
    int gapY = 15; // Espace entre les lignes

    // Création des boutons du menu des niveaux
    Button[] lvlBtns = {
            new Button((width + btnWidth) / 4, 200, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + btnWidth + 20, 200, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + 15 + btnHeight, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + 15 + btnHeight, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + (15 + btnHeight) * 2, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 2, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + (15 + btnHeight) * 3, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 3, btnWidth, btnHeight),
            new Button((width + btnWidth) / 4, 200 + (15 + btnHeight) * 4, btnWidth, btnHeight),
            new Button(((width + btnWidth) / 4) + (btnWidth + 20), 200 + (15 + btnHeight) * 4, btnWidth, btnHeight)
    };
    Button btnBoss = new Button((width-btnWidth)/2, height/2, btnWidth, btnHeight);

    // Création des boutons pour le menu GameOver
    Button btnMenuPrinc = new Button((width - width / 2) / 2 + (gapX * 2), 500, btnWidth / 2, btnHeight / 2);
    Button btnRetry = new Button((width - width / 2) / 2 + (gapX * 10), 500, btnWidth / 2, btnHeight / 2);
    Button btnLvlSuiv = new Button((width + btnWidth) / 6 + 2 * btnWidth, 500, btnWidth / 2, btnHeight / 2);

    // Création du bouton Pause dans la ScoreBar
    Button btnPause = new Button(width - btnWidth / 2, 20, btnWidth / 2, 30);

    // Création d'un bouton pour le menu Pause // * Attention est à la même place que le bouton next level du game over
    Button btnResume = new Button((width + btnWidth) / 6 + 2 * btnWidth, 500, btnWidth / 2, btnHeight / 2);

    /**
     * Affiche le menu principal avec les boutons "Jouer" et "Quitter".
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (principal).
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
     * @param gc Le contexte graphique utilisé pour dessiner le menu (des mondes).
     */
    public void drawWorldMenu(GraphicsContext gc) {
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnMUn.draw(gc, "Monde 1", "#402E2A");
        btnMDeux.draw(gc, "Monde 2", "#402E2A");
        btnMTrois.draw(gc, "Monde 3", "#402E2A");
        btnRetour.draw(gc, "Retour", "#402E2E");
    }

    /**
     * Affiche le menu de sélection des niveaux avec les boutons pour chaque niveau
     * et un bouton de retour, en les répartissant sur deux colonnes.
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (des niveaux).
     */
    public void drawLvlMenu(GraphicsContext gc, int inWhichMenu) {
        gc.setFill(Color.web("#F3B391"));
        gc.fillRect(0, 0, width, height);
        btnRetour.draw(gc, "Retour", "#402E2E");
        if(inWhichMenu == 4){ // Si on est dans le menu des niveaux du monde 3
            btnBoss.setDisable(true);
            setDisableLvlBtns(true);
            btnBoss.draw(gc, "BOSS", "#402EAA");
        }else{
            displayLvlBtns(gc);
            setDisableLvlBtns(false);
            btnBoss.setDisable(true);
        }
    }

    /**
     * Affiche le menu de fin de jeu, avec des messages différents en cas de
     * victoire ou de défaite.
     *
     * @param gc         Le contexte graphique utilisé pour dessiner le menu
     *                   (GameOver).
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a
     *                   perdu).
     */
    public void drawGameOverMenu(GraphicsContext gc, boolean isGameOver) { // isGameOver = true veut dire que le joueur
                                                                           // a perdu, sinon il a gagné
        gc.setFill(Color.web("#951C01")); // Un peu Rouge Foncé => Background Color// Permet de mettre le background de la couleur choisi avant
        gc.fillRect((width - width / 2) / 2, (height - (height / 2)) /2, width / 2, height / 2); // Permet de dessiner le menu plus petit
        btnMenuPrinc.draw(gc, "Home", "#11D3BC"); // Bleu (Cyan) Pour les couleurs : https://htmlcolorcodes.com/fr/
        btnRetry.draw(gc, "Retry", "#11D3BC"); // Bleu
        // * Affichage du texte de victoire ou de défaite
        if (BreakOut.getCurrentLvl() < 9) {
            if (!isGameOver) {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Victoire !", width / 2, height / 3);
                btnLvlSuiv.setDisable(false); // le bouton est activé donc on peut cliquer dessus
                btnLvlSuiv.draw(gc, "Next Level", "#FF9700"); // Orange
                BreakOut.getOst().playMusic(8); // Musique de victoire
                BreakOut.getInstance().resetNbDeVies();
            } else {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Game Over", width / 2, height / 3);
                btnLvlSuiv.setDisable(true);
                btnLvlSuiv.draw(gc, "Next Level", "#999998"); // Gris
                BreakOut.getOst().playMusic(7); // Musique de défaite
            }
        }
        // * Si c'est le niv 10 ça ne dessine pas le bouton "Next Level"
        else {
            if (!isGameOver) {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Victoire !", width / 2, height / 3);
                BreakOut.getOst().playMusic(8); // Musique de victoire
                BreakOut.getInstance().resetNbDeVies(); // Réinitialise le nombre de vies
            } else {
                gc.setFill(Color.BLACK);
                gc.setFont(Font.font(btnHeight));
                gc.fillText("Game Over", width / 2, height / 3);
                BreakOut.getOst().playMusic(7); // Musique de défaite
            }
        }
    }

    /**
     * Affiche le bouton de pause dans l'interface graphique.
     * Cette méthode dessine le bouton de pause avec le texte "Pause" et une couleur de fond grise
     * pour indiquer l'état du jeu (en pause).
     * 
     * @param gc Contexte graphique où le bouton sera dessiné.
     * @param x Coordonnée X où le bouton de pause sera affiché.
     * @param y Coordonnée Y où le bouton de pause sera affiché.
     */
    public void drawPauseButton(GraphicsContext gc, double x, double y){
        // Affichage de "Pause" à droite
        btnPause.draw(gc, "Pause", "#808080");
    }

    /**
     * Affiche le menu de Pause pour permettre au joueur de choisir de continuer, rejouer ou de retourner
     * au menu principal (celui des mondes).
     *
     * @param gc Le contexte graphique utilisé pour dessiner le menu (de Pause).
     */
    public void drawPauseMenu(GraphicsContext gc) {
        gc.setFill(Color.web("#FF52FF")); // J'ai mis au pif la couleur
        gc.fillRect((width - width / 2) / 2, (height - (height / 2)) /2, width / 2, height / 2);
        gc.setFill(Color.web("#859314")); // Toujours au pif la couleur
        gc.setFont(Font.font(btnHeight));
        gc.fillText("Pause", width / 2, height / 3);

        btnMenuPrinc.draw(gc, "Home", "#123456");
        btnRetry.draw(gc, "Retry", "#123456");
        btnResume.draw(gc, "Resume", "#654321");
    }

    /**
     * Vérifie si le bouton "Retour" a été cliqué en fonction des coordonnées de la
     * souris
     * et renvoie une valeur pour ajuster le menu en conséquence.
     * 
     * @param mouseX      La position X de la souris lors du clic.
     * @param mouseY      La position Y de la souris lors du clic.
     * @param inWhichMenu Le menu actif au moment de l'appel de la méthode.
     */
    public int retour(double mouseX, double mouseY, int inWhichMenu) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            if (inWhichMenu == 3) { // On est dans le menu des niveaux du monde 2 
                return 2;
            } else if (inWhichMenu == 4) { // On est dans le menu des niveaux du monde 3
                return 3;
            }
            return 1;
        }
        return 0;
    }

    /**
     * Récupère la largeur de l'écran.
     * 
     * @return La largeur de l'écran en pixels.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Récupère la hauteur de l'écran.
     * 
     * @return La hauteur de l'écran en pixels.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Affiche les boutons de niveaux.
     *
     * @param gc Le contexte graphique utilisé pour dessiner les boutons.
     */
    public void displayLvlBtns(GraphicsContext gc) {
        for (int i = 0; i < lvlBtns.length; i++) {
            Button lvlBtn = lvlBtns[i];
            lvlBtn.draw(gc, String.valueOf(i + 1), "#402E2A");
        }
    }

    /**
     * Gère les clics dans le menu principal pour démarrer le jeu ou quitter le jeu.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public void handleMenuPrinc(double mouseX, double mouseY) {
        if (btnPlay.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(1); 
            BreakOut.setGameStarted(false); // Peut-être redondant mais au cas où
            BreakOut.setInMenu(true);
        } else if (btnQuit.isButtonClicked(mouseX, mouseY)) {
            System.exit(0);
        }
    }

    /**
     * Gère les clics dans le menu des mondes pour naviguer entre différents mondes
     * du jeu.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public void handleWorldMenu(double mouseX, double mouseY) {
        Button[] worldBtns = { btnMUn, btnMDeux, btnMTrois };
        for (int i = 0; i < worldBtns.length; i++) {
            if (worldBtns[i].isButtonClicked(mouseX, mouseY)) {
                BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() + i + 1);
                inWichWorld = i + 1;
            }
        }
        handleRetourClick(btnRetour, mouseX, mouseY, 1);
    }

    /**
     * Gère le clic sur le bouton de retour pour naviguer dans les menus.
     * 
     * @param btnRetour Le bouton de retour.
     * @param mouseX    La position X du clic de la souris.
     * @param mouseY    La position Y du clic de la souris.
     * @param menuIndex L'indice du menu actuel pour revenir en arrière.
     */
    public void handleRetourClick(Button btnRetour, double mouseX, double mouseY, int menuIndex) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(BreakOut.getInWhichMenu() - retour(mouseX, mouseY, menuIndex));
        }
    }

    /**
     * Gère les clics de souris pour le menu de sélection des niveaux.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public void handleLvlMenu(double mouseX, double mouseY) {
        if (btnBoss.isButtonClicked(mouseX, mouseY)){
            BreakOut.setGameStarted(false);
            BreakOut.setInMenu(true);
            BreakOut.setInWhichMenu(7); // ! On sera dans le menu qui affiche pour l'instant BOSS FIGHT et qui ne fait rien
        }else{
            Button[] lvlBtns = this.lvlBtns;
            for (int i = 0; i < lvlBtns.length; i++) {
                if (lvlBtns[i].isButtonClicked(mouseX, mouseY)) {
                    playMusicLvl(i);
                    BreakOut.setCurrentLvl(i);
                    Brick.brickInit(i);
                    BreakOut.setGameStarted(true);
                    BreakOut.setInMenu(false);
                    return;
                }
            }
            
            handleRetourClick(btnRetour, mouseX, mouseY, BreakOut.getInWhichMenu());
        }
    }

    /**
     * Gère les clics dans le menu Game Over pour redémarrer le niveau, revenir au
     * menu principal
     * ou aller au niveau suivant (si c'est possible).
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public void handleGameOverMenu(double mouseX, double mouseY) {
        if (btnRetry.isButtonClicked(mouseX, mouseY)) {
            // On stoppe la musique GameOver et on démarre celle du niveau
            BreakOut.getOst().stopMusic(); // Stoppe toute musique en cours
            Brick.brickInit(BreakOut.getCurrentLvl());
            playMusicLvl(BreakOut.getCurrentLvl()); // Joue la musique pour le niveau actuel
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
        } else if (btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(1); // Revient dans le menu des mondes
            BreakOut.setInMenu(true);
        } else if (!BreakOut.getIsGameOver() && btnLvlSuiv.isButtonClicked(mouseX, mouseY)&&BreakOut.getCurrentLvl()!=9) {
            BreakOut.setCurrentLvl(BreakOut.getCurrentLvl() + 1);
            Brick.brickInit(BreakOut.getCurrentLvl());
            playMusicLvl(BreakOut.getCurrentLvl()); // Joue la musique du niveau suivant
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
        }
    }

    /**
     * Gère les actions des boutons dans le menu de pause en fonction de la position de la souris.
     *
     * @param mouseX Coordonnée X de la souris.
     * @param mouseY Coordonnée Y de la souris.
    */
    public void handlePauseMenu(double mouseX, double mouseY) {
        if (btnResume.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setIsPaused(false); // Reprendre la partie
            BreakOut.setInMenu(false);
        } else if (btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setInWhichMenu(1); // Retour au menu principal
            BreakOut.setInMenu(true);
            BreakOut.setGameStarted(false);
            BreakOut.setIsPaused(false); // Sort de la pause
        } else if (btnRetry.isButtonClicked(mouseX, mouseY)){
            Brick.brickInit(BreakOut.getCurrentLvl());
            BreakOut.setGameStarted(true);
            BreakOut.setInMenu(false);
            BreakOut.setIsPaused(false);
        }
    }
        

    /**
     * Joue la musique correspondant au niveau sélectionné, avec une logique pour
     * chaque intervalle de niveaux.
     * 
     * @param lvl Le numéro du niveau pour lequel la musique doit être jouée.
     */
    void playMusicLvl(int lvl) {
        BreakOut.getOst().stopMusic(); // Stoppe toute musique en cours
        // Musique pour chaque niveau en fonction de la logique que vous aviez déjà
        if (lvl < 2) {
            BreakOut.getOst().loopMusic(2);
        } else if (lvl < 4) {
            BreakOut.getOst().loopMusic(3);
        } else if (lvl < 6) {
            BreakOut.getOst().loopMusic(4);
        } else if (lvl < 8) {
            BreakOut.getOst().loopMusic(5);
        } else {
            BreakOut.getOst().loopMusic(6);
        }
    }

    /**
     * Gère l'événement de clic de la souris en fonction du menu actuellement
     * affiché.
     * 
     * @param mouseX La position X de la souris lors du clic.
     * @param mouseY La position Y de la souris lors du clic.
     */
    public void handleClick(double mouseX, double mouseY) {
        switch (BreakOut.getInWhichMenu()) {
            case 0:
                handleMenuPrinc(mouseX, mouseY);
                break;
            case 1:
                handleWorldMenu(mouseX, mouseY);
                break;
            case 5:
                handleGameOverMenu(mouseX, mouseY);
                break;
            case 6:
                handlePauseMenu(mouseX, mouseY);
                break;
            default:
                handleLvlMenu(mouseX, mouseY);
        }
    }

    // ? à retirer après que le niveau du BOSS FIGHT sera prêt
    public void drawBOSS(GraphicsContext gc){
        gc.setFill(Color.web("#F499FF")); // Violet
        gc.fillRect(0, 0, width, height);
        gc.setFill(Color.BLACK);
        gc.setFont(Font.font(height * 0.2));
        gc.fillText("BOSS FIGHT", width / 2, height / 4);
    }

    /**
     * Désactive ou active les boutons de niveau.
     * 
     * @param disabled Si `true`, les boutons de niveau sont désactivés; sinon, ils sont activés.
     */
    public void setDisableLvlBtns(boolean disabled){
        for (int i = 0; i < lvlBtns.length; i++) {
            Button lvlBtn = lvlBtns[i];
            lvlBtn.setDisable(disabled);
        }
    }
}
