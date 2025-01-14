package org.openjfx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.MenuMonde;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/**
 * La classe Score gère le score actuel du joueur et le meilleur score
 * enregistré.
 * 
 * <p>
 * Elle permet de suivre le score pendant le jeu, de charger le meilleur score
 * depuis
 * un fichier, de le sauvegarder lorsqu'un nouveau meilleur score est atteint,
 * et de réinitialiser le score en cas de besoin.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>getScore()</strong> : retourne le score actuel du joueur.</li>
 * <li><strong>getBestScore()</strong> : retourne le meilleur score
 * enregistré.</li>
 * <li><strong>loadScore()</strong> : charge le meilleur score depuis un
 * fichier.</li>
 * <li><strong>saveScore(int score)</strong> : sauvegarde le meilleur score dans
 * un fichier.</li>
 * <li><strong>resetScore()</strong> : réinitialise le score actuel à zéro.</li>
 * <li><strong>onGameOver()</strong> : vérifie si le score actuel est supérieur
 * au meilleur score
 * et le met à jour en conséquence.</li>
 * <li><strong>resetAllScore</strong> : rénitialise les meilleur scores à 0 dans le fichier qui sauvegarde les scores.</li>
 * <li><strong>ResetHigherScoreLvlFromSave(int lvl, int world)</strong> : rénitilise le meilleur score à 0 dans 
 * le fichier qui sauvegarde les score</li>
 * </ul>
 * 
 * <p>
 * Pour que la sauvegarde et le chargement fonctionnent correctement, le fichier
 * de score
 * doit être situé dans le répertoire "Score" avec le nom "highscore.txt".
 * Le contenu du fichier doit être un nombre représentant le meilleur score.
 * </p>
 * 
 * @author Ouahid Houat
 * @version 2.0
 */
public class Score {
    private int score; // Le score actuel du joueur
    private int bestScore; // Le meilleur score enregistré

    private static final String SECTION_MONDE1 = "monde1"; 
    private static final String SECTION_MONDE2 = "monde2";
    private static final String PATH = "Score/Score.txt";

    /**
     * Constructeur de la classe Score.
     * Initialise le score actuel à 0 et charge le meilleur score depuis le fichier.
     */
    public Score() {
        this.score = 0;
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
        return score;
    }

    /**
     * Retourne le meilleur score enregistré.
     * 
     * @return Le meilleur score.
     */
    public int getBestScore() {
        return bestScore;
    }

