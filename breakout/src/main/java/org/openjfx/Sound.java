package org.openjfx;

import java.nio.file.Paths;
import java.util.ArrayList;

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
 *     <li><strong>playSound(int index)</strong> : joue le bruitage audio associé à l'index donné.</li>
 *     <li><strong>playMusic(int index)</strong> : joue la piste audio associée à l'index donné, en arrêtant tout autre son en cours.</li>
 *     <li><strong>loopMusic(int index)</strong> : joue la musique associée à l'index donné en boucle.</li>
 *     <li><strong>stopSound()</strong> : arrête le son en cours de lecture.</li>
 * </ul>
 * 
 * <p>
 * Pour que la lecture audio fonctionne correctement, les fichiers audio doivent être 
 * situés dans le répertoire "audio" et les chemins doivent être correctement 
 * configurés dans la liste des pistes et des sons.
 * </p>
 * 
 * @author Ouahid Houat
 * @version 1.0
 */

public class Sound {
    private MediaPlayer mediaPlayer; // Instance de MediaPlayer pour gérer la lecture audio
    private ArrayList<String> tracks; // Liste de String pour stocker les chemins des fichiers audio
    private ArrayList<String> sounds; // Liste de String pour stocker les bruitages et les sons

    /**
     * Constructeur de la classe Sound.
     * Initialise la liste des pistes audio et des bruitages.
     */
    public Sound() {
        tracks = new ArrayList<>(); // Liste pour les musiques
        sounds = new ArrayList<>(); // Liste pour les bruitages et les sons

        // Stocker les chemins des fichiers audio
        tracks.add("audio/OurMoment.mp3");
        tracks.add("audio/FullBloom.mp3");
        tracks.add("audio/FarawayEternalHolyLand.wav");

        // Exemple de chemin pour les bruitages
        //*sounds.add("audio/");
        // Ajoute d'autres bruitages ici si nécessaire
    }

    /**
     * Joue le bruitage audio associé à l'index donné.
     *
     * @param index Un entier indiquant la position de la piste dans la liste.
     * @throws IllegalArgumentException si l'index est invalide.
     */
    public void playSound(int index) {
        if (index < 0 || index >= sounds.size()) {
            throw new IllegalArgumentException("Argument non valable : " + index);
        }
        String s = this.sounds.get(index);
        Media h = new Media(Paths.get(s).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.play();
    }

    /**
     * Joue la piste audio associée à l'index donné.
     * Si un autre son est en cours de lecture, il est arrêté avant de jouer la
     * nouvelle piste.
     *
     * @param index Un entier indiquant la position de la piste dans la liste.
     * @throws IllegalArgumentException si l'index est invalide.
     */
    public void playMusic(int index) {
        if (index < 0 || index >= tracks.size()) {
            throw new IllegalArgumentException("Argument non valable : " + index);
        }
        if (mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            mediaPlayer.stop(); // Arrête la piste en cours si elle est jouée
        }
        String s = this.tracks.get(index);
        Media h = new Media(Paths.get(s).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.play();
    }

    /**
     * Joue la musique associée à l'index donné en argument en boucle.
     *
     * @param index Un entier qui indique quelle position du tableau choisir.
     * @throws IllegalArgumentException si l'index est invalide.
     */
    public void loopMusic(int index) {
        if (index < 0 || index >= tracks.size()) {
            throw new IllegalArgumentException("Argument non valable : " + index);
        }
        if (mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            mediaPlayer.stop(); // Arrête la piste en cours si elle est jouée
        }
        String s = this.tracks.get(index);
        Media h = new Media(Paths.get(s).toUri().toString());
        mediaPlayer = new MediaPlayer(h);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
    }

    /**
     * Arrête le son en cours de lecture.
     */
    public void stopSound() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }
}
