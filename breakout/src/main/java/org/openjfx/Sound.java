package org.openjfx;

import java.nio.file.Paths;
import java.util.ArrayList;

import org.openjfx.Sprites.PowerUp;


import org.openjfx.Main.BreakOut;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

/**
 * La classe Sound gère la lecture des fichiers audio dans une application
 * JavaFX.
 * 
 * <p>
 * Elle permet de jouer, boucler et arrêter des pistes audio.
 * </p>
 * 
 * <p>
 * Les principales méthodes de cette classe incluent :
 * </p>
 * 
 * <ul>
 * <li><strong>playSound(int index)</strong> : joue le bruitage audio associé à
 * l'index donné.</li>
 * <li><strong>playMusic(int index)</strong> : joue la piste audio associée à
 * l'index donné, en arrêtant tout autre son en cours.</li>
 * <li><strong>loopMusic(int index)</strong> : joue la musique associée à
 * l'index donné en boucle.</li>
 * <li><strong>stopMusic()</strong> : arrête le son en cours de lecture (s'il y
 * en a un).</li>
 * </ul>
 * 
 * <p>
 * Pour que la lecture audio fonctionne correctement, les fichiers audio doivent
 * être situés dans le répertoire "audio" et les chemins doivent être
 * correctement
 * configurés dans la liste des pistes et des sons.
 * </p>
 * 
 * @author Ouahid Houat
 * @version 3.0
 */
public class Sound {
    private MediaPlayer mediaPlayer; // Instance de MediaPlayer pour gérer la lecture audio
    private final ArrayList<String> tracks; // Liste pour les musiques
    private final ArrayList<String> sounds; // Liste pour les bruitages

    /**
     * Constructeur de la classe Sound.
     * Initialise la liste des pistes audio et des bruitages.
     */
    public Sound() {
        tracks = new ArrayList<>(); // Liste pour les musiques
        sounds = new ArrayList<>(); // Liste pour les bruitages

        // Ajouter des pistes musicales
        tracks.add("src/main/resources/org/openjfx/audio/ost/01 - Blues In Velvet Room.mp3");// 0
        tracks.add("src/main/resources/org/openjfx/audio/ost/02 - Specialist.mp3");// 1
        tracks.add("src/main/resources/org/openjfx/audio/ost/03 - Justice Rip.mp3");// 2
        tracks.add("src/main/resources/org/openjfx/audio/ost/04 - The Shackled Wolves.mp3");// 3
        tracks.add("src/main/resources/org/openjfx/audio/ost/05 - Battle -Raidou-.mp3");// 4
        tracks.add("src/main/resources/org/openjfx/audio/ost/06 - Darkness.mp3");// 5
        tracks.add("src/main/resources/org/openjfx/audio/ost/07 - Distorted Flash of Light (Battle).mp3");// 6
        tracks.add("src/main/resources/org/openjfx/audio/ost/08 - Separation.mp3");// 7
        tracks.add("src/main/resources/org/openjfx/audio/ost/09 - Period ('P4D'ver.).mp3");// 8
        tracks.add("src/main/resources/org/openjfx/audio/ost/10 - Colorful World.mp3");// 9

        // Ajouter des bruitages si nécessaire
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/launchBall.mp3");// 0
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/brickDamaged.mp3");// 1
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/BrickDestroyed.mp3");// 2
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/lostBall.mp3");// 3
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/CutIn.mp3");// 4
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/superNotReady.mp3");// 5
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/FinalFlash.mp3");// 6
    }

    public ArrayList<String> getTracks() {
        return this.tracks;
    }

    public ArrayList<String> getSounds() {
        return this.sounds;
    }

