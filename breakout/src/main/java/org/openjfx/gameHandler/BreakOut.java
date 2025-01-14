package org.openjfx.gameHandler;

import org.openjfx.Levels;
import org.openjfx.Score;
import org.openjfx.ScoreBar;
import org.openjfx.Sound;
import org.openjfx.Multiplayer.MultiJoueur;
import org.openjfx.Multiplayer.ScoreMulti;
import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.Sprites.ProgressBar;
import org.openjfx.Sprites.Sprite;
import org.openjfx.Phase2.BFPhase2;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.openjfx.Sprites.Balle;
import org.openjfx.Sprites.StartWithBalle;
import org.openjfx.gamemanager.GameManager;
import org.openjfx.menu.Menu;
import org.openjfx.menu.GameOverMenu;
import org.openjfx.menu.LvlMenu;
import org.openjfx.menu.WorldMenu;
import org.openjfx.menu.PauseMenu;
import org.openjfx.menu.MainMenu;

import javafx.scene.input.MouseEvent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    // * INITIALISATION DE TOUTES LES VARIABLES

    // Initialisation de l'écran
    private static final int WIDTH = 1024;
    private static final int HEIGHT = 768;

    // Initialisation de la plateforme
    private static Plateforme plateforme;
    // ! private IAPlateforme ia;

    // Initialisation du NbDeVies
    private static int NbDeVies = 3;

    private Canvas canvas;

    // Initialisation du menu
    private static boolean gameStarted = false;
    private static boolean inMenu = true; // On est dans le menu au début
    private static int inWhichMenu = 0; // Pour permettre de commencer dans le menu
    // (0:menu du début, 1: menu des mondes, 2:monde 1, 3:monde 2, 4:monde 3, 5:
    // game over)
    private static boolean isGameOver = true; // Permet de savoir si le joueur a perdu ou pas
    private static int currentLvl = 0;
    private static boolean isPaused = false; // Variable qui permet de 'stopper' le jeu (niveau) actuellement joué
    private static boolean bossFight = false; // Si on est dans le combat de boss
    private static boolean bossSpace = false; // Si on gagne le combat de boss, on passe au space shooter
    private static boolean multiplayer = false;

    private static ArrayList<PowerUp> activePowerUps = new ArrayList<>();

    // Initialisation de la balle
    private static Balle balle;
    private static StartWithBalle startballe;
    private static int speedBall = 2;

    private static long loop = 0;// Compteur des tours de boucles du jeu lors d'une partie

    // Initialisation des attaques spéciales
    private static FinalFlash finalFlash;
    public static ProgressBar progress = new ProgressBar();

    // Initialisation du score
    private static Score sc = new Score();
    private static ScoreBar scoreBar = new ScoreBar(sc);

    // Initialisation du score pour le multi
    private static ScoreMulti scoreMulti = ScoreMulti.getInstance();

    private static Sprite backgroundManager;

    // Initialisation du son
    private static Sound ost = new Sound();
    private static Sound effect = new Sound();

    public static void setInWhichMenu(int value) {
        inWhichMenu = value;
        switch (value) {
            case 0: // Menu principal
                backgroundManager.setImage("backgrounds/background1.png");
                break;
            case 1: // Menu des mondes
                backgroundManager.setImage("backgrounds/Menu.png");
                break;
            case 2: // Monde 1
                backgroundManager.setImage("backgrounds/world1.png");
                break;
            case 3: // Monde 2
                backgroundManager.setImage("backgrounds/world2.png");
                break;
            case 4: // Monde 3
                backgroundManager.setImage("backgrounds/world3.png");
                break;
        }
        Sound.playRightMusic(ost, effect);
    }

    public static void main(String[] args) {
        launch(args);
    }

    // * INITIALISATION DE LA SCÈNE ET DES COMPOSANTS DU JEU
    @Override
    public void start(Stage stage) throws Exception {
        // * Chargement et lecture de la musique d'ouverture
        ost.loopMusic(0); // Joue la musique d'intro ou du menu principal

        // * Création de la zone de dessin
        canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        backgroundManager = new Sprite(0, 0, WIDTH, HEIGHT, "backgrounds/background1.png");

        // * Création d'une boucle de jeu, exécutée toutes les 10 millisecondes
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        // * Création de la plateforme contrôlée par le joueur
        plateforme = new Plateforme((WIDTH / 2), (HEIGHT - 70), "plateform.png");

        // * Initialisation de la balle
        balle = new Balle(speedBall);
        startballe = new StartWithBalle();

        // * Initialisation de l'attaque spéciale
        finalFlash = new FinalFlash(plateforme);

        // * Gestion des clics de souris pour le menu principal
        if (inMenu) {
            canvas.setOnMouseClicked(BreakOut::handleMouseClick);
        }
        // Déplacement du joueur de la phase 2 du combat de boss selon le curseur de la
        // souris
        canvas.setOnMouseMoved(e -> {
            if (!isPaused && bossSpace) {
                BFPhase2.getPlayer().setPosX((int) e.getX() - BFPhase2.getPlayer().getWidth() / 2);
                BFPhase2.getPlayer().setPosY((int) e.getY() - BFPhase2.getPlayer().getHeight() / 2);
            }
        });

        // * Configuration de la fenêtre de jeu
        stage.setWidth(WIDTH);
        stage.setHeight(HEIGHT);
        stage.setTitle("Cooking Brick");
        try {
            Image icon = new Image(
                    Files.newInputStream(Paths.get("src/main/resources/org/openjfx/Images/CookingBrickLogo.png")));
            stage.getIcons().add(icon);
        } catch (Exception e) {
            System.out.println("Erreur lors du chargement de l'icône : " + e.getMessage());
            e.printStackTrace();
        }

        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        // * Initialisation de la gestion des touches pour le lancement de la balle et
        // l'attaque spéciale
        canvas.setOnKeyPressed(e -> {
            if (!inMenu) {
                if (multiplayer) {
                    MultiJoueur.getPlayer1().handleKeyPress(e, true);
                    MultiJoueur.getPlayer2().handleKeyPress(e, false);
                } else if (isBossSpace()) {
                    BFPhase2.handlePause(e);
                } else {
                    plateforme.handleKeyPressed(e);
                    if (!Balle.isStuck() && progress.isFull() && (WorldMenu.getInWhichWorld() == 2 || bossFight)) {
                        finalFlash.cPressed(e, plateforme);
                    }
                }
                startballe.startBall(e); // Lancement de la balle uniquement en jeu
            }
        });
        canvas.setOnKeyReleased(e -> {
            if (!inMenu) {
                if (multiplayer) {
                    MultiJoueur.getPlayer1().handleKeyRelease(e, true);
                    MultiJoueur.getPlayer2().handleKeyRelease(e, false);
                } else {
                    plateforme.handleKeyRelease(e);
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
        if (inMenu && inWhichMenu >= 0 && inWhichMenu < 5) {
            backgroundManager.draw(gc);
        }
        if (inMenu && inWhichMenu == 0) {
            MainMenu.drawMenuPrinc(gc); // affiche le menu au début
        } else if (inMenu && inWhichMenu == 1) {
            WorldMenu.drawWorldMenu(gc); // affiche le menu des mondes
        } else if (inMenu && inWhichMenu >= 1 && inWhichMenu < 5) {
            LvlMenu.drawLvlMenu(gc, getInWhichMenu()); // affiche le menu des niveaux
        } else if (gameStarted) {
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, WIDTH, HEIGHT);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE); // affiche le jeu
        }

        if (gameStarted) {

            loop++;

            if ((WorldMenu.getInWhichWorld() == 2 || bossFight) && !isPaused) {
                finalFlash.finalFlash();
                if (finalFlash.isFinish()) {
                    balle.updatePosition(plateforme, false);
                }
            } else {
                if (!isPaused) {
                    balle.updatePosition(plateforme, multiplayer);
                }

            }
            if (bossFight) {
                if (BFPhase1.bossFight(gc)) {
                    resetGame(true);
                }
            } else if (bossSpace) {
                BFPhase2.bossFight(gc);
            } else if (multiplayer) {
                MultiJoueur.run(gc);
            } else {
                Brick.display(gc);
                PowerUp.updatePowerUps(gc);
            }

            // Dessiner de la balle, des briques et de la plateforme
            if (!bossSpace) {
                if (!Balle.isStuck() && !isPaused) {
                    balle.drawAnimation(gc, loop);
                } else {
                    balle.draw(gc);
                }
                if (!multiplayer) {
                    plateforme.draw(gc);
                }
            }
            if (!bossSpace || !multiplayer) {
                if (finalFlash.isStart()) {
                    if (!isPaused) {
                        finalFlash.drawAnimation(gc, loop);
                    } else {
                        finalFlash.draw(gc);
                    }
                }
            }
            drawScorebar(gc);
            PauseMenu.drawPauseButton(gc, WIDTH - 30, 10);
            if (WorldMenu.getInWhichWorld() == 2 || bossFight) {
                progress.draw(gc);
            }
            if (isPaused) {
                PauseMenu.drawPauseMenu(gc);
            } else {
                plateforme.move(balle); // déplacement de la plateforme
                // Gérer les collisions
                if (!bossSpace) {
                    if (!multiplayer) {
                        CollisionManager.handlePlatformCollision();
                        CollisionManager.handleGroundCollision();
                    }
                    CollisionManager.handleBrickCollisions();
                    CollisionManager.handleWallCollisions();
                }
            }
            if (inMenu && inWhichMenu == 5) {
                GameManager.pauseGame();
                GameOverMenu.drawGameOverMenu(gc, isGameOver); // affiche le menu GameOver
            }

        } else {
            balle.resetPosition(plateforme);
            // reset aussi le sens du mouvement !!!!
            Balle.setIsStuck(true);
            StartWithBalle.setIsMoving(false);
        }
    }

    private static void drawScorebar(GraphicsContext gc) {
        if (multiplayer) {
            ScoreMulti scoreMulti = ScoreMulti.getInstance();
            ScoreBar.drawMultiplayerScoreBar(gc, WIDTH,
                    scoreMulti.getScoreJoueur1(),
                    scoreMulti.getScoreJoueur2(),
                    scoreMulti.getRemainingTime());
        
        } else if (bossFight) {
            ScoreBar scoreBar = new ScoreBar(sc);
            scoreBar.drawScorebar(gc, WIDTH, NbDeVies, false);
        } else {
            ScoreBar scoreBar = new ScoreBar(sc);
            scoreBar.drawScorebar(gc, WIDTH, NbDeVies, WorldMenu.getInWhichWorld() != 3);
        }
    }

    public static void resetGame(boolean won) {
        GameManager.resetGame(won);
    }

    public static void reloadLevel(boolean lose) {
        GameManager.reloadLevel(lose);
    }

    public static void perteDeVies() {
        NbDeVies--;
        if (NbDeVies <= 0) {
            resetGame(false);
        }
    }

    private static void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        // Si on est dans le jeu, on vérifie si le bouton Pause est cliqué
        if (!isPaused && gameStarted && PauseMenu.getBtnPause().isButtonClicked(mouseX, mouseY)) {
            isPaused = true; // Met le jeu en pause
            inMenu = true;
            inWhichMenu = 6;
        }
        if (inMenu) {
            Menu.handleClick(mouseX, mouseY);
        } else if (!gameStarted) {
            gameStarted = true;
            inMenu = false;
        }
    }

    public static void spawnPowerUp(PowerUp powerup) {
        activePowerUps.add(powerup);
    }

    // * Getter et Setter des variables utilisées dans Menu.java

    public static Score getScore() {
        return sc;
    }

    public static ScoreBar getScoreBar() {
        return scoreBar;
    }

    public static ScoreMulti getScoreMulti() {
        return scoreMulti;
    }

    public static int getSpeedBall() {
        return speedBall;
    }

    public static int getNbDeVies() {
        return NbDeVies;
    }

    public static long getLoop() {
        return loop;
    }

    public static void setLoop(long nloop) {
        loop = nloop;
    }

    public static void setNbDeVies(int NbDeVie) {
        NbDeVies = NbDeVie;
    }

    public static void resetNbDeVies() {
        NbDeVies = 3;
    }

    public static int getScreenWidth() {
        return WIDTH;
    }

    public static int getScreenHeight() {
        return HEIGHT;
    }

    public static List<PowerUp> getActivePowerUps() {
        return activePowerUps;
    }

    public static ProgressBar getProgress() {
        return progress;
    }

    public Plateforme getPlateforme() {
        return plateforme;
    }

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

    public static void setMultiplayer(boolean multiplayer) {
        BreakOut.multiplayer = multiplayer;
    }

    public static boolean isMultiplayer() {
        return multiplayer;
    }

    public static FinalFlash getFinalFlash() {
        return finalFlash;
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

    public static Balle getBall() {
        return balle;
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

    public static Plateforme getPlat() {
        return plateforme;
    }

    public static void setBossFight(boolean bossFight) {
        BreakOut.bossFight = bossFight;
    }

    public static boolean isBossFight() {
        return bossFight;
    }

    public static boolean isBossSpace() {
        return bossSpace;
    }

    public static void setBossSpace(boolean bossSpace) {
        BreakOut.bossSpace = bossSpace;
    }

}
