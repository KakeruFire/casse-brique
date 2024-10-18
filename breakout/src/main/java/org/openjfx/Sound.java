package org.openjfx;

import java.nio.file.Paths;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class Sound {
    private MediaPlayer mediaPlayer; // Instance de MediaPlayer pour gérer la lecture audio
    private String[] liens; // Tableau de Media pour les fichiers audio

    // Constructeur
    public Sound() {
        liens = new String[10]; // Limitez le tableau selon le nombre de fichiers audio

        // Charger les fichiers audio dans le tableau
        liens[0] = "audio/OurMoment.mp3";
        liens[1] = "audio/FullBloom.mp3";
        liens[2] = "audio/FarawayEternalHolyLand.wav";
        liens[3] = "audio/";
        liens[4] = "audio/";
        liens[5] = "audio/";
        liens[6] = "audio/";
        liens[7] = "audio/";
        liens[8] = "audio/";
        liens[9] = "audio/";
    }

    /**
     * un message
     * @param index un paramètre
     */
    public void playSound(int index) {
        String s = this.liens[index];
        Media h = new Media(Paths.get(s).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.play();
    }

    public void loopSound(int index){
        String s = this.liens[index];
        Media h = new Media(Paths.get(s).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
    }

    public void stopSound(){
        mediaPlayer.stop();
    }

}
