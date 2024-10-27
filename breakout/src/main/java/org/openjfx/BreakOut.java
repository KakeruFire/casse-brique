package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle; //retravailler la class balle avant de réutiliser l'importation

import javafx.scene.input.MouseEvent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    // * INITIALISATION DE TOUTES LES VARIABLES

    // Initialisation de l'écran
    private static final int width = 1024;
    private static final int height = 768;

    // Initialisation de la plateforme
    private Plateforme plateforme;

    // Initialisation du menu
    Menu menu;
    private boolean gameStarted = false;
    private boolean inMenu = true; // On est dans le menu au début
    private int inWhichMenu = 0; // Pour permettre de commencer dans le menu (0:menu du début, 1: menu des mondes)

    // Initialisation de la balle
    private Balle balle;
    private int speedBall = 3;

    // Initialisation des briques
    int brickRows = Level.getBrickRows();
    int brickCols = Level.getBrickCols();
    double brickWidth = Brick.getBrickWidth();
    double brickHeight = Brick.getBrickHeight();
    Brick[][] allBrick = Brick.getAllBrick();
    int gap = Brick.getGap();

    long loop = 0;

    //Initialisation du score
    private Score sc = new Score();

    //Initialisation du son
    private Sound ost = new Sound();

    // ? POURQUOI CES GETTERS?
    public static int getScreenWidth() {
        return width;
    }

    public static int getScreenHeight() {
        return height;
    }

    @Override
    public void start(Stage stage) throws Exception {
        // * Affectation des musiques
        ost.playMusic(0);// ! MUSIQUE à gérer pour l'instant

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        // Charger le meilleur score
        System.out.println("Meilleur score chargé: " + sc.loadScore());

        menu = new Menu(); // Affectation du menu

        canvas.setOnMouseClicked(this::handleMouseClick); // Gère les clics dans le menu
        canvas.setOnMouseMoved(e -> plateforme.setPosX((int) e.getX()));

        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        plateforme = new Plateforme((width / 2), (height - 40), "plateform.png"); // les dimensions changent en fonction
                                                                                  // de la taille de l'ecran
        balle = new Balle(speedBall, 1, 4);

        // Brick init()
        Level.allLevelInit();
        Brick.brickInit(0);

        stage.show();

        tl.play();

    }

    private void run(GraphicsContext gc) {
        if (inMenu && inWhichMenu == 0) {
            menu.drawMenu(gc); // affiche le menu au début
        } else if (inMenu && inWhichMenu == 1) {
            menu.drawWorldMenu(gc); // affiche le menu des mondes
        } else if (inMenu && inWhichMenu >= 1) {
            menu.drawLvlMenu(gc); // affiche le menu des niveaux
        }else if(gameStarted) {
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE); // affiche le jeu
        }

        if (gameStarted) {
            loop++;
            gc.fillText("Score: " + sc.getScore(), width / 2, height / 2);

            balle.updatePosition(2);
            balle.drawball(gc);

            Brick.display(gc);

            int checkNull = 0;
            // Collision des briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {

                        if (balle.checkCollisionWithBrique(allBrick[i][j])) {
                            // Vérifie si la collision provient du côté horizontal
                            if (balle.checkCollisionBrickX(allBrick[i][j].getPosX(), allBrick[i][j].getPosY())) {
                                // ballXSpeed = -ballXSpeed; // Inverser la direction horizontale
                                balle.reboundHorizontal();
                            } else {
                                // ballYSpeed = -ballYSpeed; // Inverser la direction verticale
                                balle.reboundVertical();
                            }

                            // Sinon, la collision est verticale
                            if (!allBrick[i][j].isInvincible()) {
                                allBrick[i][j].dicrease();
                                if (allBrick[i][j].getResistance() != 0)
                                    allBrick[i][j].morph();
                                sc.setScore(sc.getScore() + 10);
                                ; // Augmenter le score
                            }
                        }
                    } else {
                        checkNull++;
                    }
                    if (allBrick[i][j] != null && allBrick[i][j].getResistance() == -1)
                        checkNull++;
                }
            }
            if (checkNull == Level.getBrickRows() * Level.getBrickCols()) { // Si toutes les briques ont été supprimées
                gameStarted = false;
                sc.onGameOver();// ! Actualisation du score
                resetGame();
            }

            if (plateforme.checkCollision(balle)) { // gere le rebond de la balle au moment de
                // contact avec la plateforme
                balle.reboundVertical();
            }

            if (balle.checkCollisionWithWallHori(width)) {
                balle.reboundHorizontal();
            }

            if (balle.checkCollisionWithWallVerti()) {
                balle.reboundVertical(); // Rebond vertical en haut de l'écran
            }

            if (balle.checkCollisionWiththeground(plateforme)) {

                gameStarted = false;
                sc.onGameOver();// ! Actualisation du score
                resetGame();

            }

        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            // ! Afficher le meilleur score
            gc.fillText("Meilleur Score: " + sc.loadScore(), 120, 60); // Afficher le meilleur score
            // ! Afficher le meilleur score
            balle.resetPosition();
            // reset aussi le sens du mouvement !!!!
        }
        // Dessiner la plateforme
        plateforme.draw(gc);
    }

    private void resetGame() {
        Brick.brickInit(0);
        sc.resetScore();
        ost.playMusic(0);
        inWhichMenu = 1; // Quand le joueur perd, on retourne au menu des mondes, puis on changera avec ce que Elias aura fait
                        // ! Est-ce grave si à chaque fois qu'on perd on va dans le menu des mondes? (oui... j'en suis persuadé, mais je demande au cas où)
        inMenu = true;
    }

    private boolean handleMenuClick(Button[] btns, double mouseX, double mouseY, int[] musicIndex) {
        for (int i = 0; i < btns.length; i++) {
            if (btns[i].isButtonClicked(mouseX, mouseY)) {
                inWhichMenu += i+1;
                ost.loopMusic(musicIndex[i]); // Joue la musique correspondante
                return true; // Un bouton cliqué
            }
        }
        return false; // Aucun bouton cliqué
    }

    private void handleRetourClick(Button btnRetour, double mouseX, double mouseY, int menuIndex) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            inWhichMenu -= menu.retour(mouseX, mouseY, menuIndex); // Revenir en arrière dans le menu
        }
    }

    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu && inWhichMenu == 0) { // * On est dans le menu principal
            // JOUER
            if (menu.btnPlay.isButtonClicked(mouseX, mouseY)) {
                inWhichMenu = 1; // ça quitte le menu et va dans le menu des mondes
            }
            // QUITTER
            else if (menu.btnQuit.isButtonClicked(mouseX, mouseY)) {
                System.exit(0); // Quitter l'application
            }
        }else if (inMenu && inWhichMenu == 1){ // * On est dans le menu des mondes ici
            Button[] worldBtns = {menu.btnMUn, menu.btnMDeux, menu.btnMTrois};
            int[] musicIndices = {1, 2, 0}; // On mettra les indices des musiques à mettre pour les différents mondes

            if (handleMenuClick(worldBtns, mouseX, mouseY, musicIndices)){

            } else if (!handleMenuClick(worldBtns, mouseX, mouseY, musicIndices)) {
                // Si aucun bouton de menu n'a été cliqué, vérifier le bouton de retour
                handleRetourClick(menu.btnRetour, mouseX, mouseY, inWhichMenu);
            }
        } else if (inMenu && inWhichMenu >= 2){ // * On est dans le menu des niveaux
            // Gérer le clic sur les boutons des niveaux
            Button[] levelBtns = {menu.btnLvl1, menu.btnLvl2, menu.btnLvl3, menu.btnLvl4, menu.btnLvl5, menu.btnLvl6, menu.btnLvl7, menu.btnLvl8, menu.btnLvl9, menu.btnLvl10};
            
            for (int i = 0; i < 10; i++) {
                if (levelBtns[i].isButtonClicked(mouseX, mouseY)) {
                    System.out.println("Niveau " + (i + 1) + " sélectionné.");
                    gameStarted = true; // Lance un niveau
                    inMenu = false; // Et sort du menu
                    break; // Sort de la boucle après avoir cliqué sur un bouton
                }
            }
            // Si aucun bouton de niveau n'a été cliqué, vérifier le bouton de retour
            handleRetourClick(menu.btnRetour, mouseX, mouseY, inWhichMenu);
        } else if (!gameStarted) {
            gameStarted = true;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
