package org.openjfx;

import java.io.FileReader;
import java.io.IOException;

import org.openjfx.Sprites.Brick;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.menu.MenuMonde;

import java.util.Random;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 * La classe Levels encapsule tout ce qui concerne les niveaux du jeu
 * 
 * <h4>Voici les principales méthodes de la classe:</h4>
 * <ul>
 * <li><strong>generate(int i)</strong> : Méthode qui génère le niveau d'index i
 * et met les briques ainsi créer dans le tableau allBrick de Brick</li>
 * <li><strong>int[][] aleaLevel(int difficulty)</strong> : Methode qui génère
 * un niveau aléatoirement selon son niveau de difficulté et le renvoie.</li>
 * <li><strong> void allLevelInit()</strong> : Méthode qui génère tous les
 * niveaux dont ceux aléatoires</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 2.3
 */
public class Levels {
    private static final int brickRows = 8;// nombre de brique sur les lignes de tous les niveaux
    private static final int brickCols = 12;// nombre de brique sur les colonnes de tous les niveaux

    private static int[][][] level;// Tableaux de tous les niveaux

    /**
     * Méthode qui permet d'obtenir le champ statique level
     * 
     * @return level un triple tableau d'entier représentant tous les niveaux
     */
    public static int[][][] getLevel() {
        return level;
    }

    /**
     * Méthode qui permet d'obtenir brickCols qui est le nombre de colonnes dans un
     * niveau
     * 
     * @return la valeur de brickCols
     */
    public static int getBrickCols() {
        return brickCols;
    }

    /**
     * Méthode qui permet d'obtenir brickRows qui est le nombre de lignes dans un
     * niveau
     * 
     * @return la valeur de brickRows
     */
    public static int getBrickRows() {
        return brickRows;
    }

