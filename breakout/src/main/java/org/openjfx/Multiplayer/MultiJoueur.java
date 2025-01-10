package org.openjfx.Multiplayer;

import javafx.scene.canvas.GraphicsContext;

import org.openjfx.Sprites.Balle;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.MenuGameOver;

/**
 * Classe MultiJoueur pour gérer le mode multijoueur du jeu.
 * Cette classe s'occupe des interactions entre les joueurs, la balle, et les
 * briques,
 * ainsi que de la logique générale du mode multijoueur.
 * 
 * @author Marc Younan
 * @version 1.7
 */
public class MultiJoueur {

    // Initialisation des plateformes des joueurs
    private static Controller joueur1 = new Controller(200, BreakOut.getScreenHeight() / 2, 20, 100,
            "plateformMulti.png");
    private static Controller joueur2 = new Controller(BreakOut.getScreenWidth() - 200, BreakOut.getScreenHeight() / 2,
            20, 100, "plateformMulti.png");

    // Référence à la balle unique du jeu
    private static Balle balle = BreakOut.getBall();

    // Gestion des scores pour le mode multijoueur
    static ScoreMulti scoreMulti = BreakOut.getScoreMulti();

    // Nombre total de niveaux pour le mode multijoueur
    private static int totalLevels = 1;

    /**
     * Retourne le contrôleur de la plateforme du joueur 1.
     * 
     * @return Le contrôleur du joueur 1.
     */
    public static Controller getPlayer1() {
        return joueur1;
    }

    /**
     * Retourne le contrôleur de la plateforme du joueur 2.
     * 
     * @return Le contrôleur du joueur 2.
     */
    public static Controller getPlayer2() {
        return joueur2;
    }

    /**
     * Réinitialise l'état du jeu pour une nouvelle partie multijoueur.
     * Cela inclut la réinitialisation des scores, la configuration des niveaux,
     * le lancement de la balle et le redémarrage du chronomètre.
     */
    public static void reset() {
        // Réinitialise les scores en début de partie
        ScoreMulti.getInstance().resetScores();

        // Initialisation des niveaux
        LevelsMulti.initLevels(totalLevels);
        balle.multiLaunch(); // Prépare et lance la balle pour le mode multijoueur
        LevelsMulti.levelInit(LevelsMulti.tableauInitMulti());
        ScoreMulti.getInstance().resetTimer();

    }

    /**
     * Boucle principale du mode multijoueur. Gère les interactions entre les
     * éléments du jeu, comme les plateformes, la balle, et les briques.
     * 
     * @param gc Le contexte graphique pour dessiner les éléments du jeu.
     */
    public static void run(GraphicsContext gc) {
        // Affiche les briques
        BrickMulti.display(gc);

        // Met à jour la position des plateformes des joueurs
        joueur1.updatePosController();
        joueur2.updatePosController();

        // Gestion de la collision de la balle avec le bas de l'écran
        if (balle.getPosY() + balle.getHeight() >= BreakOut.getScreenHeight()) {
            balle.setVy(-balle.getVy()); // Inverse la direction verticale de la balle
        }

        // Vérifie si le temps est écoulé
        if (BreakOut.getScoreMulti().isTimeUp() || BreakOut.getScoreMulti().getScoreJoueur1() == 240
                || BreakOut.getScoreMulti().getScoreJoueur2() == 240) {
            // Met à jour l'état du jeu pour signaler la fin de partie
            BreakOut.setInWhichMenu(5);
            BreakOut.setInMenu(true);
            BreakOut.setIsGameOver(true);

            // Détermine le gagnant
            if (BrickMulti.getRemainingBricksJ1() == 0) {
                MenuGameOver.setWinner("Joueur 2 gagne !");
            } else if (BrickMulti.getRemainingBricksJ2() == 0) {
                MenuGameOver.setWinner("Joueur 1 gagne !");
            } else if (BreakOut.getScoreMulti().isTimeUp()) {
                // Si le temps est écoulé, compare les scores
                int scoreJ1 = BreakOut.getScoreMulti().getScoreJoueur1();
                int scoreJ2 = BreakOut.getScoreMulti().getScoreJoueur2();
                if (scoreJ1 > scoreJ2) {
                    MenuGameOver.setWinner("Joueur 1 gagne !");
                } else if (scoreJ2 > scoreJ1) {
                    MenuGameOver.setWinner("Joueur 2 gagne !");
                } else {
                    MenuGameOver.setWinner("Égalité !");
                }
            }

            // Affiche le menu Game Over
            MenuGameOver.drawGameOverMenu(gc, true);
            return; // Termine la boucle de jeu
        }

        joueurDraw(gc);

        joueurCollision(gc);
    }

    /**
     * Méthode qui dessine les plateformes des joueurs.
     * 
     * @param gc Le contexte graphique pour dessiner les éléments du jeu.
     */
    private static void joueurDraw(GraphicsContext gc){
        joueur1.draw(gc);
        joueur2.draw(gc);
    }

    /**
     * Méthode qui gère les collisions entre les plateformes et la balle.
     * 
     * @param gc Le contexte graphique pour dessiner les éléments du jeu.
     */
    private static void joueurCollision(GraphicsContext gc){
        joueur1.collision(balle, true);
        joueur2.collision(balle, false);
    }
}
