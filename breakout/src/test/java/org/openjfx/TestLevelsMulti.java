package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.openjfx.BrickMulti;
import org.openjfx.LevelsMulti;

public class TestLevelsMulti {

    @Test
    public void testGetBrickColsAndRows() {
        assertEquals(3, LevelsMulti.getBrickCols());
        assertEquals(12, LevelsMulti.getBrickRows());
    }

    @Test
    public void testLevelInitialization() {
        LevelsMulti.initLevels(3); // Initialisez avec 3 niveaux
        assertEquals(3, LevelsMulti.getLevel().length);
    }

}
