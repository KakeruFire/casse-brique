package org.openjfx;

import org.w3c.dom.events.MouseEvent;

//import javafx.scene.input.MouseEvent;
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
import main.java.org.openjfx.Menu;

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

    /* Position et dimensions des boutons du menu
    private double btnWidth = 300;
    private double btnHeight = 60;
    private double btnX = (width - btnWidth) / 2;
    private double btnYPlay = 250;
    private double btnYSettings = 350;
    private double btnYQuit = 450;*/

    private Plateforme plateforme;

    private final int brickRows = 5;
    private final int brickCols = 12;
    private final double brickWidth = 80;
    private final double brickHeight = 20;
    private boolean[][] bricks = new boolean[brickRows][brickCols];
    private int score = 0;


    @Override
    public void start(Stage stage) throws Exception {

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Initialisation du menu
        menu = new Menu(width, height);

        plateforme = new Plateforme(width / 2., height - 40, 100, 10);

        // Gère les clics dans le menu
        canvas.setOnMouseClicked(this::handleMouseClick);

        // Configuration de la scène
        Scene scene = new Scene(new StackPane(canvas));
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Breakout Menu");
        stage.setScene(new Scene(new StackPane(canvas)));
        canvas.setOnMouseMoved(e ->  plateforme.setXPos(e.getX()));

        plateforme = new Plateforme(width / 2., height - 40, 100, 10); // les dimensions changent en fonction de la taille de l'ecran

        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
		tl.setCycleCount(Timeline.INDEFINITE);
        tl.play();

        stage.show();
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

    private void run(GraphicsContext gc) {

        if (inMenu) {
            menu.drawMenu(gc); //affiche le menu
        } else if (gameStarted) {
            drawGame(gc);  // affiche le jeu
        }
    }

    /*private void drawMenu(GraphicsContext gc) {
        // Fond noir pour le menu
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);

        // Dessiner les boutons
        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(btnX, btnYPlay, btnWidth, btnHeight);
        gc.fillRect(btnX, btnYSettings, btnWidth, btnHeight);
        gc.fillRect(btnX, btnYQuit, btnWidth, btnHeight);

        // Texte des boutons
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(30));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jouer", width / 2, btnYPlay + 40);
        gc.fillText("Paramètres", width / 2, btnYSettings + 40);
        gc.fillText("Quitter", width / 2, btnYQuit + 40);
    }*/

    private void drawGame(GraphicsContext gc) {
        gc.setFill(Color.BLACK); 
        gc.fillRect(0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));

        gc.fillText("Score: " + score, width/2, height/2);
        ballXPos += ballXSpeed;
        ballYPos += ballYSpeed;
        gc.fillOval(ballXPos, ballYPos, ballSize, ballSize);

        // Dessin des briques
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

        // Gestion des collisions et mouvement de la balle

        if (plateforme.checkCollision(ballXPos, ballYPos, ballSize)) {
            ballYSpeed = -ballYSpeed;
        }

        if (ballXPos <= 0 || ballXPos >= width - ballSize) {
            ballXSpeed = -ballXSpeed;
        }

        if (ballYPos <= 0) {
            ballYSpeed = -ballYSpeed;
        }

        if (ballYPos > height) {
            gameStarted = false;
            resetGame();
        }

        plateforme.draw(gc);
    }

    private void resetBricks() {
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                bricks[i][j] = true;
            }
        }
        score = 0;
    }

    private void resetGame() {
        resetBricks();
        score = 0;
        ballXPos = width / 2;
        ballYPos = height / 2;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
