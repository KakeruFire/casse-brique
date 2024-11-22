package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.StartWithBalle;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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
import javafx.stage.Stage;
import javafx.util.Duration;
import org.openjfx.Controler;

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

        // * Chargement du meilleur score à partir d'un fichier ou d'une base de données
        System.out.println("Meilleur score chargé: " + sc.loadScore());

        // * Initialisation du menu principal
        menu = new Menu();

        // * Création de la plateforme contrôlée par le joueur
        joueur1 = new Plateforme(30, height / 2, 10, 100, "newplat.png");
        joueur2 = new Plateforme(height / 2, 30, 10, 100, "newplat.png");

        // * Initialisation de la balle
        balle = new Balle(speedBall);
        balle.setPosX(width / 2);
        balle.setPosY(height / 2);

        // * Configuration des événements clavier pour les plateformes
        canvas.setOnKeyPressed(e -> keyPressed(e));
        canvas.setOnKeyReleased(e -> keyReleased(e));

        // * Configuration de la fenêtre de jeu
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        // * Assure que le canvas est prêt à recevoir les entrées de l'utilisateur
        canvas.requestFocus();

        // * Affichage de la fenêtre de jeu
        stage.show();

        // * Démarrage de la boucle de jeu
        tl.play();
    }

    private void run(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));

        loop++;
        if (!isPaused) {
            balle.updatePosition(joueur1);
            balle.updatePosition(joueur2);
        }

        balle.drawAnimation(gc, loop);
        balle.draw(gc);

        Brick.display(gc);
        joueur1.draw(gc);
        joueur2.draw(gc);

        CollisionManager.handleBrickCollisions(balle, allBrick, finalFlash, loop, sc, effect);
        CollisionManager.handlePlatformCollision(balle, joueur1);
        CollisionManager.handlePlatformCollision(balle, joueur2);
        CollisionManager.handleWallCollisions(balle, width);
        CollisionManager.handleGroundCollision(balle, joueur1);
        CollisionManager.handleGroundCollision(balle, joueur2);
    }

    public static void main(String[] args) {
        launch(args);
    }

    private boolean up1, down1, z, s; // Variables pour contrôler les plateformes

    public void keyPressed(KeyEvent e) {
        KeyCode key = e.getCode();

        // Contrôles pour les touches directionnelles et Z/S pour les plateformes
        if (key == KeyCode.KP_UP || key == KeyCode.UP) {
            up1 = true; // Le joueur 1 veut déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.KP_DOWN || key == KeyCode.DOWN) {
            down1 = true; // Le joueur 1 veut déplacer sa plateforme vers le bas
        }

        if (key == KeyCode.Z) {
            z = true; // Le joueur 2 veut déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.S) {
            s = true; // Le joueur 2 veut déplacer sa plateforme vers le bas
        }
    }

    public void keyReleased(KeyEvent e) {
        KeyCode key = e.getCode();

        // Contrôles pour les touches directionnelles et Z/S pour les plateformes
        if (key == KeyCode.KP_UP || key == KeyCode.UP) {
            up1 = false; // Le joueur 1 arrête de déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.KP_DOWN || key == KeyCode.DOWN) {
            down1 = false; // Le joueur 1 arrête de déplacer sa plateforme vers le bas
        }

        if (key == KeyCode.Z) {
            z = false; // Le joueur 2 arrête de déplacer sa plateforme vers le haut
        }
        if (key == KeyCode.S) {
            s = false; // Le joueur 2 arrête de déplacer sa plateforme vers le bas
        }
    }

    private void updatePlayer1(Plateforme plateforme) {
        if (up1) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le haut
        }
        if (down1) {
            plateforme.setPosY(plateforme.getPosY() + 5); // Déplacer la plateforme vers le bas
        }

        // Limites de la plateforme
        if (plateforme.getPosY() < 0) {
            plateforme.setPosY(0); // Limite le mouvement vers le haut
        }
        if (plateforme.getPosY() + plateforme.getHeight() > height) {
            plateforme.setPosY(height - plateforme.getHeight()); // Limite le mouvement vers le bas
        }
    }

    private void updatePlayer2(Plateforme plateforme) {
        if (z) {
            plateforme.setPosY(plateforme.getPosY() - 5); // Déplacer la plateforme vers le haut
        }
        if (s) {
            plateforme.setPosY(plateforme.getPosY() + 5); // Déplacer la plateforme vers le bas
        }

        // Limites de la plateforme
        if (plateforme.getPosY() < 0) {
            plateforme.setPosY(0); // Limite le mouvement vers le haut
        }
        if (plateforme.getPosY() + plateforme.getHeight() > height) {
            plateforme.setPosY(height - plateforme.getHeight()); // Limite le mouvement vers le bas
        }
    }

    private void updatePlatforms() {
        updatePlayer1(joueur1);
        updatePlayer2(joueur2);
    }

}