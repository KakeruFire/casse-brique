package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.Brick;

public class TestLevels {

    @BeforeEach
    public void reset() {
        Levels.allLevelInit();

    }

    @Test
    public void testGenerate() {// On teste si tous les niveaux se génère correctement

        for (int n = 0; n < Levels.getLevel().length; n++) {
            try {
                Levels.generate(n);
                for (int i = 0; i < Levels.getBrickRows(); i++) {
                    for (int j = 0; j < Levels.getBrickCols(); j++) {
                        if (Brick.getAllBrick()[i][j] != null) {
                            assertEquals(Brick.getAllBrick()[i][j].getResistance(), Levels.getLevel()[n][i][j]);// On
                                                                                                                // teste
                                                                                                                // par
                                                                                                                // la
                                                                                                                // resistance
                                                                                                                // car
                                                                                                                // c'est
                                                                                                                // un
                                                                                                                // élément
                                                                                                                // simple
                                                                                                                // qui
                                                                                                                // permet
                                                                                                                // de
                                                                                                                // distingué
                                                                                                                // les
                                                                                                                // briques
                        } else {
                            assertEquals(Levels.getLevel()[n][i][j], 0);
                        }
                    }
                }
            } catch (java.lang.UnsatisfiedLinkError e) {
                e.getMessage();
            } catch (java.lang.NoClassDefFoundError e) {
                e.getMessage();
            }
        }
    }

    @Test
    public void testAleaLevel() {
        // On teste si les niveaux généré aléatoirement ne sont pas constitué que de 0.
        int c = 0;
        for (int i = 0; i < 10; i++) {
            int[][] l = Levels.aleaLevel(i);
            for (int[] t : l) {
                for (int e : t) {
                    if (e == 0) {
                        c++;
                    }
                }
            }
            assertTrue(c != (Levels.getBrickCols() * Levels.getBrickRows()));
            c = 0;
        }
    }

    @Test
    public void testAllLevelInit() {
        // On teste si les niveaux généré ne sont pas constitué que de 0.
        assertTrue(Levels.getLevel() != null);
        int c = 0;
        for (int i = 0; i < 10; i++) {
            int[][] l = Levels.getLevel()[i];
            for (int[] t : l) {
                for (int e : t) {
                    if (e == 0) {
                        c++;
                    }
                }
            }
            assertTrue(c != (Levels.getBrickCols() * Levels.getBrickRows()));
            c = 0;
        }
    }

}
