

package org.openjfx;

import org.openjfx.Main.BreakOut;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
 * <h1>Score</h1>
 * 
 * La classe Score gère les scores actuels pendant le jeu et permet de les afficher 
 * graphiquement dans une barre de score. Elle fournit également des méthodes pour 
 * vérifier et mettre à jour le meilleur score via le `ScoreManager` à la fin d'une partie.
 * 
 * <p><b>Fonctionnalités principales :</b></p>
 * <ul>
 *   <li>Gestion du score actuel : récupération, mise à jour et réinitialisation.</li>
 *   <li>Affichage graphique d'une barre de score comprenant :
 *       <ul>
 *           <li>Le nombre de vies restantes représentées par des cercles.</li>
 *           <li>Le score actuel, centré dans la barre.</li>
 *       </ul>
 *   </li>
 *   <li>Mise à jour du meilleur score via le `ScoreManager` en fin de partie.</li>
 * </ul>
 * 
 * <p><b>Exemple d'utilisation :</b></p>
 * <pre>
 * {@code
 * Score score = new Score();
 * 
 * // Mise à jour du score
 * score.setScore(1500);
 * 
 * // Affichage de la barre de score
 * GraphicsContext gc = canvas.getGraphicsContext2D();
 * score.drawScorebar(gc, canvas.getWidth(), 3); // 3 vies restantes
 * 
 * // Gestion du meilleur score en fin de partie
 * score.onGameOver("Monde1", "Niveau1");
 * }
 * </pre>
 * 
 * @author Marc Younan
 * @version 6.2
 */public class Score {
        private int currentScore;
        private ScoreManager scoreManager; // Gestionnaire des scores
        
        /**
         * Initialise un nouvel objet Score avec un score actuel de 0.
         */
        public Score() {
            this.currentScore = 0;
        }

        /**
         * Met à jour le score actuel avec une nouvelle valeur.
         * 
         * @param score le nouveau score à définir.
         */
        public void setScore(int score) {
            this.currentScore = score;
        }

        /**
         * Récupère le score actuel.
         * 
         * @return le score actuel.
         */
        public int getScore() {
            return currentScore;
        }

        /**
         * Réinitialise le score actuel à 0.
         */
        public void resetScore() {
            currentScore = 0;
        }

        /**
         * Affiche une barre de score en haut de l'écran de jeu.
         * 
         * @param gc       le contexte graphique utilisé pour dessiner.
         * @param width    la largeur de la barre de score.
         * @param NbDeVies le nombre de vies restantes à afficher.
         */
        public void drawScorebar(GraphicsContext gc, double width, int NbDeVies) {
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
            gc.fillText("Best Score: " + scoreManager.getHighScore("Monde"+BreakOut.getInWhichMenu(), "Niveau"+BreakOut.getCurrentLvl()), 10, textY);

            // Calcul de la position de départ des balles après le texte "Best Score"
            //double textWidth = gc.getFont().getSize() * ("Best Score: "  + getBestScore() ).length() * 0.5;*/ // Approximation
                                                                                                        // de la
                                                                                                        // largeur du
                                                                                                        // texte
            double textWidth = 40 ;                                                                                            
            double ballsXStart = 10 + textWidth  + 10; // Position de départ des balles à droite du texte
            double ballRadius = 10; // Taille de chaque balle
            double ballsY = scorebarY + (scorebarHeight / 2) - ballRadius / 2; // Centrage vertical des balles

            // Dessine les balles en fonction du nombre de vies restantes
            for (int i = 0; i < NbDeVies; i++) {
                double ballX = ballsXStart + (i * (ballRadius + 5)); // Espace de 5px entre chaque balle
                gc.fillOval(ballX, ballsY, ballRadius, ballRadius); // Dessine une balle
            }

            // Affichage du score actuel au centre
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("Score: " + getScore(), width / 2, textY);
        }

        /**
         * Met à jour le meilleur score à la fin de la partie si le score actuel est plus élevé.
         * 
         * @param monde  le monde en cours de jeu.
         * @param niveau le niveau en cours de jeu.
         */
        public void onGameOver(String monde, String niveau) {
            // Récupérer le meilleur score actuel
            int meilleurScore = scoreManager.getHighScore(monde, niveau);

            // Vérifier si le score actuel est plus élevé que le meilleur score
            if (currentScore > meilleurScore) {
                // Mettre à jour le meilleur score
                scoreManager.updateHighScore(monde, niveau, currentScore);
                System.out.println(scoreManager.getHighScore("Monde1", "Niveau1"));
            }
        }
}
