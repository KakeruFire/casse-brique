package org.openjfx;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.Button;
import org.openjfx.Sprites.FinalFlash;
import org.openjfx.Sprites.Plateforme;
import org.openjfx.Sprites.Sprite;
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
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {

    // * INITIALISATION DE TOUTES LES VARIABLES

    // Initialisation de l'écran
    private static final int width = 1024;
    private static final int height = 768;

    // Initialisation de la plateforme
    private Plateforme plateforme;

    // Initialisation du NbDeVies
    private int NbDeVies = 3;

    // Initialisation du menu
    Menu menu;
    private boolean gameStarted = false;
    private boolean inMenu = true; // On est dans le menu au début
    private int inWhichMenu = 0; // Pour permettre de commencer dans le menu (0:menu du début, 1: menu des
                                 // mondes

    // Initialisation de la balle
    private Balle balle;
    private StartWithBalle startballe;
    private int speedBall = 2;

    // Initialisation des briques
    private int brickRows = Levels.getBrickRows();
    private int brickCols = Levels.getBrickCols();
    private Brick[][] allBrick = Brick.getAllBrick();
    private int gap = Brick.getGap();

    long loop = 0;//Compteur des tours de boucles du jeu lors d'une partie

    //Initialisation des attaques spéciales
    private FinalFlash finalFlash;
    // Initialisation du score
    private Score sc = new Score();

    // Initialisation du son
    private Sound ost = new Sound();
    private Sound effect = new Sound();

    public static int getScreenWidth() {
        return width;
    }

    public static int getScreenHeight() {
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

        // Charger le meilleur score
        System.out.println("Meilleur score chargé: " + sc.loadScore());

        menu = new Menu(); // Affectation du menu

        plateforme = new Plateforme((width / 2), (height - 70), "newplat.png"); // les dimensions changent en fonction
                                                                                // de la taille de l'ecran
        balle = new Balle(speedBall);
        startballe = new StartWithBalle();

        //Attaque spéciale
        finalFlash = new FinalFlash(plateforme);

        if (inMenu) {
            canvas.setOnMouseClicked(this::handleMouseClick); // Gère les clics dans le menu
        }
        canvas.setOnMouseMoved(e -> plateforme.setPosX((int) e.getX() - plateforme.getWidth() / 2));

        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Cooking Brick");
        stage.setScene(new Scene(new StackPane(canvas)));
        stage.setResizable(false);

        // Instanciation de Key avec la balle
        canvas.setOnKeyPressed(e -> {
            if (!inMenu) {
                startballe.startBall(e); // Lancement de la balle uniquement en jeu
                if(!Balle.isStuck()){
                    finalFlash.cPressed(e, plateforme);
                }
                
            }
        });

        stage.setScene(new Scene(new StackPane(canvas)));
        canvas.requestFocus(); // Force le focus sur le canvas

        //Initialisation des niveaux
        Levels.allLevelInit();

        stage.show();

        tl.play();
    }

    private void run(GraphicsContext gc) {
        if (inMenu && inWhichMenu == 0) {
            menu.drawMenu(gc); // affiche le menu au début
        } else if (inMenu && inWhichMenu == 1) {
            menu.drawWorldMenu(gc); // affiche le menu des mondes
        } else if (inMenu && inWhichMenu >= 1) {
            menu.drawLvlMenu(gc); // affiche le menu des niveaux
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
            if(finalFlash.isFinish()){
                balle.updatePosition(plateforme);
            }

            // Dessiner de la balle, des briques et de la plateforme
            balle.draw(gc);
            Brick.display(gc);
            plateforme.draw(gc);
            drawScorebar(gc);
            if(finalFlash.isStart()){
                finalFlash.drawHitbox(gc);
            }

            int checkNull = 0;
            // Collision des briques
            boolean ff = false;
            for (int i = 0; i < brickRows; i++) {
                for (int j = 0; j < brickCols; j++) {
                    Brick brick = allBrick[i][j];

                    if (brick != null && !brick.isDead()) {

                        if(!brick.isInvincible() && finalFlash.isCollideWithBrick(brick)){
                            ff = true;
                        }
                        if (balle.isCollideWithSprite(brick) || ff) {

                            balle.changeTrajectory(brick);
                            if (!brick.isInvincible()) {

                                brick.dicrease();
                                if (brick.getResistance() != 0) {

                                    brick.morph();
                                    effect.playSound(4);
                                }
                                else{
                                    effect.playSound(1);
                                }
                                brick.setLoopStart(loop);
                                brick.setLoopStop(loop);

                                sc.setScore(sc.getScore() + 10);
                                // Augmenter le score
                            }else{
                                effect.playSound(5);
                            }
                        } else {
                            brick.isMoment();
                        }
                    } else {
                        checkNull++;
                        
                    }
                    if (brick != null && brick.getResistance() == -1) {
                        checkNull++;
                    }ff = false;
                }
            }

            if (checkNull == Levels.getBrickRows() * Levels.getBrickCols()) { // Si toutes
                                                                              // les
                                                                              // briques
                                                                              // ont été
                                                                              // supprimées
                gameStarted = false;
                resetGame();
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
        // Hauteur et position de la barre de score
        double scorebarY = 20;
        double scorebarHeight = 30;

        // Couleur de fond de la barre de score
        gc.setFill(Color.GRAY);
        gc.fillRect(0, scorebarY, width, scorebarHeight);

        // Position verticale pour centrer le texte dans la barre de score
        double textY = scorebarY + (scorebarHeight / 2) + 5;

        // Affichage du meilleur score à gauche
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Best Score: " + sc.getBestScore(), 10, textY);

        // Calcul de la position de départ des balles après le texte "Best Score"
        double textWidth = gc.getFont().getSize() * ("Best Score: " + sc.getBestScore()).length() * 0.5; // Approximation
                                                                                                         // de la
                                                                                                         // largeur du
                                                                                                         // texte
        double ballsXStart = 10 + textWidth + 10; // Position de départ des balles à droite du texte
        double ballRadius = 10; // Taille de chaque balle
        double ballsY = scorebarY + (scorebarHeight / 2) - ballRadius / 2; // Centrage vertical des balles

        // Dessine les balles en fonction du nombre de vies restantes
        for (int i = 0; i < NbDeVies; i++) {
            double ballX = ballsXStart + (i * (ballRadius + 5)); // Espace de 5px entre chaque balle
            gc.fillOval(ballX, ballsY, ballRadius, ballRadius); // Dessine une balle
        }

        // Affichage du score actuel au centre
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Score: " + sc.getScore(), width / 2, textY);

        // Affichage de "Pause" à droite
        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Pause", width - 10, textY);
    }

    private void resetGame() {
        sc.onGameOver();// ! Actualisation du score
        Brick.brickInit(0);
        sc.resetScore();
        loop = 0;
        ost.loopMusic(5);
        inMenu = true; // Retourne dans le menu
    }

    private void reloadLevel(Balle balle, Plateforme plat) {
        NbDeVies--;
        if (NbDeVies == 0) {
            effect.playSound(3);
            gameStarted = false;
            NbDeVies = 3;
            resetGame();
        } else {
            // Réinitialiser la position et l'état de la balle
            effect.playSound(2);
            balle.pause(); // Met la balle en pause
            balle.resetPosition(plat); // Position initiale par rapport à la plateforme
            balle.updatePosition(plat); // Met à jour la position pour coller à la plateforme
            Balle.setIsStuck(true); // La balle doit rester collée à la plateforme
            StartWithBalle.setIsMoving(false); // Empêche le mouvement de la balle
            balle.resume();

            // Optionnel : jouer un son ou un effet pour indiquer la perte de vie
        }
    }

    private boolean handleMenuClick(Button[] btns, double mouseX, double mouseY) {
        for (int i = 0; i < btns.length; i++) {
            if (btns[i].isButtonClicked(mouseX, mouseY)) {
                inWhichMenu += i + 1;
                return true; // Un bouton cliqué
            }
        }
        return false; // Aucun bouton cliqué
    }

    private void handleRetourClick(Button btnRetour, double mouseX, double mouseY, int menuIndex) {
        if (btnRetour.isButtonClicked(mouseX, mouseY)) {
            inWhichMenu -= menu.retour(mouseX, mouseY, menuIndex); // Revenir en arrière dans le menu
        }
    }

    private void handleMouseClick(MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();

        if (inMenu && inWhichMenu == 0) { // * On est dans le menu principal
            // JOUER
            if (menu.btnPlay.isButtonClicked(mouseX, mouseY)) {
                inWhichMenu = 1; // ça quitte le menu et va dans le menu des mondes
                ost.loopMusic(5);
            }
            // QUITTER
            else if (menu.btnQuit.isButtonClicked(mouseX, mouseY)) {
                System.exit(0); // Quitter l'application
            }
        } else if (inMenu && inWhichMenu == 1) { // * On est dans le menu des mondes ici
            Button[] worldBtns = { menu.btnMUn, menu.btnMDeux, menu.btnMTrois };
            if (handleMenuClick(worldBtns, mouseX, mouseY)) {

            } else if (!handleMenuClick(worldBtns, mouseX, mouseY)) {
                // Si aucun bouton de menu n'a été cliqué, vérifier le bouton de retour
                handleRetourClick(menu.btnRetour, mouseX, mouseY, inWhichMenu);
                ost.loopMusic(0);
            }
        } else if (inMenu && inWhichMenu >= 2) { // * On est dans le menu des niveaux
            // Gérer le clic sur les boutons des niveaux
            Button[] levelBtns = { menu.btnLvl1, menu.btnLvl2, menu.btnLvl3, menu.btnLvl4, menu.btnLvl5, menu.btnLvl6,
                    menu.btnLvl7, menu.btnLvl8, menu.btnLvl9, menu.btnLvl10 };

            for (int i = 0; i < 10; i++) {
                if (levelBtns[i].isButtonClicked(mouseX, mouseY)) {
                    System.out.println("Niveau " + (i + 1) + " sélectionné.");
                    if (i+1<3) {
                        ost.loopMusic(3);
                    }
                    else if(i+1<5){
                        ost.loopMusic(6);
                    }
                    else if(i+1<7){
                        ost.loopMusic(2);
                    }
                    else if(i+1<9){
                        ost.loopMusic(1);
                    }
                    else{
                        ost.loopMusic(7);
                    }
                    Brick.brickInit(i);
                    gameStarted = true; // Lance un niveau
                    inMenu = false; // Et sort du menu
                    break; // Sort de la boucle après avoir cliqué sur un bouton
                }
            }
            // Si aucun bouton de niveau n'a été cliqué, vérifier le bouton de retour
            handleRetourClick(menu.btnRetour, mouseX, mouseY, inWhichMenu);
        } else if (!gameStarted) {
            gameStarted = true;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
