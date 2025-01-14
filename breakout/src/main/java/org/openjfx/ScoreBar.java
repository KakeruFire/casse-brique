package org.openjfx ;

import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.WorldMenu;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
* La classe {@code ScoreBar} est responsable de l'affichage de la barre de score 
* dans le jeu, incluant les scores, les vies restantes, et d'autres informations utiles.
* 
* @author Marc Younan
*/
public class ScoreBar {

    private final Score score ;
    public static final double scorebarHeight = 30 ; // Hauteur de la barre de score.
    public static final double scorebarY = 20 ;    // Position verticale de la barre de score.


    /**
     * Constructeur de la classe {@code ScoreBar}.
     *
     * @param score L'objet {@code Score} utilisé pour gérer les scores.
     */
    public ScoreBar(Score score) {
        this.score = score;
    }

    /**
     * Dessine la barre de score, y compris le meilleur score, le nombre de vies restantes,
     * et le score actuel si applicable. Pendant le bossfight (scoreDisplay = false), 
     * seules les petites boules représentant les vies restantes sont affichées au centre.
     *
     * @param gc            Le contexte graphique utilisé pour dessiner.
     * @param width         La largeur de l'écran pour adapter l'affichage.
     * @param NbDeVies      Le nombre de vies restantes du joueur.
     * @param scoreDisplay  Indique si le score actuel doit être affiché.
     */
    public void drawScorebar(GraphicsContext gc, double width, int NbDeVies, boolean scoreDisplay) {
        // Couleur de fond de la barre de score
        gc.setFill(Color.GRAY);
        gc.fillRect(0, scorebarY, width, scorebarHeight);

        // Position verticale pour centrer les éléments dans la barre de score
        double textY = scorebarY + (scorebarHeight / 2) + 5;

        if (scoreDisplay) {
            // Affichage du meilleur score à gauche
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(20));
            gc.setTextAlign(TextAlignment.LEFT);
            score.loadBestScore(BreakOut.getCurrentLvl() + 1, WorldMenu.getInWhichWorld());
            gc.fillText("Best Score: " + score.getBestScore(), 10, textY);

            // Calcul de la position de départ des balles après le texte "Best Score"
            double textWidth = gc.getFont().getSize() * ("Best Score: " + score.getBestScore()).length() * 0.5; // Approximation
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
            gc.fillText("Score: " + score.getScore(), width / 2, textY);
        } else {
            // Pendant le bossfight : affiche les petites boules représentant les vies restantes au centre
            gc.setFill(Color.WHITE);
            double ballRadius = 10; // Taille des petites boules
            double spacing = ballRadius + 5; // Espace entre les boules
            double totalWidth = NbDeVies * ballRadius + (NbDeVies - 1) * 5; // Largeur totale des boules
            double startX = (width - totalWidth) / 2; // Position de départ pour centrer les boules
            double ballsY = scorebarY + (scorebarHeight / 2) - ballRadius / 2; // Centrage vertical des boules

            for (int i = 0; i < NbDeVies; i++) {
                double ballX = startX + i * spacing;
                gc.fillOval(ballX, ballsY, ballRadius, ballRadius); // Dessine une petite boule
            }
        }
    }


    /**
     * Dessine la barre de score en mode multijoueur, incluant les scores des joueurs 
     * et le temps restant.
     *
     * @param gc            Le contexte graphique utilisé pour dessiner.
     * @param width         La largeur de l'écran pour adapter l'affichage.
     * @param scoreJoueur1  Le score du joueur 1.
     * @param scoreJoueur2  Le score du joueur 2.
     * @param remainingTime Le temps restant dans le jeu.
     */
    public static void drawMultiplayerScoreBar(GraphicsContext gc, double width, int scoreJoueur1, int scoreJoueur2, String remainingTime) {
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