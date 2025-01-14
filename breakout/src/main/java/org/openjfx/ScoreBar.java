package org.openjfx ;

import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.MenuMonde;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class ScoreBar {

    private final Score score ;

    public ScoreBar(Score score) {
        this.score = score;
    }

    public void drawScorebar(GraphicsContext gc, double width, int NbDeVies, boolean scoreDisplay) {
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
        score.loadBestScore(BreakOut.getCurrentLvl() + 1, MenuMonde.getInWichWorld());
        gc.fillText("Best Score: " + score.getBestScore(), 10, textY);

        // Calcul de la position de départ des balles après le texte "Best Score"
        double textWidth = gc.getFont().getSize() * ("Best Score: " + score.getBestScore()).length() * 0.5; // Approximation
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
        if(scoreDisplay){
            // Affichage du score actuel au centre
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("Score: " + score.getScore(), width / 2, textY);
        }
    }

    /**
     * Dessine les scores des joueurs et le temps restant sur l'écran.
     * 
     * @param gc    Le contexte graphique pour le rendu.
     * @param width La largeur de l'écran pour positionner les scores.
     */
    public static void drawMultiplayerScoreBar(GraphicsContext gc, double width, int scoreJoueur1, int scoreJoueur2, String remainingTime) {
        double scorebarY = 20;
        double scorebarHeight = 30;

        gc.setFill(Color.GRAY);
        gc.fillRect(0, scorebarY, width, scorebarHeight);

        double textY = scorebarY + (scorebarHeight / 2) + 5;

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(20));

        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Joueur 1: " + scoreJoueur1, 100, textY);

        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Temps restant: " + remainingTime, width / 2, textY);

        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Joueur 2: " + scoreJoueur2, width - 100, textY);
    }


}