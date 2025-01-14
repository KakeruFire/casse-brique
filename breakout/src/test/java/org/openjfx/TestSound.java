package org.openjfx;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import java.io.File;

public class TestSound {

    @Test
    public void testCheminAudio() {
        Sound son = new Sound();
        String path = son.getTracks().get(0); // Récupère le chemin de la première piste

        // Vérifie si le fichier audio existe
        File audioFile = new File(path);
        assertTrue(audioFile.exists(), "Le fichier audio n'existe pas : " + path);
    }
}
