package org.openjfx.gamemanager;

import org.openjfx.gameHandler.BreakOut;

public class PauseManager {
    public static void pauseGame() {
        BreakOut.setIsPaused(true);
    }

    public static void resumeGame() {
        BreakOut.setIsPaused(false);
    }
}