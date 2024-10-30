package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Button;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.StartWithBalle;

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
    private int inWhichMenu = 0; // Pour permettre de commencer dans le menu 
                                //(0:menu du début, 1: menu des mondes, 2:monde 1, 3:monde 2, 4:monde 3, 5: game over)
    private boolean isGameOver = true; // Permet de savoir si le joueur a perdu ou pas
    private int currentLvl = 1;
    private boolean[] levelUnlocked;
    private int totalLevels = 30;

    // Initialisation de la balle
    private Balle balle;
    private StartWithBalle startballe;
    private int speedBall = 2;

    // Initialisation des briques
    int brickRows = Levels.getBrickRows();
    int brickCols = Levels.getBrickCols();
    Brick[][] allBrick = Brick.getAllBrick();
    int gap = Brick.getGap();

    long loop = 0;

    // Initialisation du score
    // Initialisation du score
    private Score sc = new Score();
    private int scorbarHeight = 50;

    // Initialisation du son
    // Initialisation du son
    private Sound ost = new Sound();

    // ? POURQUOI CES GETTERS?
    public static int getScreenWidth() {
        return width;
    }

    public static int getScreenHeight() {
        return height;
    }

    public void initLevels(){
        levelUnlocked = new boolean[totalLevels];
        levelUnlocked[0] = true; // 1er Niv est dévérouillé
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

        plateforme = new Plateforme((width / 2), (height - 70), "newplat.png"); // les dimensions changent en fonction
                                                                                // de la taille de l'ecran
        balle = new Balle(speedBall);
        startballe = new StartWithBalle();

        if (inMenu) {
            canvas.setOnMouseClicked(this::handleMouseClick); // Gère les clics dans le menu
        }
        canvas.setOnMouseMoved(e -> plateforme.setPosX((int) e.getX() - plateforme.getWidth() / 2));

        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        // Instanciation de Key avec la balle
        canvas.setOnKeyPressed(e -> {
            if (!inMenu) {
                startballe.startball(e); // Lancement de la balle uniquement en jeu
            }
        });

        stage.setScene(new Scene(new StackPane(canvas)));
        canvas.requestFocus(); // Force le focus sur le canvas


        // Brick init()
        Levels.allLevelInit();
        Brick.brickInit(0);

        stage.show();

        tl.play();
    }

    private void run(GraphicsContext gc) {
        if (inMenu && inWhichMenu == 0) {
            menu.drawMenuPrinc(gc); // affiche le menu au début
        } else if (inMenu && inWhichMenu == 1) {
            menu.drawWorldMenu(gc); // affiche le menu des mondes
        } else if (inMenu && inWhichMenu >= 1 && inWhichMenu > 5) {
            menu.drawLvlMenu(gc); // affiche le menu des niveaux
        }else if (inMenu && inWhichMenu == 5) {
            menu.drawGameOverMenu(gc, isGameOver); // affiche le menu GameOver
        }else if(gameStarted) {
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE); // affiche le jeu
        }
        if (gameStarted) {
            loop++;

            balle.updatePosition(plateforme);

            drawScorebar(gc);

            // Dessiner de la balle, des briques et de la plateforme
            balle.drawball(gc);
            Brick.display(gc);
            plateforme.draw(gc);

            int checkNull = 0;
            // Collision des briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    Brick brick = allBrick[i][j];
                    if (brick != null && !brick.isDead()) {
                        // ! Vers ici à peu près il y avait le +50 de la barre de score
                        if (balle.isCollideWithSprite(brick)) {
                            balle.changeTrajectory(brick);
                            
                            if (!brick.isInvincible()) {
                                brick.dicrease();
                                if (brick.getResistance() != 0) {
                                    brick.morph();
                                }
                                brick.setLoopStart(loop);
                                brick.setLoopStop(loop);

                                sc.setScore(sc.getScore() + 10);
                                ; // Augmenter le score
                            }
                        } else {
                            brick.isMoment();
                        }
                    } else {
                        checkNull++;
                    }
                    if (brick != null && brick.getResistance() == -1)
                        checkNull++;
                }
            }

            if (checkNull == Levels.getBrickRows() * Levels.getBrickCols() || plateforme.endgame(balle)) { // Si toutes
                                                                                                           // les
                                                                                                           // briques
                                                                                                           // ont été
                                                                                                           // supprimées
                gameStarted = false;
                sc.onGameOver();// ! Actualisation du score
                resetGame(false); // Le joueur a gagné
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
                resetGame(true); // Le joueur a perdu

            }

        } else {
            balle.resetPosition();
            // reset aussi le sens du mouvement !!!!
            Balle.setIsstuck(true);
        }
    }

    private void drawScorebar(GraphicsContext gc) {
        // Modifie la hauteur de la barre de score (ici, 20 pixels de hauteur)
        double scorebarY = 20;

        // Dessine une barre grise plus basse
        gc.setFill(Color.GRAY);
        gc.fillRect(0, scorebarY, width, scorbarHeight);

        // Détermine la position verticale pour centrer le texte dans la barre de score
        double textY = scorebarY + (scorbarHeight / 2) + 5; // Ajuste 5 pour centrer verticalement

        // Affiche le meilleur score à gauche
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Best Score: " + sc.getBestScore(), 10, textY); // Décale aussi le texte

        // Affiche le score actuel au centre
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Score: " + sc.getScore(), width / 2, textY);

        // Affiche "Pause" à droite
        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Pause", width - 10, textY);
    }

    private void resetGame(boolean gO) {
        Brick.brickInit(0);
        sc.resetScore();
        loop = 0;
        ost.playMusic(0);
        inMenu = true;
        inWhichMenu = 5; // On est dans le menu GameOver
        isGameOver = gO;
    }

    /**
    * Gère le clic sur le bouton de retour pour naviguer dans le menu.
    * 
    * @param btnRetour  Le bouton de retour.
    * @param mouseX     La position X du clic de la souris.
    * @param mouseY     La position Y du clic de la souris.
    * @param menuIndex  L'indice du menu actuel pour revenir en arrière.
    * @author Catherine Lin
    */
    private void handleRetourClick(Button btnRetour, double mouseX, double mouseY, int menuIndex) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            inWhichMenu -= menu.retour(mouseX, mouseY, menuIndex); // Revenir en arrière dans le menu
        }
    }

    /**
    * Gère l'événement de clic de la souris en fonction du menu actuel affiché.
    * 
    * @param event  L'événement de clic de la souris.
    * @author Catherine Lin
    */
    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu) {
            switch (inWhichMenu) {
                case 0 -> handleMenuPrinc(mouseX, mouseY);
                case 1 -> handleWorldMenu(mouseX, mouseY);
                case 5 -> handleGameOverMenu(mouseX, mouseY);
                default -> handleLvlMenu(mouseX, mouseY);
            }
        } else if (!gameStarted) {
            gameStarted = true;
        }
    }

    /**
    * Gère les clics dans le menu principal pour démarrer le jeu ou quitter l'application.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    * @author Catherine Lin
    */
    private void handleMenuPrinc(double mouseX, double mouseY) {
        if (menu.btnPlay.isButtonClicked(mouseX, mouseY)) {
            inWhichMenu = 1;
        } else if (menu.btnQuit.isButtonClicked(mouseX, mouseY)) {
            System.exit(0);
        }
    }

    /**
    * Gère les clics dans le menu des mondes pour naviguer entre différents mondes du jeu.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    * @author Catherine Lin
    */
    private void handleWorldMenu(double mouseX, double mouseY) {
        Button[] worldBtns = {menu.btnMUn, menu.btnMDeux, menu.btnMTrois};

        for (int i = 0; i < worldBtns.length; i++) {
            if (worldBtns[i].isButtonClicked(mouseX, mouseY)) {
                inWhichMenu += i + 1;
            }
        }
        handleRetourClick(menu.btnRetour, mouseX, mouseY, 1);
    }

    /**
    * Gère les clics dans le menu des niveaux pour sélectionner et lancer un niveau de jeu.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    * @author Catherine Lin
    */
    private void handleLvlMenu(double mouseX, double mouseY) {
        Button[] lvlBtns = menu.lvlBtns;
        for (int i = 0; i < levelBtns.length; i++) {
            if (lvlBtns[i].isButtonClicked(mouseX, mouseY)) {
                currentLvl = i + 1;
                Brick.brickInit(i);
                gameStarted = true;
                inMenu = false;
                return;
            }
        }
        handleRetourClick(menu.btnRetour, mouseX, mouseY, inWhichMenu);
    }

    /**
    * Gère les clics dans le menu Game Over pour redémarrer le niveau, revenir au menu principal
    * ou aller au niveau suivant.
    * 
    * @param mouseX  La position X du clic de la souris.
    * @param mouseY  La position Y du clic de la souris.
    * @author Catherine Lin
    */
    private void handleGameOverMenu(double mouseX, double mouseY) {
        if (menu.btnRetry.isButtonClicked(mouseX, mouseY)) {
            Brick.brickInit(currentLvl);
            inMenu = false;
            gameStarted = true;
        } else if (menu.btnMenuPrinc.isButtonClicked(mouseX, mouseY)) {
            inWhichMenu = 0;
            inMenu = true;
        } else if (!isGameOver && menu.btnLvlSuiv.isButtonClicked(mouseX, mouseY)) {
            currentLvl++;
            Brick.brickInit(currentLvl);
            inMenu = false;
            gameStarted = true;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
