package org.openjfx;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

/**
 * <h1>ScoreManager</h1>
 * 
 * La classe {@code ScoreManager} est responsable de la gestion des scores élevés pour un jeu. 
 * Les scores sont organisés par mondes et niveaux, et ils sont persistés dans un fichier JSON.
 * Cette classe offre des méthodes pour charger, sauvegarder, mettre à jour et réinitialiser les scores.
 * 
 * <h2>Méthodes principales :</h2>
 * <ul>
 *   <li>{@link #getHighScore(String, String)} - Récupère le score élevé pour un monde et un niveau donnés.</li>
 *   <li>{@link #updateHighScore(String, String, int)} - Met à jour le score élevé si le nouveau score est supérieur.</li>
 *   <li>{@link #loadScores()} - Charge les scores depuis un fichier JSON.</li>
 *   <li>{@link #saveScores()} - Sauvegarde les scores dans un fichier JSON.</li>
 *   <li>{@link #resetScores()} - Réinitialise tous les scores.</li>
 * </ul>
 * 
 * <p><b>Fonctionnement :</b></p>
 * <ol>
 *   <li><b>Organisation des données :</b> Les scores sont stockés dans une structure hiérarchique :
 *       <ul>
 *           <li>Clé de premier niveau : Nom du monde (par ex., "Monde1").</li>
 *           <li>Clé de second niveau : Nom du niveau (par ex., "Niveau1").</li>
 *           <li>Valeur associée : Score élevé pour ce niveau.</li>
 *       </ul>
 *   </li>
 *   <li><b>Persistance des données :</b>
 *       Les scores sont sauvegardés dans un fichier JSON défini par {@code SCORE_FILE}.
 *       Ils sont sérialisés et désérialisés à l'aide de la bibliothèque Gson.</li>
 *   <li><b>Encapsulation :</b>
 *       Les opérations sur les scores (lecture, mise à jour, sauvegarde) sont effectuées via
 *       des méthodes publiques, tandis que les détails techniques (gestion des fichiers) sont masqués.</li>
 *   <li><b>Gestion des erreurs :</b>
 *       Les opérations d'entrée/sortie sont protégées par des blocs {@code try-catch}.
 *       En cas d'erreur (fichier introuvable, illisible), des messages d'erreur sont affichés,
 *       mais l'application continue de fonctionner avec une carte de scores vide.</li>
 * </ol>
 * 
 * <p><b>Exemple d'utilisation :</b></p>
 * <pre>
 * {@code
 * ScoreManager scoreManager = new ScoreManager();
 * 
 * // Ajouter ou mettre à jour un score
 * scoreManager.updateHighScore("Monde1", "Niveau1", 1500);
 * 
 * // Récupérer un score
 * int highScore = scoreManager.getHighScore("Monde1", "Niveau1");
 * System.out.println("Score élevé pour Monde1, Niveau1 : " + highScore);
 * 
 * // Réinitialiser les scores
 * scoreManager.resetScores();
 * }
 * </pre>
 * @author Marc Younan
 * @version 1.1
 */
public class ScoreManager {
    /**
     * Chemin du fichier JSON contenant les scores.
     * Peut être modifié pour des tests ou des configurations différentes.
     */
    static String SCORE_FILE = "Score/scores.json";

    /**
     * Carte des scores élevés organisés par monde et niveau.
     * Format : { "monde": { "niveau": score } }
     */
    private Map<String, Map<String, Integer>> highScores;

    /**
     * Constructeur par défaut. Initialise la carte des scores et charge les scores depuis le fichier.
     */
    public ScoreManager() {
        highScores = new HashMap<>();
        loadScores();
        System.out.println("Scores actuels après chargement : " + highScores);
    }

    /**
     * Récupère le score élevé pour un monde et un niveau spécifiques.
     *
     * @param monde Le nom du monde.
     * @param niveau Le nom du niveau.
     * @return Le score élevé pour le monde et le niveau spécifiés, ou 0 s'il n'y a pas de score enregistré.
     */
    public int getHighScore(String monde, String niveau) {
        return highScores.getOrDefault(monde, new HashMap<>())
                         .getOrDefault(niveau, 0);
    }

    /**
     * Met à jour le score élevé pour un monde et un niveau spécifiques.
     * Si le score fourni est supérieur au score actuel, il remplace ce dernier.
     *
     * @param monde Le nom du monde.
     * @param niveau Le nom du niveau.
     * @param score Le nouveau score à comparer et éventuellement enregistrer.
     */
    public void updateHighScore(String monde, String niveau, int score) {
        highScores.putIfAbsent(monde, new HashMap<>());
        Map<String, Integer> niveaux = highScores.get(monde);

        if (score > niveaux.getOrDefault(niveau, 0)) {
            niveaux.put(niveau, score);
            saveScores();
        }
    }

    /**
     * Charge les scores depuis le fichier JSON.
     * Si le fichier est introuvable ou invalide, la carte des scores est initialisée vide.
     */
    private void saveScores() {
        ensureDirectoryExists();
        try (Writer writer = new FileWriter(SCORE_FILE)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(highScores, writer);
            System.out.println("Scores "+ highScores+ "sauvegardés avec succès dans : " + SCORE_FILE);
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde des scores : " + e.getMessage());
        }
    }
    
    public void loadScores() {
        try (Reader reader = new FileReader(SCORE_FILE)) {
            Gson gson = new Gson();
            Type type = new TypeToken<Map<String, Map<String, Integer>>>() {}.getType();
            highScores = gson.fromJson(reader, type);
            System.out.println("Données JSON chargées : " + highScores);
            if (highScores == null) highScores = new HashMap<>();
            System.out.println("Scores chargés depuis : " + SCORE_FILE);
        } catch (FileNotFoundException e) {
            System.out.println("Fichier de scores introuvable, création d'un nouveau fichier.");
            highScores = new HashMap<>();
            saveScores();
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement des scores : " + e.getMessage());
        }
    }

    private void ensureDirectoryExists() {
        File dir = new File(SCORE_FILE).getParentFile();
        if (dir != null && !dir.exists()) {
            dir.mkdirs();
        }
    }
    
    /**
     * Réinitialise tous les scores en effaçant la carte des scores et en sauvegardant les modifications.
     */
    public void resetScores() {
        highScores.clear();
        saveScores();
    }

    public static void main(String[] args) {
        ScoreManager sm = new ScoreManager();
        
        // Vérifier les scores initialement chargés
        System.out.println("Scores initiaux : " + sm.highScores);
    
        // Mettre à jour un score et vérifier
        sm.updateHighScore("Monde1", "Niveau1", 500);
        System.out.println("Scores après mise à jour : " + sm.highScores);
    
        // Charger à nouveau pour voir si la sauvegarde a fonctionné
        sm.loadScores();
        System.out.println("Scores après rechargement : " + sm.highScores);
    }
    
}
