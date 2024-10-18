package org.openjfx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Score {
    private int score;
    private int bestScore;

    public Score() {
        this.score = 0;
        this.bestScore = loadScore();
    }
    public void setScore(int score){
        this.score = score;
    }
    /**
     *  Loads the best score from the file.

     * @return the value of the score at the end of the game
    */
    public int getScore() {
        return this.score;
    }

    public int getBestScore() {
        return this.bestScore;
    }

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

    public void resetScore(){
        this.score = 0;
    }

    public void onGameOver() {
        if (this.score > this.bestScore) {
            this.bestScore = this.score; // Mettre à jour le meilleur score
            this.saveScore(this.bestScore); // Sauvegarder le nouveau meilleur score
        }
    }
}
