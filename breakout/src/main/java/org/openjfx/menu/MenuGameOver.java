package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gamemanager.GameManager;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

/**
 * Classe MenuGameOver pour gérer le menu de fin de jeu (Game Over ou Victoire).
 * Cette classe contient la logique pour l'interaction utilisateur avec le menu,
 * ainsi que l'affichage des éléments graphiques pour différentes situations
 * (défaite, victoire, multijoueur).
 * 
 * @author Marc Younan
 * @version 1.0
 */
public class MenuGameOver extends Menu {

    private static String winnerMessage = "";

    // Création des boutons pour le menu GameOver
    static Button btnRetry = new Button((int) btnX, (int) (btnYStart - btnSpacing), (int) btnMenuWidth,
            (int) btnMenuHeight, () -> {
                GameManager.chargerNiveau();
                inGame();
                BreakOut.getScoreMulti().resetScores(); // Réinitialiser les scores
                BreakOut.getScoreMulti().resetTimer(); // Réinitialiser le timer si nécessaire
            });
    static Button btnMenuPrinc = new Button((int) btnX, (int) (btnYStart + btnMenuHeight), (int) btnMenuWidth,
            (int) btnMenuHeight, () -> {
                // Dans le cas ou on été dans les combats de boss:
                setGameMode();
                GameManager.resumeGame();
                notInGame();
                BreakOut.setInWhichMenu(MenuType.WORLD_MENU.getIndex()); // Revient dans le menu des mondes
            });
    static Button btnLvlSuiv = new Button((int) btnX, (int) (btnYStart + 1.5 * (btnMenuHeight + btnSpacing)),
            (int) btnMenuWidth, (int) btnMenuHeight);

    /**
     * Gère les clics dans le menu Game Over pour redémarrer le niveau, revenir au
     * menu principal ou aller au niveau suivant (si c'est possible).
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleGameOverMenu(double mouseX, double mouseY) {

        btnRetry.action(mouseX, mouseY);
        btnMenuPrinc.action(mouseX, mouseY);

        btnLvlSuiv.action(mouseX, mouseY, () -> {
            BreakOut.setCurrentLvl(BreakOut.getCurrentLvl() + 1);
            GameManager.chargerNiveau();
            inGame();
        });
    }

    /**
     * Affiche le menu de fin de jeu, avec des messages différents en cas de
     * victoire ou de défaite.
     *
     * @param gc         Le contexte graphique utilisé pour dessiner le menu
     *                   (GameOver).
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a
     *                   perdu).
     */
    public static void drawGameOverMenu(GraphicsContext gc, boolean isGameOver) {
        draw(gc, isGameOver);

        drawMultiplayerGOMenu(gc, isGameOver);

        btnRetry.draw(gc, "Retry", "#11D3BC"); // Cyan
        btnMenuPrinc.draw(gc, "Home", "#11D3BC"); // Cyan

        // Bouton "Next Level"
        if (nextLvlBtnAvailable()) {
            btnLvlSuiv.setDisable(false);
            btnLvlSuiv.draw(gc, "Next Level", "#FF9700"); // Orange
        }
        musicGameOver(isGameOver);
    }

    /**
     * Définit le message du gagnant.
     * 
     * @param message le message à afficher.
     */
    public static void setWinner(String message) {
        winnerMessage = message;
    }

    /**
     * Récupère le message du gagnant.
     * 
     * @return le message à afficher.
     */
    public static String getWinner() {
        return winnerMessage;
    }

    /**
     * Méthode qui renvoie une valeur booléenne qui dit si le bouton Next Level doit apparaître ou non.
     * Le bouton Next Level apparait seulement si on est entre le niveau 1 à 9 des mondes 1 et 2.
     * 
     * @return true si c'est le cas, sinon false.
     */
    public static boolean nextLvlBtnAvailable(){
        return BreakOut.getCurrentLvl() < 9 && !BreakOut.isMultiplayer() && !BreakOut.isBossFight() && !BreakOut.isBossSpace();
    }

    /**
     * Méthode qui dessine le menu Game Over (le background) sans les boutons.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner le menu
     *           (GameOver).
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a
     *                   perdu).
     */
    public static void draw(GraphicsContext gc, boolean isGameOver){
        // Dessiner le fond
        gc.setFill(isGameOver ? Color.web("#951C01") : Color.web("#1C951C")); // Rouge pour Game Over, Vert pour
                                                                              // Victoire
        gc.fillRect(0, 0, width, height);

        gc.setFill(Color.web("#2E3440")); // Fond gris foncé
        gc.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 30, 30);

        gc.setStroke(Color.web("#88C0D0")); // Bordure cyan pastel
        gc.setLineWidth(4);
        gc.strokeRoundRect(boxX, boxY, boxWidth, boxHeight, 30, 30);

        // Texte principal
        gc.setFill(Color.web("#ECEFF4")); // Couleur blanche
        gc.setFont(Font.font("Arial", FontWeight.BOLD, height * 0.1));
        gc.setTextAlign(TextAlignment.CENTER);
    }

    /**
     * Méthode qui dessine le menu 'Game Over' pour le mode de jeu Multiplayer.
     * 
     * @param gc Le contexte graphique utilisé pour dessiner le menu
     *           (GameOver).
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a
     *                   perdu).
     */
    public static void drawMultiplayerGOMenu(GraphicsContext gc, boolean isGameOver){
        boolean isMultiplayer = BreakOut.isMultiplayer(); // Vérifier si le mode multijoueur est activé
        // Afficher "Game Over" ou "Victory!" avec le nom du gagnant en multijoueur
        if (isMultiplayer) {
            gc.fillText(winnerMessage, width / 2, boxY + boxHeight * 0.3);
        } else {
            gc.fillText(isGameOver ? "Game Over" : "Victory!", width / 2, boxY + boxHeight * 0.2);
        }
    }

    /**
     * Méthode qui gère la musique en fonction de la valeur booléenne isGameOver.
     * 
     * @param isGameOver Indicateur si le jeu est terminé (true si le joueur a
     *                   perdu).
     */
    public static void musicGameOver(boolean isGameOver){
        if (!isGameOver) {
            BreakOut.getOst().playMusic(8);
        } else {
            BreakOut.getOst().playMusic(7);
        }
    }

    /**
     * Méthode qui met les valeurs booléennes des différents modes de jeu à false.
     */
    public static void setGameMode(){
        // Dans le cas ou on été dans les combats de boss:
        if (BreakOut.isBossFight()) {
            BreakOut.setBossFight(false);
        } else if (BreakOut.isBossSpace()) {
            BreakOut.setBossSpace(false);
        } else if (BreakOut.isMultiplayer()) {
            BreakOut.setMultiplayer(false);
        }
    }
}
