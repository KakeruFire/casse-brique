package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle;
import org.openjfx.BrickMulti;
import org.openjfx.Main.BreakOut;
import org.openjfx.Main.CollisionManager;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MultiJoueur extends Application {
    private static MultiJoueur instance; // Singleton pour accéder à l'instance

    public MultiJoueur() {
        instance = this;
    }

    public static MultiJoueur getInstance() {
        return instance;
    }

    public long getLoop() {
        return loop;
    }

    public void setLoop(long loop) {
        this.loop = loop;
    }
    // * INITIALISATION DE TOUTES LES VARIABLES

    // Initialisation de l'écran
    private static final int width = BreakOut.getScreenWidth();
    private static final int height = BreakOut.getScreenHeight();

    // Initialisation de la plateforme
    private Controller joueur1;
    private Controller joueur2;

    private Canvas canvas;

    // Initialisation du menu
    Menu menu;
    private static boolean gameStarted = false;
    private static boolean inMenu = true; // On est dans le menu au début
    private static int inWhichMenu = 0; // Pour permettre de commencer dans le menu
    // (0:menu du début, 1: menu des mondes, 2:monde 1, 3:monde 2, 4:monde 3, 5:
    // game over)
    private static boolean isGameOver = true; // Permet de savoir si le joueur a perdu ou pas
    private static int currentLvl = 0;
    private static boolean isPaused = false; // Variable qui permet de 'stopper' le jeu (niveau) actuellement joué

    // Initialisation de la balle
    private Balle balle;
    private int speedBall = 1;

    // Initialisation des briques

    private int brickRows = LevelsMulti.getBrickRows();
    private int brickCols = LevelsMulti.getBrickCols();
    private BrickMulti[][] Bricks = BrickMulti.getBricks();
    private int gap = BrickMulti.getGap();

    long loop = 0;// Compteur des tours de boucles du jeu lors d'une partie

    // Initialisation des attaques spéciales
    private FinalFlash finalFlash;
    // Initialisation du score
    private static Score sc = new Score();

    public static Score getScore() {
        return sc;
    }

    public FinalFlash getFinalFlash() {
        return finalFlash;
    }

    // Initialisation du son
    private static Sound ost = new Sound();
    private static Sound effect = new Sound();

    public static int getScreenWidth() {
        return width;
    }

    public static int getScreenHeight() {
        return height;
    }

    // * Getter et Setter des variables utilisées dans Menu.java
    public static boolean getGameStarted() {
        return gameStarted;
    }

    public static void setGameStarted(boolean value) {
        gameStarted = value;
    }

    public static boolean getInMenu() {
        return inMenu;
    }

    public static void setInMenu(boolean value) {
        inMenu = value;
    }

    public static int getInWhichMenu() {
        return inWhichMenu;
    }

    public static void setInWhichMenu(int value) {
        inWhichMenu = value;
        Sound.playRightMusic(ost, effect);
    }

    public static boolean getIsGameOver() {
        return isGameOver;
    }

    public static void setIsGameOver(boolean value) {
        isGameOver = value;
    }

    public static int getCurrentLvl() {
        return currentLvl;
    }

    public static void setCurrentLvl(int value) {
        currentLvl = value;
    }

    public static Sound getOst() {
        return ost;
    }

    public static Sound getEffect() {
        return effect;
    }

    public static boolean getIsPaused() {
        return isPaused;
    }

    public static void setIsPaused(boolean value) {
        isPaused = value;
    }

    public Balle getBalle() {
        return balle;
    }

    public Plateforme getPlayer1() {
        return joueur1;
    }

    public Plateforme getPlayer2() {
        return joueur2;
    }

    // breakout/src/main/java/org/openjfx

    // * INITIALISATION DE LA SCÈNE ET DES COMPOSANTS DU JEU
    @Override
    public void start(Stage stage) throws Exception {
        // * Chargement et lecture de la musique d'ouverture
        ost.loopMusic(0); // Joue la musique d'intro ou du menu principal

        // * Création de la zone de dessin
        canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // * Création d'une boucle de jeu, exécutée toutes les 10 millisecondes
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        // * Initialisation des plateformes et de la balle
        joueur1 = new Controller(200, height / 2, 15, 100, "newplat.png");
        joueur2 = new Controller(width - 200, height / 2, 15, 100, "newplat.png");

        balle = new Balle(speedBall);
        balle.setVx(-speedBall);
        balle.setVy(-speedBall);

        // * Configuration des événements clavier
        Scene scene = new Scene(new StackPane(canvas));

        scene.setOnKeyPressed(e -> {
            joueur1.handleKeyPress(e, true);
            joueur2.handleKeyPress(e, false);
        });

        scene.setOnKeyReleased(e -> {
            joueur1.handleKeyRelease(e, true);
            joueur2.handleKeyRelease(e, false);
        });

        // * Configuration de la fenêtre de jeu
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(scene);
        stage.setResizable(false);

        // * Assure que le canvas est prêt à recevoir les entrées de l'utilisateur
        canvas.requestFocus();

        int totalLevels = 1;

        // Initialisation des niveaux
        LevelsMulti.initLevels(totalLevels);

        LevelsMulti.levelInit(LevelsMulti.tableauInitMulti());

        // * Affichage de la fenêtre de jeu
        stage.show();

        // * Démarrage de la boucle de jeu
        tl.play();
    }

    private void run(GraphicsContext gc) {

        // Effacer l'écran
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);

        loop++;
        BrickMulti.display(gc);
        // Gérer les mouvements des plateformes
        joueur1.updatePosController();
        joueur2.updatePosController();

        // Mettre à jour la position de la balle
        balle.updatePosition(joueur1, true);
        balle.updatePosition(joueur2, true);

        // Dessiner les éléments

        balle.drawAnimation(gc, loop);
        balle.draw(gc);
        joueur1.draw(gc);
        joueur2.draw(gc);

        // Collision mur

        if (balle.getPosY() + balle.getHeight() >= BreakOut.getScreenHeight()) {
            balle.setVy(-balle.getVy());
        }
        CollisionManager.handleWallCollisions(balle);
        if (balle.isCollide(joueur1)) {
            // System.out.println("Test");
        }
        joueur1.collision(balle, isPaused);
        joueur2.collision(balle, isPaused);
        /*
         * joueur1.collision(balle, true);
         * joueur2.collision(balle, false);
         */
    }

    public static void main(String[] args) {
        launch(args);
    }

}