    /**
     * Cette méthode statique génère le Levels correspondant à l'entier i
     * et met les briques ainsi créer dans le tableau allBrick de Brick
     * 
     * @param i un entier i entre 0 et level.length - 1 qui est l'indice du niveau à
     *          générer.
     * 
     */
    public static void generate(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i >= level.length) {
            i = level.length - 1;
        }
        if(MenuMonde.getInWichWorld() == 2){
            PowerUp.resetPowerUpCount();
        }
        for (int j = 0; j < brickRows; j++) {

            for (int k = 0; k < brickCols; k++) {
                int x = k * (Brick.getBrickWidth() + Brick.getGap()) + 5;
                int y = j * (Brick.getBrickHeight() + Brick.getGap()) + Brick.getBrickHeight() + 50; // +50 pour prendre
                                                                                                     // en compte la
                                                                                                     // scorebar

                if (level[i][j][k] == 0) {
                    Brick.getAllBrick()[j][k] = null;
                } else if (level[i][j][k] == -1) {
                    Brick.getAllBrick()[j][k] = new Brick(x, y, -1, "Bricks/unbreakableBrick.png");
                } else {
                    // On choisi la couleur de la brique selon la ligne
                    String brickImage = "Bricks/";
                    switch (j) {
                        case 0:
                            brickImage += "brown";
                            break;
                        case 1:
                            brickImage += "lightGreen";
                            break;
                        case 2:
                            brickImage += "purple";
                            break;
                        case 3:
                            brickImage += "orange";
                            break;
                        case 4:
                            brickImage += "yellow";
                            break;
                        case 5:
                            brickImage += "red";
                            break;
                        case 6:
                            brickImage += "lightBlue";
                            break;
                        case 7:
                            brickImage += "blue";
                            break;
                    }
                    brickImage += "Brick";

                    // Création de la brique
                    Brick brick = new Brick(x, y, level[i][j][k], brickImage);
                    Brick.getAllBrick()[j][k] = brick;
                    
                    if(MenuMonde.getInWichWorld() == 2){
                        Random random = new Random(); // Création d'un générateur de nombres aléatoires
                        if (random.nextInt(10) < 2) { // 20% de chance d'avoir un power-up
                            PowerUp.PowerUpType powerUpType;
                            int chance = random.nextInt(100); // Générer une valeur entre 0 et 99 pour définir les
                                                            // probabilités

                            // Définir les probabilités pour chaque type de PowerUp
                            if (chance < 10) { // 10% de chance pour EXTRA_LIFE
                                powerUpType = PowerUp.PowerUpType.EXTRA_LIFE;
                            } else if (chance < 20) { // 10% de chance pour RANDOM (10% à 20%)
                                powerUpType = PowerUp.PowerUpType.RANDOM;
                            } else { // Le reste (20% à 100%) pour d'autres types
                                PowerUp.PowerUpType[] otherTypes = {
                                        PowerUp.PowerUpType.EXPAND_PLATFORM, PowerUp.PowerUpType.REDUCE_PLATFORM,
                                        PowerUp.PowerUpType.DEATH_BOMB
                                };
                                powerUpType = otherTypes[random.nextInt(otherTypes.length)];
                            }

                            // Définir l'image associée au type de power-up
                            String powerUpImage = switch (powerUpType) {
                                case RANDOM -> "random.png";
                                case EXTRA_LIFE -> "Extra Life.png";
                                case DEATH_BOMB -> "Death Bomb.png";
                                case REDUCE_PLATFORM -> "Reduce Platform.png";
                                case EXPAND_PLATFORM -> "Expand Platform.png";
                            };

                            // Créer et associer le PowerUp
                            PowerUp powerUp = new PowerUp(x, y, 30, 30, powerUpImage, powerUpType);
                            brick.setPowerUp(powerUp); // Associer le PowerUp à la brique
                        }
                    }
                }
            }
        }

    }

    /**
     * Methode qui génère un niveau aléatoirement selon son niveau de difficulté et
     * le renvoie.
     * 
     * @param difficulty
     * @return un double tableau d'entiers représentant le niveau ainsi généré
     */
    public static int[][] aleaLevel(int difficulty) {
        if (difficulty <= 0) {
            difficulty = 1;
        }

        int[][] lvl = new int[brickRows][brickCols];
        Random r = new Random();
        int a = 0;
        int b = 0;
        for (int i = 0; i < brickRows; i++) {
            for (int j = 0; j < brickCols; j++) {
                for (int k = 0; k < (int) (difficulty * 1.5); k++) {
                    a = r.nextInt(((int) (difficulty / 2) == 0) ? 1 : (int) (difficulty / 2));
                    if (a == 0) {
                        b++;
                    }
                }
                if (b >= 3) {
                    if (b >= 6) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                }
                lvl[i][j] = b;
                b = 0;
            }
        }
        return lvl;
    }

    /**
     * Méthode qui génère tous les niveaux dont ceux aléatoires
     */
    public static void allLevelInit() {
        readLevel("levels.json", 1);

        // Génération des niveaux aléatoires
        for (int i = 5; i < level.length; i++) {
            level[i] = aleaLevel(i);
            /*
             * for(int[] j : level[i]){
             * System.out.println(Arrays.toString(j));
             * }System.out.println();
             */
        }

    }

    /**
     * Méthode qui génère les niveaux préfait d'un monde se trouvant dans un fichier
     * de niveau
     * 
     * @param jsonFile un String qui est le nom du fichier où sont les niveaux
     * @param world    un entier entre 1 et 3 inclus qui est numéro du monde à
     *                 charger
     */
    private static void readLevel(String jsonFile, int world) {
        level = new int[10][brickRows][brickCols]; // Le chiffre dans le premier crochet est le nombre de niveaux;

        if (world < 1)
            world = 1;
        if (world > 3)
            world = 3;

        String worldName = "monde" + world;
        // Lire dans le fichier levels.json
        JSONParser parser = new JSONParser();

        try (FileReader reader = new FileReader("Levels/" + jsonFile)) {

            Object obj = parser.parse(reader);

            JSONObject jObj = (JSONObject) obj;
            JSONObject monde = (JSONObject) jObj.get(worldName); // Récupération des niveaux du monde

            for (int lvl = 1; lvl < 6; lvl++) {
                JSONArray stage = (JSONArray) parser.parse(monde.get("" + lvl).toString());

                for (int i = 0; i < brickRows; i++) {
                    JSONArray line = (JSONArray) stage.get(i);
                    for (int j = 0; j < brickCols; j++) {
                        level[lvl - 1][i][j] = Integer.parseInt(line.get(j).toString());
                    }
                }
            }
            reader.close();

        } catch (IOException | ParseException e) {
            System.out.println(
                    "Erreur: Le fichier levels.json a été déplacer ou supprimer, ou est invalide \n chargement de niveau aléatoire en remplacement");
            for (int i = 0; i < 5; i++) {
                level[i] = aleaLevel(i);
            }
        }
    }
}
