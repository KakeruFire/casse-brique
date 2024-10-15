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
import javafx.scene.media.MediaPlayer;;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;

    private double ballXPos = width / 2; // ball at the center at game start
    private double ballYPos = height / 2;
    private int ballYSpeed = 1;
    private int ballXSpeed = 1;
    private int ballSize = 10;

    private boolean gameStarted = false;
    private boolean inMenu = true;  // Pour permettre de commencer dans le menu

    private Plateforme plateforme;

    // Initialisation du menu
    Menu menu;

    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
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
    public void music(){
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

        menu = new Menu(); // Affectation du menu

        canvas.setOnMouseClicked(this::handleMouseClick); // Gère les clics dans le menu
        canvas.setOnMouseMoved(e ->  plateforme.setXPos(e.getX()));

        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout Menu");
        stage.setScene(new Scene(new StackPane(canvas)));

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
            menu.drawMenu(gc); //affiche le menu
        } else if (gameStarted) {
            gc.setFill(Color.BLACK); 
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE);  // affiche le jeu
        }
        

		if(gameStarted) {
            gc.fillText("Score: " + score, width/2, height/2);
			ballXPos+=ballXSpeed;
			ballYPos+=ballYSpeed;
			gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);
            // collision mur
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (bricks[i][j]) {
                        double brickX = j * (brickWidth + 5);
                        double brickY = i * (brickHeight + 5);
                        gc.setFill(Color.BLUE);
                        gc.fillRect(brickX, brickY, brickWidth, brickHeight);
                    }
                }
            }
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
                            bricks[i][j] = false; 
                            score += 10; 
                        }
                    }
                }
            }
            
            if (plateforme.checkCollision(ballXPos, ballYPos, ballSize)) { // gere le rebond de la balle au moment de contact avec la plateforme
                ballYSpeed = -ballYSpeed;
            }

        if (ballXPos <= 0 || ballXPos >= width - ballSize) {
            ballXSpeed = -ballXSpeed;
        }

        if (ballYPos <= 0) {
            ballYSpeed = -ballYSpeed;
        }

            if (ballYPos > height) { // echec du joueur quand la balle sort de la zone de jeu
                gameStarted = false;
                onGameOver();// ! Actualisation du score
                resetGame();
            }

        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            // ! Afficher le meilleur score
            gc.fillText("Meilleur Score: " + bestScore, 120, 60); // Afficher le meilleur score
            // ! Afficher le meilleur score
            ballXPos = width / 2; //position de la balle au centre (a revoir si on change cela)
            ballYPos = height / 2;
        }

        // Dessiner la plateforme
        plateforme.draw(gc);
    }

    private void resetGame() {
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true;
            }
        }
        score = 0;
        inMenu = true; //Quand le joueur perd, on retourne au menu
    }

    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu) {

            //JOUER
            if (menu.isPlayButtonClicked(mouseX, mouseY)) {
                inMenu = false;  //ça quitte le menu
                gameStarted = true; // et lance le jeu
            }
            //QUITTER
            else if (menu.isQuitButtonClicked(mouseX, mouseY)) {
                System.exit(0);  // Quitter l'application
            }
            //PARAMETRES (jsp quoi mettre dedans, on se mettra d'accord)
            else if (menu.isSettingsButtonClicked(mouseX, mouseY)) {
                System.out.println("qqch");
            }
        }else if(!gameStarted){
            gameStarted = true;
        }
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
