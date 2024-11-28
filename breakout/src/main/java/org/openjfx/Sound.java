package org.openjfx;

import java.nio.file.Paths;
import java.util.ArrayList;

import org.openjfx.Sprites.PowerUp;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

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
 * @version 2.0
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
        tracks.add("src/main/resources/org/openjfx/audio/ost/AllMyFellas.wav");// 0
        tracks.add("src/main/resources/org/openjfx/audio/ost/AllMyFellasRemix.wav");// 1
        tracks.add("src/main/resources/org/openjfx/audio/ost/FullBloom.mp3");// 2
        tracks.add("src/main/resources/org/openjfx/audio/ost/FarawayEternalHolyLand.wav");// 3
        tracks.add("src/main/resources/org/openjfx/audio/ost/OurMoment.mp3");// 4
        tracks.add("src/main/resources/org/openjfx/audio/ost/menuTheme.wav");// 5
        tracks.add("src/main/resources/org/openjfx/audio/ost/TrialOfTheGenealogy.mp3");// 6
        tracks.add("src/main/resources/org/openjfx/audio/ost/TheShackledWolves.wav");// 7

        // Ajouter des bruitages si nécessaire
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/launchBall.wav");// 0
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/breakBrick.wav");// 1
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/lostBall.wav");// 2
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/gameOver.wav");// 3
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/brickHurt.mp3");// 4
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/nope.mp3");// 5
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/bombExplodes.mp3");// 6
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/launchBomb.mp3");// 7
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/ExtraLife.mp3");// 8
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/PlatformReduction.mp3");// 9
        sounds.add("src/main/resources/org/openjfx/audio/soundEffect/PlatformExtends.mp3");// 10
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
            System.out.println("La musique est déjà en cours.");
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
            System.out.println("NEW OST");
            stopCurrentMusic();
            playMedia(trackPath, true);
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
                if (ost != null && !isSameSong(ost.mediaPlayer, ost.tracks.get(5))) {
                    ost.loopMusic(5); // Musique du menu 1
                }
                break;
            case 5:
                effect.playSound(3); // Effet sonore spécifique
                break;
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
