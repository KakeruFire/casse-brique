package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle;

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
    private static final int width = 1024;
    private static final int height = 768;

    // Initialisation de la plateforme
    private Plateforme joueur1;
    private Plateforme joueur2;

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
    private int speedBall = 3;

    // Initialisation des briques

    // ? private int brickRows = Levels.getBrickRows();
    // ? private int brickCols = Levels.getBrickCols();
    private Brick[][] allBrick = Brick.getAllBrick();
    // ?private int gap = Brick.getGap();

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
    joueur1 = new Plateforme(30, height / 2, 10, 100, "newplat.png");
    joueur2 = new Plateforme(width - 40, height / 2, 10, 100, "newplat.png");
    balle = new Balle(speedBall);
    balle.setPosX(width / 2);
    balle.setPosY(height / 2);

    // * Configuration des événements clavier
    Scene scene = new Scene(new StackPane(canvas));
    scene.setOnKeyPressed(e -> handleKeyPress(e));
    scene.setOnKeyReleased(e -> handleKeyRelease(e));

    // * Configuration de la fenêtre de jeu
    stage.setWidth(width);
    stage.setHeight(height);
    stage.setTitle("Cooking Brick");
    stage.setScene(scene);
    stage.setResizable(false);

    // * Assure que le canvas est prêt à recevoir les entrées de l'utilisateur
    canvas.requestFocus();

    // * Affichage de la fenêtre de jeu
    stage.show();

    // * Démarrage de la boucle de jeu
    tl.play();
}

// Variables pour le suivi des entrées clavier
private boolean upPressed1 = false, downPressed1 = false; // Joueur 1
private boolean upPressed2 = false, downPressed2 = false; // Joueur 2

private void handleKeyPress(KeyEvent e) {
    switch (e.getCode()) {
        case W: // Joueur 1 monte
            upPressed1 = true;
            break;
        case S: // Joueur 1 descend
            downPressed1 = true;
            break;
        case UP: // Joueur 2 monte
            upPressed2 = true;
            break;
        case DOWN: // Joueur 2 descend
            downPressed2 = true;
            break;
        default:
            break;
    }
}

private void handleKeyRelease(KeyEvent e) {
    switch (e.getCode()) {
        case W:
            upPressed1 = false;
            break;
        case S:
            downPressed1 = false;
            break;
        case UP:
            upPressed2 = false;
            break;
        case DOWN:
            downPressed2 = false;
            break;
        default:
            break;
    }
}

private void run(GraphicsContext gc) {
    // Effacer l'écran
    gc.setFill(Color.BLACK);
    gc.fillRect(0, 0, width, height);

    loop++;

    // Gérer les mouvements des plateformes
    if (upPressed1) joueur1.setPosY(joueur1.getPosY() - 5);
    if (downPressed1) joueur1.setPosY(joueur1.getPosY() + 5);
    if (upPressed2) joueur2.setPosY(joueur2.getPosY() - 5);
    if (downPressed2) joueur2.setPosY(joueur2.getPosY() + 5);

    // Mettre à jour la position de la balle
    balle.updatePosition(joueur1);
    balle.updatePosition(joueur2);

    // Dessiner les éléments
    balle.drawAnimation(gc, loop);
    balle.draw(gc);
    joueur1.draw(gc);
    joueur2.draw(gc);

    // Gérer les collisions
    CollisionManager.handlePlatformCollisionMulti(balle, joueur1, joueur2);
    CollisionManager.handleWallCollisions(balle, width);
}


    public static void main(String[] args) {
        launch(args);
    }

}