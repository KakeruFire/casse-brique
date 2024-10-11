package org.openjfx;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;



// TODO : à refaire avec MEDIAPLAYER
public class Sound {
    Clip clip;
    URL soundURL[] = new URL[1]; // Limitez le tableau à 10 si vous n'avez que 10 fichiers

    public Sound() {
        soundURL[0] = getClass().getResource("audio/FarawayHolyLand.wav");
        // soundURL[1] = getClass().getResource("audio/FarawayHolyLand(Flare).wav");
        // soundURL[2] = getClass().getResource("audio/FarawayEternalHolyLand.wav");
        // soundURL[3] = getClass().getResource("audio/FarawayEternalHolyLand(Flare).wav");
        // soundURL[4] = getClass().getResource("audio/OurMoment.wav");
        // soundURL[5] = getClass().getResource("audio/BrandNewDaysTheBeginning.wav");
        // soundURL[6] = getClass().getResource("audio/MassDestruction3fesReload.wav");
        // soundURL[7] = getClass().getResource("audio/BlindAlley.wav");
        // soundURL[8] = getClass().getResource("audio/TheJourneyIsFinallyOver.wav");
        // soundURL[9] = getClass().getResource("audio/MemoriesOfYou.wav");

        // Debugging: pour afficher chaque URL
        for (int i = 0; i < soundURL.length; i++) {
            if (soundURL[i] == null) {
                System.err.println("Erreur: Fichier audio non trouvé à l'index " + i);
            } else {
                System.out.println("Fichier audio trouvé: " + soundURL[i]);
            }
        }
    }

    public void setFile(int i) {
        try {
            if (soundURL[i] == null) {
                System.err.println("Erreur: Fichier audio non trouvé à l'index " + i);
                return;
            }
            AudioInputStream audio = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(audio);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void play() {
        if (clip != null) {
            clip.start();
        } else {
            System.err.println("Erreur: clip est nul. Assurez-vous d'avoir chargé le fichier audio.");
        }
    }

    public void loop() {
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
        }
    }
}
