package org.openjfx.Multiplayer;

import org.openjfx.Main.BreakOut;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
 * Classe ScoreMulti pour gérer les scores et le chronomètre dans un mode
 * multijoueur.
 * Cette classe utilise le modèle Singleton pour garantir qu'une seule instance
 * existe.
 * Elle permet de suivre les scores de deux joueurs, de gérer un chronomètre et
 * d'afficher les informations
 * à l'écran via un contexte graphique.
 * 
 * @author Marc Younan
 * @version 2.1
 */
public class ScoreMulti {

    private static ScoreMulti instance;

    private int scoreJoueur1; // Score du joueur 1
    private int scoreJoueur2; // Score du joueur 2

    private long totalGameTimeMs; // Temps total en millisecondes
    private long startTimeMs; // Temps de démarrage en millisecondes

    /**
     * Constructeur privé de la classe ScoreMulti.
     * Initialise les scores des joueurs à zéro et le temps total à une minute par
     * défaut.
     */
    private ScoreMulti() {
        this.scoreJoueur1 = 0;
        this.scoreJoueur2 = 0;
        this.totalGameTimeMs = 5 * 60 * 1000; // Par défaut : 1 minute
        this.startTimeMs = System.currentTimeMillis();
    }

    /**
     * Obtient l'unique instance de ScoreMulti (Singleton).
     * 
     * @return L'instance unique de ScoreMulti.
     */
    public static ScoreMulti getInstance() {
        if (instance == null) {
            instance = new ScoreMulti();
        }
        return instance;
    }

    /**
     * Réinitialise l'instance unique de ScoreMulti.
     */
    public static void resetInstance() {
        instance = new ScoreMulti();
    }

    /**
     * Retourne le score du joueur 1.
     * 
     * @return Le score actuel du joueur 1.
     */
    public int getScoreJoueur1() {
        return scoreJoueur1;
    }

    /**
     * Retourne le score du joueur 2.
     * 
     * @return Le score actuel du joueur 2.
     */
    public int getScoreJoueur2() {
        return scoreJoueur2;
    }

    /**
     * Incrémente le score du joueur 1.
     * 
     * @param points Les points à ajouter au score du joueur 1.
     */
    public void incrementerScoreJoueur1(int points) {
        this.scoreJoueur1 += points;
    }

    /**
     * Incrémente le score du joueur 2.
     * 
     * @param points Les points à ajouter au score du joueur 2.
     */
    public void incrementerScoreJoueur2(int points) {
        this.scoreJoueur2 += points;
    }

    /**
     * Réinitialise les scores des deux joueurs à zéro.
     */
    public void resetScores() {
        this.scoreJoueur1 = 0;
        this.scoreJoueur2 = 0;
        System.out.println("Scores remis à zéro.");
    }

    /**
     * Détermine et affiche le gagnant en fonction des scores actuels.
     */
    public void determineWinner() {
        if (scoreJoueur1 > scoreJoueur2) {
            System.out.println("Joueur 1 gagne avec un score de " + scoreJoueur1 + " !");
        } else if (scoreJoueur1 < scoreJoueur2) {
            System.out.println("Joueur 2 gagne avec un score de " + scoreJoueur2 + " !");
        } else {
            System.out.println("Égalité !");
        }
    }

    /**
     * Dessine les scores des joueurs et le temps restant sur l'écran.
     * 
     * @param gc    Le contexte graphique pour le rendu.
     * @param width La largeur de l'écran pour positionner les scores.
     */
    public void drawScores(GraphicsContext gc, double width) {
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
        gc.fillText("Temps restant: " + getRemainingTime(), width / 2, textY);

        gc.setTextAlign(TextAlignment.RIGHT);
        gc.fillText("Joueur 2: " + scoreJoueur2, width - 100, textY);
    }

    /**
     * Définit la durée totale de la partie en minutes.
     * 
     * @param minutes La durée de la partie en minutes.
     */
    public void setTotalGameTimeMinutes(int minutes) {
        this.totalGameTimeMs = minutes * 60 * 1000;
    }

    /**
     * Réinitialise le chronomètre au temps actuel.
     */
    public void resetTimer() {
        this.startTimeMs = System.currentTimeMillis();
    }

    /**
     * Retourne le temps restant au format "MM:SS".
     * 
     * @return Une chaîne représentant le temps restant.
     */
    public String getRemainingTime() {
        long elapsedTimeMs = System.currentTimeMillis() - startTimeMs;
        long remainingTimeMs = totalGameTimeMs - elapsedTimeMs;

        if (remainingTimeMs <= 0) {
            return "00:00";
        }

        long minutes = (remainingTimeMs / 1000) / 60;
        long seconds = (remainingTimeMs / 1000) % 60;

        return String.format("%02d:%02d", minutes, seconds);
    }

    /**
     * Vérifie si le temps de la partie est écoulé.
     * 
     * @return {@code true} si le temps est écoulé, {@code false} sinon.
     */
    public boolean isTimeUp() {
        return (System.currentTimeMillis() - startTimeMs) >= totalGameTimeMs;
    }
}
