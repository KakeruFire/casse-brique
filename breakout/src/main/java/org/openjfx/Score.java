package org.openjfx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * La classe Score gère le score actuel du joueur et le meilleur score enregistré.
 * 
 * <p>
 * Elle permet de suivre le score pendant le jeu, de charger le meilleur score depuis 
 * un fichier, de le sauvegarder lorsqu'un nouveau meilleur score est atteint, 
 * et de réinitialiser le score en cas de besoin.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 *     <li><strong>getScore()</strong> : retourne le score actuel du joueur.</li>
 *     <li><strong>getBestScore()</strong> : retourne le meilleur score enregistré.</li>
 *     <li><strong>loadScore()</strong> : charge le meilleur score depuis un fichier.</li>
 *     <li><strong>saveScore(int score)</strong> : sauvegarde le meilleur score dans un fichier.</li>
 *     <li><strong>resetScore()</strong> : réinitialise le score actuel à zéro.</li>
 *     <li><strong>onGameOver()</strong> : vérifie si le score actuel est supérieur au meilleur score 
 *         et le met à jour en conséquence.</li>
 * </ul>
 * 
 * <p>
 * Pour que la sauvegarde et le chargement fonctionnent correctement, le fichier de score 
 * doit être situé dans le répertoire "Score" avec le nom "highscore.txt". 
 * Le contenu du fichier doit être un nombre représentant le meilleur score.
 * </p>
 * 
 * @author Ouahid Houat
 * @version 1.0
 */

public class Score {
    private int score; // Le score actuel du joueur
    private int bestScore; // Le meilleur score enregistré

    /**
     * Constructeur de la classe Score.
     * Initialise le score actuel à 0 et charge le meilleur score depuis le fichier.
     */
    public Score() {
        this.score = 0;
        this.bestScore = loadScore(); // Chargement du meilleur score
    }

    /**
     * Définit le score actuel du joueur.
     * 
     * @param score Le nouveau score à définir.
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Retourne le score actuel du joueur.
     * 
     * @return Le score actuel.
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Retourne le meilleur score enregistré.
     * 
     * @return Le meilleur score.
     */
    public int getBestScore() {
        return this.bestScore;
    }

    /**
     * Charge le meilleur score depuis un fichier.
     * 
     * @return La valeur du meilleur score, ou 0 si le fichier n'existe pas ou est vide.
     */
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

    /**
     * Sauvegarde le meilleur score dans un fichier.
     * 
     * @param score Le meilleur score à sauvegarder.
     */
    public void saveScore(int score) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Score/highscore.txt"))) {
            writer.write(String.valueOf(score)); // Écrire le score dans le fichier
            writer.newLine(); // Nouvelle ligne
        } catch (IOException e) {
            e.printStackTrace(); // Afficher l'erreur si l'écriture échoue
        }
    }

    /**
     * Réinitialise le score actuel à zéro.
     */
    public void resetScore() {
        this.score = 0; // Réinitialiser le score
    }

    /**
     * Vérifie si le score actuel est supérieur au meilleur score enregistré.
     * Si c'est le cas, met à jour le meilleur score et le sauvegarde dans le fichier.
     */
    public void onGameOver() {
        if (this.score > this.bestScore) {
            this.bestScore = this.score; // Mettre à jour le meilleur score
            this.saveScore(this.bestScore); // Sauvegarder le nouveau meilleur score
        }
    }
}
