package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.StartWithBalle;

import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.EventHandler;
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
    private boolean inMenu = true; // Pour permettre de commencer dans le menu

    // Initialisation de la balle
    private Balle balle;
    private StartWithBalle startballe;
    private int speedBall = 2;

    // Initialisation des briques
    int brickRows = Level.getBrickRows();
    int brickCols = Level.getBrickCols();
    double brickWidth = Brick.getBrickWidth();
    double brickHeight = Brick.getBrickHeight();
    Brick[][] allBrick = Brick.getAllBrick();
    int gap = Brick.getGap();

    long loop = 0;

    // Initialisation du score
    private Score sc = new Score();

    // Initialisation du son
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
        Level.allLevelInit();
        Brick.brickInit(1);

        stage.show();

        tl.play();
    }

    private void run(GraphicsContext gc) {
        if (inMenu) {
            menu.drawMenu(gc); // affiche le menu
        } else if (gameStarted) {
            gc.setFill(Color.PINK);
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE); // affiche le jeu
        }

        if (gameStarted) {

            loop++;
            gc.fillText("Score: " + sc.getScore(), width / 2, height / 2);

            balle.updatePosition(plateforme);
            balle.drawball(gc);

            Brick.display(gc);

            int checkNull = 0;
            // Collision des briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {

                        if (balle.isCollideWithBrick(allBrick[i][j])) {
                            balle.changeTrajectory(allBrick[i][j]);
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
            if (checkNull == Level.getBrickRows() * Level.getBrickCols() || plateforme.endgame(balle)) { // Si toutes
                                                                                                         // les briques
                                                                                                         // ont été
                                                                                                         // supprimées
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
            Balle.setIsstuck(true);
            StartWithBalle.setMove(false);
        }
        // Dessiner la plateforme
        
        plateforme.draw(gc);
    }

    private void resetGame() {
        Brick.brickInit(1);
        sc.resetScore();
        ost.playMusic(0);
        inMenu = true; // Quand le joueur perd, on retourne au menu
    }

    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu) {

            // JOUER
            if (menu.isPlayButtonClicked(mouseX, mouseY)) {
                inMenu = false; // ça quitte le menu
                gameStarted = true; // et lance le jeu
                ost.loopMusic(1); // TODO : à changer par rapport aux niveaux

            }
            // QUITTER
            else if (menu.isQuitButtonClicked(mouseX, mouseY)) {
                System.exit(0); // Quitter l'application
            }
            // PARAMETRES (jsp quoi mettre dedans, on se mettra d'accord)
            else if (menu.isSettingsButtonClicked(mouseX, mouseY)) {
                System.out.println("qqch");
            }
        } else if (!gameStarted) {
            gameStarted = true;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
