package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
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
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {
    private static BreakOut instance; // Singleton pour accéder à l'instance

    public BreakOut() {
        instance = this;
    }

    public static BreakOut getInstance() {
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
    private Plateforme plateforme;

    // Initialisation du NbDeVies
    private int NbDeVies = 3;

    public int getNbDeVies() {
        return NbDeVies;
    }

    public void setNbDeVies(int NbDeVies) {
        this.NbDeVies = NbDeVies;
    }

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
    private StartWithBalle startballe;
    private int speedBall = 2;

    // Initialisation des briques
    private int brickRows = Levels.getBrickRows();
    private int brickCols = Levels.getBrickCols();
    private Brick[][] allBrick = Brick.getAllBrick();
    private int gap = Brick.getGap();

    long loop = 0;// Compteur des tours de boucles du jeu lors d'une partie

    // Initialisation des attaques spéciales
    private FinalFlash finalFlash;
    // Initialisation du score
    private static Score sc = new Score(); // ! j'ai aussi mis la variable en static ici

    public static Score getScore() {
        return sc;
    }

    // Initialisation du son
    private static Sound ost = new Sound(); // ! static ici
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

    // * INITIALISATION DE LA SCÈNE ET DES COMPOSANTS DU JEU
    @Override
    public void start(Stage stage) throws Exception {
        // * Chargement et lecture de la musique d'ouverture
        ost.loopMusic(0); // Joue la musique d'intro ou du menu principal

        // * Création de la zone de dessin
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // * Création d'une boucle de jeu, exécutée toutes les 10 millisecondes
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        // * Chargement du meilleur score à partir d'un fichier ou d'une base de données
        System.out.println("Meilleur score chargé: " + sc.loadScore());

        // * Initialisation du menu principal
        menu = new Menu();

        // * Création de la plateforme contrôlée par le joueur
        plateforme = new Plateforme((width / 2), (height - 70), "newplat.png");

        // * Initialisation de la balle
        balle = new Balle(speedBall);
        startballe = new StartWithBalle();

        // * Initialisation de l'attaque spéciale
        finalFlash = new FinalFlash(plateforme);

        // * Gestion des clics de souris pour le menu principal
        if (inMenu) {
            canvas.setOnMouseClicked(this::handleMouseClick);
        } else if (gameStarted){
            canvas.setOnMouseClicked(this::handlePauseClick);
        }

        // * Déplacement de la plateforme en fonction de la position de la souris
        canvas.setOnMouseMoved(e -> plateforme.setPosX((int) e.getX() - plateforme.getWidth() / 2));

        // * Configuration de la fenêtre de jeu
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        // * Initialisation de la gestion des touches pour le lancement de la balle et
        // l'attaque spéciale
        canvas.setOnKeyPressed(e -> {
            if (!inMenu) {
                startballe.startBall(e); // Lancement de la balle uniquement en jeu
                if (!Balle.isStuck()) {
                    finalFlash.cPressed(e, plateforme);
                }
            }
        });

        // * Assure que le canvas est prêt à recevoir les entrées de l'utilisateur
        canvas.requestFocus();

        // * Initialisation des niveaux de jeu
        Levels.allLevelInit();

        // * Affichage de la fenêtre de jeu
        stage.show();

        // * Démarrage de la boucle de jeu
        tl.play();
    }

    private void run(GraphicsContext gc) {

        if (inMenu && inWhichMenu == 0) {
            menu.drawMenuPrinc(gc); // affiche le menu au début
        } else if (inMenu && inWhichMenu == 1) {
            menu.drawWorldMenu(gc); // affiche le menu des mondes
        } else if (inMenu && inWhichMenu >= 1 && inWhichMenu < 5) {
            menu.drawLvlMenu(gc, inWhichMenu); // affiche le menu des niveaux
        } else if (inMenu && inWhichMenu == 7){
            menu.drawBOSS(gc);
        } else if (inMenu && inWhichMenu == 5) {
            menu.drawGameOverMenu(gc, isGameOver); // affiche le menu GameOver
        } else if (gameStarted) {
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE); // affiche le jeu
        }
        if (gameStarted) {
            loop++;

            finalFlash.finalFlash(plateforme);
            if (finalFlash.isFinish()) {
                balle.updatePosition(plateforme);
            }

            // Dessiner de la balle, des briques et de la plateforme
            balle.draw(gc);
            Brick.display(gc);
            plateforme.draw(gc);
            drawScorebar(gc);
            menu.drawPauseButton(gc, width - 50, 10);
            
            if (finalFlash.isStart()) {
                finalFlash.drawHitbox(gc);
            }

            int checkNull = 0;
            // Collision des briques
            boolean ff = false;
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    Brick brick = allBrick[i][j];

                    if (brick != null && !brick.isDead()) {

                        if (!brick.isInvincible() && finalFlash.isCollide(brick)) {
                            ff = true;
                        }
                        if (balle.isCollideWithSprite(brick) || ff) {

                            balle.changeTrajectory(brick);
                            if (!brick.isInvincible()) {

                                brick.dicrease();
                                if (brick.getResistance() != 0) {

                                    brick.morph();

                                }
                                effect.playSound(1);
                                brick.setLoopStart(loop);
                                brick.setLoopStop(loop);

                                sc.setScore(sc.getScore() + 10);
                                // Augmenter le score
                            } else {
                                effect.playSound(5); // ! Discuter de la position de ce son
                            }
                        } else {
                            brick.isMoment();
                        }
                    } else {
                        checkNull++;

                    }
                    if (brick != null && brick.getResistance() == -1) {
                        checkNull++;
                    }
                    ff = false;
                }
            }

            if (checkNull == Levels.getBrickRows() * Levels.getBrickCols()) { // Si toutes
                                                                              // les
                                                                              // briques
                                                                              // ont été
                                                                              // supprimées
                gameStarted = false;
                resetGame(true);
            }

            if (plateforme.checkCollision(balle)) { // gère le rebond de la balle au moment du
                // contact avec la plateforme
                balle.reboundVertical();
            }

            if (balle.checkCollisionWithWallHori(width)) {
                balle.reboundHorizontal();
            }

            if (balle.checkCollisionWithWallVerti()) {
                balle.reboundVertical(); // Rebond vertical en haut de l'écran
            }

            if (balle.checkCollisionWithGround(plateforme)) {
                reloadLevel(balle, plateforme);

            }

        } else {
            balle.resetPosition(plateforme);
            // reset aussi le sens du mouvement !!!!
            Balle.setIsStuck(true);
            StartWithBalle.setIsMoving(false);
        }
    }

    private void drawScorebar(GraphicsContext gc) {
        sc.drawScorebar(gc, width, NbDeVies);
    }

    private void resetGame(boolean won) {
        GameManager.resetGame(sc, allBrick, won);
    }

    private void reloadLevel(Balle balle, Plateforme plat) {
        GameManager.reloadLevel(balle, plat, effect);
    }

    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu) {
            menu.handleClick(mouseX, mouseY);
        } else if (!gameStarted) {
            gameStarted = true;
            inMenu = false;
        }
    }

    public void handlePauseClick(MouseEvent event){
        double mouseX = event.getX();
        double mouseY = event.getY();

        // Si on est dans le jeu, on vérifie si le bouton Pause est cliqué
        if (!isPaused && gameStarted && sc.btnPause.isButtonClicked(mouseX, mouseY)) {
            isPaused = true; // Met le jeu en pause
            inMenu = true;
            gameStarted = false;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}