    /**
     * Vérifie si l'index donné est valide pour la liste donnée.
     *
     * @param index L'index à vérifier.
     * @param size  La taille de la liste.
     */
    private void verifyIndex(int index, int size) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Index invalide : " + index);
        }
    }

    /**
     * Joue le bruitage audio associé à l'index donné.
     *
     * @param index L'index du bruitage dans la liste des sons.
     */
    public void playSound(int index) {
        verifyIndex(index, sounds.size());
        playMedia(sounds.get(index));
    }

    /**
     * Joue la piste audio associée à l'index donné.
     * Si un autre son est en cours de lecture, il est arrêté avant de jouer la
     * nouvelle piste.
     *
     * @param index L'index de la piste dans la liste des musiques.
     */
    public void playMusic(int index) {
        verifyIndex(index, tracks.size());
        String trackPath = tracks.get(index);

        // Comparer la musique en cours avec celle que l'on veut jouer
        if (mediaPlayer != null && isSameSong(mediaPlayer, trackPath)) {
            // La musique est déjà en cours de lecture, on ne fait rien
            //System.out.println("La musique est déjà en cours.");
        } else {
            // La musique est différente, on l'arrête et on joue la nouvelle musique
            stopCurrentMusic();
            playMedia(trackPath);
        }
    }

    /**
     * Joue la musique associée à l'index donné en boucle.
     *
     * @param index L'index de la piste dans la liste des musiques.
     */
    public void loopMusic(int index) {
        verifyIndex(index, tracks.size());
        String trackPath = tracks.get(index);

        // Comparer la musique en cours avec celle que l'on veut jouer en boucle
        if (mediaPlayer != null && isSameSong(mediaPlayer, trackPath)) {
            // La musique est déjà en cours de lecture en boucle, on ne fait rien
            System.out.println("La musique est déjà en cours en boucle.");
        } else {
            // La musique est différente, on l'arrête et on la joue en boucle
            stopCurrentMusic();
            playMedia(trackPath, true);
        }
    }
    public void resetMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.seek(Duration.ZERO); // Remet la musique au début
            mediaPlayer.play(); // Relance la musique
        }
    }


    /**
     * Arrête la musique en cours de lecture.
     */
    public void stopMusic() {
        stopCurrentMusic();
    }

    /**
     * Joue un fichier audio donné.
     *
     * @param path Le chemin du fichier audio à jouer.
     * @param loop Si la musique doit être jouée en boucle.
     */
    private void playMedia(String path, boolean loop) {
        Media media = new Media(Paths.get(path).toUri().toString());
        mediaPlayer = new MediaPlayer(media);
        if (loop) {
            mediaPlayer.setVolume(0.3);
            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        }
        mediaPlayer.play();
    }

    /**
     * Joue un fichier audio sans boucle.
     *
     * @param path Le chemin du fichier audio à jouer.
     */
    private void playMedia(String path) {
        playMedia(path, false);
    }

    /**
     * Arrête la musique en cours si elle est jouée.
     */
    private void stopCurrentMusic() {
        if (mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            mediaPlayer.stop();
        }
    }

    // Méthode pour comparer les musiques
    public static boolean isSameSong(MediaPlayer mediaPlayer, String newTrackPath) {
        if (mediaPlayer == null || mediaPlayer.getMedia() == null) {
            return false; // Pas de musique en cours de lecture
        }

        // Transforme le chemin du fichier en URI pour correspondre au format de la
        // source
        String newTrackUri = Paths.get(newTrackPath).toUri().toString();

        // Compare la source de la musique en cours et le chemin de la nouvelle musique
        return mediaPlayer.getMedia().getSource().equals(newTrackUri);
    }

    public static void playRightMusic(Sound ost, Sound effect) {
        switch (BreakOut.getInWhichMenu()) {
            case 0:
                ost.loopMusic(0); // Menu principal
                break;
            case 1:
                if (ost != null && !isSameSong(ost.mediaPlayer, ost.tracks.get(9))) {
                    ost.loopMusic(9); // Musique du menu 1
                }
                break;
        }
    }

    /**
     * Joue la musique correspondant au niveau sélectionné, avec une logique pour
     * chaque intervalle de niveaux.
     * 
     * @param lvl Le numéro du niveau pour lequel la musique doit être jouée.
     */
    public static void playMusicLvl(int lvl) {
        BreakOut.getOst().stopCurrentMusic(); // Stoppe toute musique en cours
        // Musique pour chaque niveau en fonction de la logique que vous aviez déjà
        if (lvl < 2) {
            BreakOut.getOst().loopMusic(2);
        } else if (lvl < 4) {
            BreakOut.getOst().loopMusic(3);
        } else if (lvl < 6) {
            BreakOut.getOst().loopMusic(4);
        } else if (lvl < 8) {
            BreakOut.getOst().loopMusic(5);
        } else {
            BreakOut.getOst().loopMusic(6);
        }
    }
    public static void playPowerUpSound(PowerUp power) {
        switch (power.toString()) {
            case "Extra Life":
                BreakOut.getEffect().playSound(8);
                break;
                case "Expand Platform":
                BreakOut.getEffect().playSound(10);
                break;
                case "Reduce Platform":
                BreakOut.getEffect().playSound(9);
                break;
                case "Death Bomb":
                BreakOut.getEffect().playSound(7);
                break;

            default:
                break;
        }
    }
}
