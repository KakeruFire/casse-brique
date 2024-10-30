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
    // ! Attention j'ai mis ces variables en public 
    public static boolean gameStarted = false;
    public static boolean inMenu = true; // On est dans le menu au début
    public static int inWhichMenu = 0; // Pour permettre de commencer dans le menu 
                                //(0:menu du début, 1: menu des mondes, 2:monde 1, 3:monde 2, 4:monde 3, 5: game over)
    public static boolean isGameOver = true; // Permet de savoir si le joueur a perdu ou pas
    public static int currentLvl = 1;
    private boolean[] lvlUnlocked;
    private int totalLvls = 30;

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
    private Score sc = new Score();
    private int scorbarHeight = 50;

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
        lvlUnlocked = new boolean[totalLvls];
        lvlUnlocked[0] = true; // 1er Niv est dévérouillé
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
            menu.drawLvlMenu(gc, lvlUnlocked); // affiche le menu des niveaux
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
     * Gère l'événement de clic de la souris en fonction du menu actuel affiché.
     * 
     * @param event L'événement de clic de la souris.
     * @author Catherine Lin
     */
    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu) {
            menu.handleClick(mouseX, mouseY);
        } else if (!gameStarted) {
            gameStarted = true;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
