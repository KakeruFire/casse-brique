package org.openjfx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

import javafx.scene.input.MouseEvent;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.media.MediaPlayer;

import javafx.scene.layout.VBox;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;

    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private double ballYSpeed = 1;
    private double ballXSpeed = 1;
    private int ballSize = 10;

    private boolean gameStarted = false;
    private boolean inMenu = true; // Pour permettre de commencer dans le menu

    private double scorbarHeight = 30 ;

    private Plateforme plateforme;

    // Initialisation du menu
    Menu menu;

    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];

    private Score sc = new Score();

    private Sound intro = new Sound();
    private Sound ost1 = new Sound();

    @Override
    public void start(Stage stage) throws Exception {
        // * Affectation des musiques
        intro.playSound(0);// ! MUSIQUE à gérer pour l'instant
        
        
        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

       /*  //Affichage du score sur la barre
        Text scoreText = new Text("Score: " + sc.getScore()) ;
        scoreText.setFont(Font.font(20));
        scoreText.setFill(Color.WHITE);

        //Barre de Score
        VBox scoreBox = new VBox(scoreText) ;
        scoreBox.setStyle("-fx-background-color: gray;"); // Couleur de fond de la barre
        scoreBox.setMinHeight(30); // Hauteur de la barre
        scoreBox.setAlignment(Pos.CENTER); // Centre le texte dans la barre
        */

        //Zone du jeu
        StackPane gamePane = new StackPane(canvas) ;

        //Saparation entre la zone de jeu 

        /*BorderPane root = new BorderPane() ;
        root.setTop (scoreBox) ;
        root.setCenter(gamePane);*/

        Scene scene = new Scene (gamePane, width, height) ;
        stage.setTitle("Breakout Menu");
        stage.setScene(scene) ;

        // Charger le meilleur score
        System.out.println("Meilleur score chargé: " + sc.loadScore());

        menu = new Menu(); // Affectation du menu

        canvas.setOnMouseClicked(this::handleMouseClick); // Gère les clics dans le menu
        canvas.setOnMouseMoved(e -> plateforme.setXPos(e.getX()));


        plateforme = new Plateforme(width / 2., height - 40, 100, 10); // les dimensions changent en fonction de la
                                                                       // taille de l'ecran

        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true; // Toutes les briques sont présentes au début
            }
        }

        stage.show();

        tl.play();

    }

    private void run(GraphicsContext gc) {
        if (inMenu) {
            menu.drawMenu(gc); // affiche le menu
            return ;
        } 
        if (gameStarted) {

            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
        
            ballXPos += ballXSpeed;
            ballYPos += ballYSpeed;
            
            //Dessine la balle
            gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
            
            //dessine les briques :
            drawBricks(gc) ;

            checkCollision() ;

            // Dessiner la plateforme
            plateforme.draw(gc);

            drawScorebar(gc);
        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            // ! Afficher le meilleur score
            gc.fillText("Meilleur Score: " + sc.getBestScore(), 120, 60); // Afficher le meilleur score
            // ! Afficher le meilleur score
            ballXPos = width / 2; // position de la balle au centre (a revoir si on change cela)
            ballYPos = height / 2;
        }
    }

    private void drawBricks(GraphicsContext gc) {
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j]) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5) + scorbarHeight;
                    gc.setFill(Color.BLUE);
                    gc.fillRect(brickX, brickY, brickWidth, brickHeight);
                }
            }
        }
    }

    private void checkCollision(){
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                if (bricks[i][j]) {
                    double brickX = j * (brickWidth + 5);
                    double brickY = i * (brickHeight + 5);

                    if (ballXPos + ballSize >= brickX &&
                            ballXPos <= brickX + brickWidth &&
                            ballYPos + ballSize >= brickY &&
                            ballYPos <= brickY + brickHeight) {

                        ballYSpeed = -ballYSpeed;
                        bricks[i][j] = false; //brique detruite
                        sc.setScore(sc.getScore() + 10); // le score se met a jours
                    }
                }
            }
        }

        if (plateforme.checkCollision(ballXPos, ballYPos, ballSize)) { // gere le rebond de la balle au moment de
                                                                       // contact avec la plateforme
            
            double maxBallSpeedX = 6;

            double relativeIntersectX = (ballXPos + ballSize /2) - (plateforme.getXPos() + plateforme.getWidth() / 2);

            double normalizedRelativeX = relativeIntersectX / (plateforme.getWidth() / 2);
            ballXSpeed = normalizedRelativeX * maxBallSpeedX;
            ballYSpeed = -ballYSpeed;
        }

        if (ballXPos <= 0 || ballXPos >= width - ballSize) {
            ballXSpeed = -ballXSpeed;
        }

        if (ballYPos <= 0) {
            ballYSpeed = -ballYSpeed;
        }

        if (ballYPos > plateforme.getYPos() + plateforme.getHeight()) { // echec du joueur quand la balle sort de la zone de jeu
            gameStarted = false;
            sc.onGameOver();// ! Actualisation du score
            resetGame();
        }
    }

    private void drawScorebar (GraphicsContext gc){

        gc.setFill(Color.GRAY);
        gc.fillRect(0,0, width, scorbarHeight);

        gc.setFill(Color.WHITE) ;
        gc.setFont(Font.font(20));
        gc.fillText("Best Score" + sc.getBestScore(), 10, 20);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Score: " + sc.getScore(), width / 2, 20);

         // Zone de pause à droite (fonctionnalité à implémenter plus tard)
        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Pause", width - 10, 20); 
    }

    private void resetGame() {
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true;
            }
        }
        sc.resetScore();
        ost1.stopSound();
        intro.playSound(0);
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
                intro.stopSound();
                ost1.loopSound(1); // TODO : à changer par rapport aux niveaux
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
            resetGame();
            gameStarted = true;
        }
    }

    public static void main(String[] args) {
        launch(args);

    }
}
