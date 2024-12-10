package org.openjfx;

import org.openjfx.Main.BreakOut;
import org.openjfx.Main.GameManager;
import org.openjfx.Sprites.Button;

public class MenuBoss extends Menu {

    static Button btnBoss = new Button((width - btnWidth) / 2, height / 2, btnWidth, btnHeight);

    public static void handleBossButton(double mouseX, double mouseY) {
        if (btnBoss.isButtonClicked(mouseX, mouseY)) {
            BreakOut.setBossFight(true);
            BreakOut.setInMenu(false);
            BreakOut.setGameStarted(true);
            GameManager.chargerNiveau();
        }
        Menu.handleRetourClick(mouseX, mouseY);
    }
}
