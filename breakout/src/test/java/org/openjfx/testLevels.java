package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Levels;
import org.openjfx.Sprites.Brick;

public class testLevels {
    
    @BeforeEach
    public void reset(){
        Levels.allLevelInit();
    }
    @Test
    public void testGenerate(){//On teste si tous les niveaux se génère correctement

        for(int n = 0; n < Levels.getLevel().length; n++){
            Levels.generate(n);
            for(int i = 0; i < Levels.getBrickRows(); i++){
                for(int j = 0; j < Levels.getBrickCols(); j++) {
                    if(Brick.getAllBrick()[i][j] != null){
                        assertEquals(Brick.getAllBrick()[i][j].getResistance(), Levels.getLevel()[n][i][j]);
                    }else assertEquals(Levels.getLevel()[0][i][j], 0);
                
                }
            }
        }
    }

}
