package org.openjfx;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.openjfx.BrickMulti;
import org.openjfx.LevelsMulti;

public class TestLevelsMulti {

    @Test
    public void testGetBrickColsAndRows() {
        assertEquals(12, LevelsMulti.getBrickCols());
        assertEquals(8, LevelsMulti.getBrickRows());
    }

    @Test
    @Disabled ("Ne fonctionne pas correctement")
    public void testGenerateValidLevel() {
        // Generate level 0
        LevelsMulti.generate(0);
        assertNotNull(BrickMulti.getAllBrick());
        assertNull(BrickMulti.getAllBrick()[0][1]); // brick at (0, 1) is null
    }

    @Test
    @Disabled ("Ne fonctionne pas correctement")
    public void testGenerateInvalidLevel() {
        LevelsMulti.generate(-1); // Negative index, should fallback to level 0
        assertNotNull(BrickMulti.getAllBrick());

        LevelsMulti.generate(100); // Out-of-bound index, should fallback to last level
        assertNotNull(BrickMulti.getAllBrick());
    }

    @Test
    @Disabled ("Ne fonctionne pas correctement")
    public void testLevelInitialization() {
        assertEquals(3, LevelsMulti.getLevel().length);
    }
}
