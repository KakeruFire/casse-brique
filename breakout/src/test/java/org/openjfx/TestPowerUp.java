package org.openjfx;

import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;
import java.lang.annotation.Target;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Sprites.PowerUp;
import org.openjfx.Sprites.PowerUp.PowerUpType;

public class TestPowerUp {

    @BeforeEach
    public void setUp(){
        BreakOut.getInstance().getPlat().setPWidth(100);
        Breakout game = new Breakout();
    }

    
}
