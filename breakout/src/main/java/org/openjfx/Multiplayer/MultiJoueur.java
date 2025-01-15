package org.openjfx.Multiplayer;

import javafx.scene.canvas.GraphicsContext;

import org.openjfx.Sprites.Balle;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.menu.GameOverMenu;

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
        joueur1.setPosY(BreakOut.getScreenHeight() / 2);
        joueur2.setPosY(BreakOut.getScreenHeight() / 2);
    }

    /**
     * Boucle principale du mode multijoueur. Gère les interactions entre les
     * éléments du jeu, comme les plateformes, la balle, et les briques.
     * 
     * @param gc Le contexte graphique pour dessiner les éléments du jeu.
     */
    @SuppressWarnings("unused")
    public static void run(GraphicsContext gc) {
        // Affiche les briques
        BrickMulti.display(gc);

        boolean ScoreJ1 = BreakOut.getScoreMulti().getScoreJoueur1() == 240;
        boolean ScoreJ2 = BreakOut.getScoreMulti().getScoreJoueur2() == 240;

        // Met à jour la position des plateformes des joueurs
        updatePositionJoueur();

        downCollision();

        if (checkTime()) {
            // Met à jour l'état du jeu pour signaler la fin de partie
            BreakOut.setInWhichMenu(5);
            BreakOut.setInMenu(true);
            BreakOut.setIsGameOver(true);

            // Détermine le gagnant
            String winner = determineWinner();
            GameOverMenu.setWinner(winner);

            // Affiche le menu Game Over
            GameOverMenu.drawGameOverMenu(gc, true);
            return; // Termine la boucle de jeu
        }

        joueurDraw(gc);

        joueurCollision(gc);
    }

    /**
     * Détermine le gagnant de la partie.
     * 
     * @return Une chaîne représentant le gagnant.
     */
    private static String determineWinner() {
        if (BrickMulti.getRemainingBricksJ1() == 0) {
            return "Joueur 2 gagne !";
        } else if (BrickMulti.getRemainingBricksJ2() == 0) {
            return "Joueur 1 gagne !";
        } else if (BreakOut.getScoreMulti().isTimeUp()) {
            // Si le temps est écoulé, compare les scores
            int scoreJ1 = BreakOut.getScoreMulti().getScoreJoueur1();
            int scoreJ2 = BreakOut.getScoreMulti().getScoreJoueur2();
            if (scoreJ1 > scoreJ2) {
                return "Joueur 1 gagne !";
            } else if (scoreJ2 > scoreJ1) {
                return "Joueur 2 gagne !";
            } else {
                return "Égalité !";
            }
        }
        return ""; // Ne devrait pas arriver, parce que sinon c'est un bug.
    }

    /**
     * Méthode qui dessine les plateformes des joueurs.
     * 
     * @param gc Le contexte graphique pour dessiner les éléments du jeu.
     */
    private static void joueurDraw(GraphicsContext gc) {
        joueur1.draw(gc);
        joueur2.draw(gc);
    }

    /**
     * Méthode qui gère les collisions entre les plateformes et la balle.
     * 
     * @param gc Le contexte graphique pour dessiner les éléments du jeu.
     */
    private static void joueurCollision(GraphicsContext gc) {
        joueur1.collision(balle, true);
        joueur2.collision(balle, false);
    }

    /**
     * Méthode qui vérifie si le temps est écoulé.
     * 
     * @return true si le temps est écoulé ou qu'un des joueurs a cassé toutes les
     *         briques de l'autre, sinon false.
     */
    private static boolean checkTime() {
        boolean ScoreJ1 = BreakOut.getScoreMulti().getScoreJoueur1() == 240;
        boolean ScoreJ2 = BreakOut.getScoreMulti().getScoreJoueur2() == 240;

        return BreakOut.getScoreMulti().isTimeUp() || ScoreJ1 || ScoreJ2;
    }

    /**
     * Met à jour la position des plateformes des joueurs
     */
    private static void updatePositionJoueur() {
        joueur1.updatePosController(balle);
        joueur2.updatePosController(balle);
    }

    /**
     * Gestion de la collision de la balle avec le bas de l'écran
     */
    private static void downCollision() {
        if (balle.getPosY() + balle.getHeight() * 3 >= BreakOut.getScreenHeight()) {
            balle.setVy(-Math.abs(balle.getVy())); // Inverse la direction verticale de la balle
        }
    }
}