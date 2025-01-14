package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gamemanager.GameManager;

/**
 * La classe BossMenu représente le menu spécifique pour les combats contre les boss dans le jeu.
 * <p>
 * Elle hérite de la classe abstraite {@link Menu} et contient des boutons spécifiques pour accéder
 * aux différents combats de boss. Les actions associées aux boutons permettent de configurer
 * l'état du jeu et de charger le niveau correspondant.
 * </p>
 */
public class BossMenu extends Menu {
    // Bouton de boss de la Phase 1
    static Button btnBoss = new Button((width - btnWidth) / 2, height / 2, btnWidth, btnHeight);
    // Bouton de boss de la Phase 2
    static Button btnBoss2 = new Button((width - btnWidth) / 2, height / 2 + btnHeight + gapY, btnWidth, btnHeight);

    /**
     * Gère les clics sur les boutons du menu Boss.
     * 
     * @param mouseX La position X du clic de la souris.
     * @param mouseY La position Y du clic de la souris.
     */
    public static void handleBossButton(double mouseX, double mouseY) {
        btnBoss.action(mouseX, mouseY, () -> {
            BreakOut.setBossFight(true); // Active mode combat de boss Phase 1
            inGame(); // bascule dans l'état "en jeu"
            GameManager.chargerNiveau(); // Charge le niveau correspondant (ici le combat de boss)
        });
        btnBoss2.action(mouseX, mouseY, () -> {
            BreakOut.setBossSpace(true); // Active mode combat de boss Phase 2
            inGame();
            GameManager.chargerNiveau();
        });
        Menu.handleRetourClick(mouseX, mouseY); // Gère le clic sur le bouton retour
    }
}