    /**
     * Charge le meilleur score depuis un fichier.
     * 
     * @param world permet de trouver la section dans fichier qui correspond au
     *              monde
     * @param lvl   permet de trouver la ligne dans le fichier qui correspond au
     *              niveau
     * 
     * @return La valeur du meilleur score, ou 0 si le fichier n'existe pas ou est
     *         vide.
     */
    public static int LoadScoreFromSave(int lvl, int world, String path) {
        try {
            File fichier = new File(path);
            BufferedReader reader = new BufferedReader(new FileReader(fichier));

            String ligne;
            String section = "";

            while ((ligne = reader.readLine()) != null) {
                if (ligne.startsWith("[")) {

                    section = ligne.replace("[", "").replace("]", "").trim();
                } else if (section.equals(getSectionName(world))) {

                    String[] parts = ligne.split(" ");
                    int currentLvl = Integer.parseInt(parts[0]);
                    int savedScore = Integer.parseInt(parts[1]);

                    if (currentLvl == lvl) {
                        reader.close();
                        return savedScore;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement du score.");
        }
        return 0;
    }

    /**
     * Sauvegarde le meilleur score dans un fichier.
     * 
     * @param score Le meilleur score à sauvegarder.
     * @param lvl   permet de trouver la ligne dans le fichier qui correspond au
     *              niveau.
     * @param world permet de trouver la section dans fichier qui correspond au
     *              monde.
     */
    public static void SaveScorelvl(int lvl, int world, int score, String path) {
        try {
            File fichier = new File(path);
            StringBuilder fileContent = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader(fichier));

            String ligne;
            String section = "";

            while ((ligne = reader.readLine()) != null) {
                if (ligne.startsWith("[")) {
                    section = ligne.replace("[", "").replace("]", "").trim();
                    fileContent.append(ligne).append(System.lineSeparator());
                } else if (section.equals(getSectionName(world))) {
                    String[] parts = ligne.split(" ");
                    int currentLvl = Integer.parseInt(parts[0]);
                    int savedScore = Integer.parseInt(parts[1]);

                    if (currentLvl == lvl) {

                        if (score <= savedScore) {
                            return;
                        }
                        ligne = currentLvl + " " + score;
                    }
                    fileContent.append(ligne).append(System.lineSeparator());
                } else {
                    fileContent.append(ligne).append(System.lineSeparator());
                }
            }
            reader.close();

            BufferedWriter writer = new BufferedWriter(new FileWriter(fichier));
            writer.write(fileContent.toString());
            writer.close();

        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde du score.");
        }
    }

    /**
     * Réinitialise le score actuel à zéro.
     */
    public void resetScore() {
        score = 0;
    }

    /**
     * Vérifie si le score actuel est supérieur au meilleur score enregistré.
     * Si c'est le cas, met à jour le meilleur score et le sauvegarde dans le
     * fichier.
     * 
     * @param lvl   correspond au niveau courant
     * @param world correspond au monde courant
     */
    public void onGameOver(int lvl, int world) {
        if (score > bestScore) {
            bestScore = score;
            SaveScorelvl(lvl, world, bestScore, PATH);
        }
    }

    /**
     * Réinitialise le score enregistré dans highscore.txt
     * 
     * @param lvl   correspond au niveau courant
     * @param world correspond au monde courant
     */
    public void resetBestScore(int lvl, int world) {
        ResetHigherScoreLvlFromSave(lvl, world, PATH);
    }


    /**
    * Dessine une barre d'informations en haut de l'écran de jeu.
    *
    * La barre contient, le meilleur score à gauche, 
    * une représentation graphique du nombre de vies restantes sous forme de balles, 
    * le score actuel centré, si l'affichage du score est activé.
    *
    * @param gc            Le contexte graphique utilisé pour dessiner.
    * @param width         La largeur de la barre de score (correspond à la largeur de la fenêtre).
    * @param NbDeVies      Le nombre de vies restantes du joueur, représentées par des cercles.
    * @param scoreDisplay  Indique si le score actuel doit être affiché (true pour afficher, false sinon).
    */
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
        gc.fillText("Best Score: " + LoadScoreFromSave(BreakOut.getCurrentLvl() + 1, MenuMonde.getInWichWorld(), PATH), 10,
                textY);

        // Calcul de la position de départ des balles après le texte "Best Score"
        double textWidth = gc.getFont().getSize() * ("Best Score: " + getBestScore()).length() * 0.5; // Approximation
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
        if (scoreDisplay) {
            // Affichage du score actuel au centre
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("Score: " + getScore(), width / 2, textY);
        }
    }

    // !Méthodes qui rénitialise les scores, j'utiliserai cette fonctions à l'avenir..

     /**
     * Réinitialise tous les scores enregistrés en recréant le fichier de
     * sauvegarde.
     * Chaque niveau est réinitialisé avec un score de 0 dans les sections
     * correspondantes.
     */
    public static void newFileScore(String path) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            File fichier = new File(path);
            if (fichier.delete()) {
                System.out.println("Fichier supprimé avec succès.");
            }
            if (fichier.createNewFile()) {
                System.out.println("Fichier recréé avec succès !");
            }

            writer.write("[" + SECTION_MONDE1 + "]");
            writer.newLine();
            for (int i = 1; i <= 10; i++) {
                writer.write(i + " " + 0);
                writer.newLine();
            }

            writer.write("[" + SECTION_MONDE2 + "]");
            writer.newLine();
            for (int i = 1; i <= 10; i++) {
                writer.write(i + " " + 0);
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println("Problème rencontré dans la fonctions newscore");
        }

    }

    // !Méthodes qui rénitialise le score du niveau courant, il est probable que cette méthode ne soit jamais utilisé dans le cas ou on préfère améliorer le code !

    /**
    * Réinitialise le score d'un niveau spécifique dans un monde donné.
    * @param lvl   Le numéro du niveau à réinitialiser.
    * @param world Le numéro du monde auquel appartient le niveau.
    */
    public static void ResetHigherScoreLvlFromSave(int lvl, int world, String path) {
        try {
            File fichier = new File(path);
            StringBuilder fileContent = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader(fichier));

            String ligne;
            String section = "";

            while ((ligne = reader.readLine()) != null) {
                if (ligne.startsWith("[")) {
                    section = ligne.replace("[", "").replace("]", "").trim();
                    fileContent.append(ligne).append(System.lineSeparator());
                } else if (section.equals(getSectionName(world))) {
                    String[] parts = ligne.split(" ");
                    int currentLvl = Integer.parseInt(parts[0]);

                    if (currentLvl == lvl) {
                        ligne = currentLvl + " 0";
                    }
                    fileContent.append(ligne).append(System.lineSeparator());
                } else {
                    fileContent.append(ligne).append(System.lineSeparator());
                }
            }
            reader.close();

            BufferedWriter writer = new BufferedWriter(new FileWriter(fichier));
            writer.write(fileContent.toString());
            writer.close();

        } catch (IOException e) {
            System.err.println("Erreur lors de la réinitialisation du score.");
        }
    }

    /**
    * Retourne le nom de la section correspondant au numéro de monde donné.

    * @param world Le numéro du monde (1 ou 2).
    * @return Le nom de la section correspondante.

    * @throws IllegalArgumentException si le monde est invalide.
    */
    private static String getSectionName(int world) {
        switch (world) {
            case 1:
                return SECTION_MONDE1;
            case 2:
                return SECTION_MONDE2;
            default:
                throw new IllegalArgumentException("Monde inconnu : " + world);
        }
    }
}
