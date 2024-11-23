package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.openjfx.Main.BFPhase1;
import org.openjfx.Sprites.Brick;

public class TestBFPhase1 {
    @BeforeEach
    public void reset(){
        BFPhase1.reset();
    }
    @Test
    public void testBrickInit(){
        int count = 0;
        for(Brick[] b : BFPhase1.getBricks()){
            for(Brick br : b){
                if(br != null){
                    count++;
                }
            }
        }assertTrue(count == 20);//On vérifie si 10 briques ont été généré
    }
    @Test
    

}
