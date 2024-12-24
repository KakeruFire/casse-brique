package org.openjfx.gamemanager;

import org.openjfx.gameHandler.BreakOut;

public class SoundManager {
    public static void playFailureSound() {
        BreakOut.getEffect().playSound(3); // Joue un son d'échec
    }
}