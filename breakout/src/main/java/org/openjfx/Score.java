package org.openjfx;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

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
 * <li><strong>resetAllScore</strong> : rénitialise les meilleur scores à 0 dans
 * le fichier qui sauvegarde les scores.</li>
 * <li><strong>ResetHigherScoreLvlFromSave(int lvl, int world)</strong> :
 * rénitilise le meilleur score à 0 dans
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
    private static final String BOSS_FIGHT1 = "bossfight1";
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
        try (BufferedReader reader = new BufferedReader(new FileReader(new File(path)))) {
            File fichier = new File(path);
            StringBuilder fileContent = new StringBuilder();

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

    // ! Méthodes qui réinitialise les scores, j'utiliserai ces fonctions à
    // l'avenir..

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

    // !Méthodes qui rénitialise le score du niveau courant, il est probable que
    // cette méthode ne soit jamais utilisé dans le cas ou on préfère améliorer le
    // code !

    /**
     * Réinitialise le score d'un niveau spécifique dans un monde donné.
     * 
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
     * 
     * @param world Le numéro du monde (1 ou 2).
     * @return Le nom de la section correspondante.
     * 
     * @throws IllegalArgumentException si le monde est invalide.
     */
    private static String getSectionName(int world) {
        switch (world) {
            case 1:
                return SECTION_MONDE1;
            case 2:
                return SECTION_MONDE2;
            case 3:
                return BOSS_FIGHT1;
            default:
                throw new IllegalArgumentException("Monde inconnu : " + world);
        }
    }

    // Méthode pour charger le meilleur score pour un niveau et un monde spécifiques
    public void loadBestScore(int lvl, int world) {
        bestScore = LoadScoreFromSave(lvl, world, PATH);
    }

}
