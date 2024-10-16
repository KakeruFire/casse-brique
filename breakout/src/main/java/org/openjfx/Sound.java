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
        liens[0] = "audio/FarawayHolyLand.wav";
        liens[1] = "audio/FarawayHolyLand(Flare).wav";
        liens[2] = "/audio/FarawayEternalHolyLand.wav";
        liens[3] = "/audio/FarawayEternalHolyLand(Flare).wav";
        liens[4] = "/audio/OurMoment.wav";
        liens[5] = "/audio/BrandNewDaysTheBeginning.wav";
        liens[6] = "/audio/MassDestruction3fesReload.wav";
        liens[7] = "/audio/BlindAlley.wav";
        liens[8] = "/audio/TheJourneyIsFinallyOver.wav";
        liens[9] = "/audio/MemoriesOfYou.wav";
    }

    // Joue le son à l'index spécifié
    public void playSound(int index) {
        if (index < 0 || index >= liens.length) {
            System.err.println("Erreur: Index hors limites pour le fichier audio " + index);
            return;
        }

        if (liens[index] == null) {
            System.err.println("Erreur: Fichier audio non trouvé à l'index " + index);
            return;
        }

        // Créer un nouveau MediaPlayer pour le son choisi
        Media h = new Media(Paths.get(liens[index]).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.play(); // Joue le son
    }

    // Joue le son en boucle
    public void loopSound(int index) {
        if (index < 0 || index >= liens.length) {
            System.err.println("Erreur: Index hors limites pour le fichier audio " + index);
            return;
        }

        if (liens[index] == null) {
            System.err.println("Erreur: Fichier audio non trouvé à l'index " + index);
            return;
        }

        // Créer un nouveau MediaPlayer pour le son choisi
        Media h = new Media(Paths.get(liens[index]).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Boucle infinie
        mediaPlayer.play(); // Joue le son
    }

    // Arrête le son
    public void stopSound() {
        if (mediaPlayer != null) {
            mediaPlayer.stop(); // Arrête la lecture du son
        }
    }
}
