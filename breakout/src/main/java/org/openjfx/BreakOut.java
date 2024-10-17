package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
//import org.openjfx.Sprites.Balle; //retravailler la class balle avant de réutiliser l'importation

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.media.MediaPlayer;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;

    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private int ballYSpeed = 3;
    private int ballXSpeed = 3;
    //private int speedBall = 3;
    private int ballSize = 15;
    private boolean gameStarted = false;
    private Plateforme plateforme;
    //private Balle balle;

    // Brick
    int brickRows = Level.getBrickRows();
    int brickCols = Level.getBrickCols();
    double brickWidth = Brick.getBrickWidth();
    double brickHeight = Brick.getBrickHeight();
    Brick[][] allBrick = Brick.getAllBrick();
    int gap = Brick.getGap();

    private int score = 0;

    private int bestScore = 0;

    public int loadScore() {
        int score = 0; // Valeur par défaut

        try (BufferedReader reader = new BufferedReader(new FileReader("Score/highscore.txt"))) {
            String line = reader.readLine(); // Lire la première ligne du fichier
            if (line != null) {
                score = Integer.parseInt(line); // Convertir la ligne en entier
            }
        } catch (IOException e) {
            e.printStackTrace(); // Affiche l'erreur si le fichier n'est pas accessible
        } catch (NumberFormatException e) {
            System.err.println("Erreur: Le contenu du fichier n'est pas un nombre valide.");
        }

        return score; // Retourner le meilleur score (ou 0 si le fichier n'existe pas ou est vide)
    }

    public void saveScore(int score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Score/highscore.txt"))) {
            writer.write(String.valueOf(score)); // Écrire le score
            writer.newLine(); // Nouvelle ligne
        } catch (IOException e) {
            e.printStackTrace(); // Afficher l'erreur
        }
    }

    MediaPlayer mediaPlayer;

    public void music() {
        String s = "audio/FarawayHolyLand.wav";
        Media h = new Media(Paths.get(s).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.play();
    }

    @Override
    public void start(Stage stage) throws Exception {

        music(); // ! MUSIQUE à gérer pour l'instant

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
        tl.setCycleCount(Timeline.INDEFINITE);

        GraphicsContext score = canvas.getGraphicsContext2D();
        Timeline tlScore = new Timeline(new KeyFrame(Duration.millis(10), e -> run(score)));

        bestScore = loadScore(); // Charger le meilleur score
        System.out.println("Meilleur score chargé: " + bestScore);

        canvas.setOnMouseMoved(e -> plateforme.setPosX(e.getX()));
        canvas.setOnMouseClicked(e -> gameStarted = true);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));

        plateforme = new Plateforme(width / 2., height - 40, "plateform.png"); // les dimensions changent en fonction de
                                                                               // la taille de l'ecran
        //balle = new Balle(speedBall, 1, 4);

        // height - 40

        // Brick init()
        Level.allLevelInit();
        Brick.brickInit(0);

        stage.show();

        tl.play();

    }

    // Boucle du jeu?
    private void run(GraphicsContext gc) {
        // black background: TODO add better graphics using layers.
        gc.setFill(Color.PINK);
        gc.fillRect(0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setFill(Color.WHITE); // affiche le jeu

        if (gameStarted) {
            gc.fillText("Score: " + score, width / 2, height / 2);

            ballXPos += ballXSpeed;
            ballYPos += ballYSpeed;
            gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
            //balle.updatePosition(2);
            //balle.draw(gc);
            Brick.display(gc);
            // Collision des briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {
                        double brickX = j * (brickWidth + gap) + 5;
                        double brickY = i * (brickHeight + gap) + brickHeight;

                        boolean collisionX = ballXPos + ballSize >= brickX && ballXPos <= brickX + brickWidth; // Sur la
                                                                                                               // largeur
                        boolean collisionY = ballYPos + ballSize >= brickY && ballYPos <= brickY + brickHeight; // Sur
                        // la
                        // longueur

                        if (collisionX && collisionY) {
                            // Vérifie si la collision provient du côté horizontal
                            if (ballXPos + ballSize - ballXSpeed < brickX
                                    || ballXPos - ballXSpeed > brickX + brickWidth) {
                                ballXSpeed = -ballXSpeed; // Inverser la direction horizontale
                            } else {
                                ballYSpeed = -ballYSpeed; // Inverser la direction verticale
                                // balle.reboundVerticale()
                            }

                            /*
                             * if (balle.checkCollisionWithBrique(allBrick[i][j], brickX, brickY,
                             * brickWidth, brickHeight)) {
                             * 
                             * if (balle.checkCollisionBrickX(brickX, brickWidth)) {
                             * balle.reboundHorizontal();
                             * } else {
                             * balle.reboundVertical();
                             * }
                             */

                            // Sinon, la collision est verticale

                            allBrick[i][j].dicrease();
                            if (allBrick[i][j].getResistance() != 0)
                                allBrick[i][j].morph();
                            else
                                allBrick[i][j] = null;// Casser la brique
                            score += 10; // Augmenter le score
                        }
                    }
                }
            }

            if (plateforme.checkCollision(ballXPos, ballYPos, ballSize)) { // condition
                // qui vérifie le rebond de la
                if(ballXPos + ballSize - ballXSpeed <= plateforme.getPosX()
                || ballXPos - ballXSpeed >= plateforme.getPosX() + plateforme.getWidth()){
                    ballXSpeed = -ballXSpeed;
                }else{
                    ballYSpeed = -ballYSpeed;
                }
            }

            if (ballXPos <= 0 || ballXPos >= width - ballSize) {
                ballXSpeed = -ballXSpeed;
            }

            if (ballYPos <= 0) {
                ballYSpeed = -ballYSpeed;
            }

            if (plateforme.Endgame(ballYPos, ballSize)) { // echec du joueur quand la balle sort
                // de la zone de jeu
                gameStarted = false;
                onGameOver();// ! Actualisation du score
                resetGame();
            }

            /*
             * if (plateforme.checkCollision(balle)) { // gere le rebond de la balle au
             * moment de
             * // contact avec la plateforme
             * balle.reboundVertical();
             * }
             * 
             * if (balle.checkCollisionWithWallHori(width)) {
             * balle.reboundHorizontal();
             * }
             * 
             * if (balle.checkCollisionWithWallVerti()) {
             * balle.reboundVertical(); // Rebond vertical en haut de l'écran
             * }
             * 
             * if (balle.checkCollisionWiththeground(plateforme)) {
             * 
             * gameStarted = false;
             * onGameOver();// ! Actualisation du score
             * resetGame();
             * 
             * }
             */

        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            // ! Afficher le meilleur score
            gc.fillText("Meilleur Score: " + bestScore, 120, 60); // Afficher le meilleur score
            gc.strokeText("Click to Start", width / 2, height / 2);
            // ! Afficher le meilleur score
            ballXPos = width / 2; // position de la balle au centre (a revoir si on change cela)
            ballYPos = height / 2;
            //balle.resetPosition();
            // reset aussi le sens du mouvement !!!!
        }
        // Dessiner la plateforme
        plateforme.draw(gc);
    }

    private void resetGame() {
        Brick.brickInit(0);
        score = 0;
    }

    public void onGameOver() {
        if (score > bestScore) {
            bestScore = score; // Mettre à jour le meilleur score
            saveScore(bestScore); // Sauvegarder le nouveau meilleur score
        }
    }

    public static void main(String[] args) {
        launch(args);

    }

}
