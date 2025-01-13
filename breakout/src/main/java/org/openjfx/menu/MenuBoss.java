package org.openjfx.menu;

import org.openjfx.Sprites.Button;
import org.openjfx.gameHandler.BreakOut;
import org.openjfx.gamemanager.GameManager;

public class MenuBoss extends Menu {

    static Button btnBoss = new Button((width - btnWidth) / 2, height / 2, btnWidth, btnHeight);
    static Button btnBoss2 = new Button((width - btnWidth) / 2, height / 2 + btnHeight + gapY, btnWidth, btnHeight);

    public static void handleBossButton(double mouseX, double mouseY) {
        btnBoss.action(mouseX, mouseY, () -> {
            BreakOut.setBossFight(true);
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
            GameManager.chargerNiveau();
        });
        btnBoss2.action(mouseX, mouseY, () -> {
            BreakOut.setBossSpace(true);
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
            GameManager.chargerNiveau();
        });
        Menu.handleRetourClick(mouseX, mouseY);
    }
}
