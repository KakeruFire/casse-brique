package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Balle; //retravailler la class balle avant de réutiliser l'importation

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
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    private static final int width = 1024;
    private static final int height = 768;

    private boolean gameStarted = false;
    private boolean inMenu = true; // Pour permettre de commencer dans le menu

    private Plateforme plateforme;

    // Initialisation du menu
    Menu menu;
    private Balle balle;
    private double speedBall = 3;

    // Brick
    int brickRows = Level.getBrickRows();
    int brickCols = Level.getBrickCols();
    double brickWidth = Brick.getBrickWidth();
    double brickHeight = Brick.getBrickHeight();
    Brick[][] allBrick = Brick.getAllBrick();
    int gap = Brick.getGap();

    long loop = 0;

    //Score
    private int score = 0;
    private double scorbarHeight = 50 ;


    private Score sc = new Score();
    private Sound ost = new Sound();

    public static int getWidth(){
        return width;
    }
    public static int getHeight(){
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

        GraphicsContext score = canvas.getGraphicsContext2D();
        @SuppressWarnings("unused")
        Timeline tlScore = new Timeline(new KeyFrame(Duration.millis(10), e -> run(score)));

        // Charger le meilleur score
        System.out.println("Meilleur score chargé: " + sc.loadScore());

        menu = new Menu(); // Affectation du menu

        // ! Dispo dans la branche main mais n'est pas dans la branche balle, c'était pour le menu
        canvas.setOnMouseClicked(this::handleMouseClick); // Gère les clics dans le menu
        canvas.setOnMouseMoved(e -> plateforme.setPosX(e.getX()));

        // canvas.setOnMouseMoved(e -> plateforme.setPosX(e.getX()));
        // canvas.setOnMouseClicked(e -> gameStarted = true);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        plateforme = new Plateforme(width / 2., height - 40, "plateform.png"); // les dimensions changent en fonction de
                                                                               // la taille de l'ecran
        balle = new Balle(speedBall, 1, 4);

        // Brick init()
        Level.allLevelInit();
        Brick.brickInit(0);

        stage.show();

        tl.play();

    }

    // Boucle du jeu?
    private void run(GraphicsContext gc) {
        if (inMenu) {
            menu.drawMenu(gc); // affiche le menu
        } else if (gameStarted) {
            gc.setFill(Color.BLACK);
            gc.fillRect(0, 0, width, height);
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.setFill(Color.WHITE); // affiche le jeu
        }

        if (gameStarted) {
            loop++;

            balle.updatePosition(2);

            drawScorebar(gc);

            // Dessiner de la balle, des briques et de la plateforme
            balle.drawball(gc);
            Brick.display(gc);
            plateforme.draw(gc);

            int checkNull = 0;
            // Collision des briques
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {

                        if (balle.checkCollisionWithBrique(allBrick[i][j])) {
                            // Vérifie si la collision provient du côté horizontal
                            if (balle.checkCollisionBrickX(allBrick[i][j].getPosX(), allBrick[i][j].getPosY()+50)) {
                                // ballXSpeed = -ballXSpeed; // Inverser la direction horizontale
                                balle.reboundHorizontal();
                            } else {
                                // ballYSpeed = -ballYSpeed; // Inverser la direction verticale
                                balle.reboundVertical();
                            }

                            // Sinon, la collision est verticale
                            if(!allBrick[i][j].isInvincible()){
                                allBrick[i][j].dicrease();
                                if (allBrick[i][j].getResistance() != 0)
                                    allBrick[i][j].morph();
                                sc.setScore(sc.getScore() + 10);
                                ; // Augmenter le score
                            }
                        }
                    }else{
                        checkNull++;
                    }if(allBrick[i][j] != null && allBrick[i][j].getResistance() == -1) checkNull ++;
                }
            }if(checkNull == Level.getBrickRows() * Level.getBrickCols()){ // Si toutes les briques ont été supprimées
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
                balle.reboundVertical(); // Rbaebond vertical en haut de l'écran
            }

            if (balle.checkCollisionWiththeground(plateforme)) {

                gameStarted = false;
                sc.onGameOver();// ! Actualisation du score
                resetGame();

            }

        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            balle.resetPosition();
            // reset aussi le sens du mouvement !!!!
        }
    }

    /*private void drawScorebar(GraphicsContext gc) {
        // Modifie la hauteur de la barre de score (ici, 20 pixels de hauteur)
        double scorebarY = 19;
    
        // Dessine une barre grise plus basse
        gc.setFill(Color.GRAY);
        gc.fillRect(0, scorebarY, width, scorbarHeight);
    
        // Affiche le meilleur score à gauche
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Best Score: " + sc.getBestScore(), 10, scorebarY + 20); // Décale aussi le texte
    
        // Affiche le score actuel au centre
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Score: " + sc.getScore(), width / 2, scorebarY + 20);
    
        // Affiche "Pause" à droite
        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Pause", width - 10, scorebarY + 20);
    }*/

    private void drawScorebar(GraphicsContext gc) {
        // Modifie la hauteur de la barre de score (ici, 20 pixels de hauteur)
        double scorebarY = 20;
    
        // Dessine une barre grise plus basse
        gc.setFill(Color.GRAY);
        gc.fillRect(0, scorebarY, width, scorbarHeight);
    
        // Détermine la position verticale pour centrer le texte dans la barre de score
        double textY = scorebarY + (scorbarHeight / 2) + 5; // Ajuste 5 pour centrer verticalement
    
        // Affiche le meilleur score à gauche
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Best Score: " + sc.getBestScore(), 10, textY); // Décale aussi le texte
    
        // Affiche le score actuel au centre
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Score: " + sc.getScore(), width / 2, textY);
    
        // Affiche "Pause" à droite
        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Pause", width - 10, textY);
    }
    
    
    

    private void resetGame() {
        Brick.brickInit(0);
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
