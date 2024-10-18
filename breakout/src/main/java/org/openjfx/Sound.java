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
 * <li><strong>playSound(int index)</strong> : joue le bruitage audio associé à
 * l'index donné.</li>
 * <li><strong>playMusic(int index)</strong> : joue la piste audio associée à
 * l'index donné, en arrêtant tout autre son en cours.</li>
 * <li><strong>loopMusic(int index)</strong> : joue la musique associée à
 * l'index donné en boucle.</li>
 * <li><strong>stopMusic()</strong> : arrête le son en cours de lecture (s'il y en a un).</li>
 * </ul>
 * 
 * <p>
 * Pour que la lecture audio fonctionne correctement, les fichiers audio doivent
 * être situés dans le répertoire "audio" et les chemins doivent être correctement
 * configurés dans la liste des pistes et des sons.
 * </p>
 * 
 * @author Ouahid Houat
 * @version 2.0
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
        // *sounds.add("audio/");
        // Ajoute d'autres bruitages ici si nécessaire
    }

    /**
     * Vérifie la validité de l'index.
     *
     * @param index L'index à vérifier.
     * @param size  La taille maximale autorisée.
     * @throws IllegalArgumentException si l'index est invalide.
     */
    private void verifyArgument(int index, int size) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Argument non valable : " + index);
        }
    }

    /**
     * Joue le bruitage audio associé à l'index donné.
     *
     * @param index Un entier indiquant la position de la piste dans la liste.
     */
    public void playSound(int index) {
        verifyArgument(index, sounds.size());
        String soundPath = this.sounds.get(index);
        playMedia(soundPath);
    }

    /**
     * Joue la piste audio associée à l'index donné.
     * Si un autre son est en cours de lecture, il est arrêté avant de jouer la
     * nouvelle piste.
     *
     * @param index Un entier indiquant la position de la piste dans la liste.
     */
    public void playMusic(int index) {
        verifyArgument(index, tracks.size());
        stopCurrentMusic(); // Arrête la piste en cours, le cas échéant
        String trackPath = this.tracks.get(index);
        playMedia(trackPath);
    }

    /**
     * Joue la musique associée à l'index donné en argument en boucle.
     *
     * @param index Un entier qui indique quelle position du tableau choisir.
     */
    public void loopMusic(int index) {
        verifyArgument(index, tracks.size());
        stopCurrentMusic(); // Arrête la piste en cours, le cas échéant
        String trackPath = this.tracks.get(index);
        playMedia(trackPath);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
    }

    /**
     * Arrête le son en cours de lecture.
     */
    public void stopMusic() {
        stopCurrentMusic();
    }

    /**
     * Joue un fichier audio donné.
     *
     * @param path Le chemin du fichier audio à jouer.
     */
    private void playMedia(String path) {
        Media media = new Media(Paths.get(path).toUri().toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.play();
    }

    /**
     * Arrête la musique en cours si elle est jouée.
     */
    private void stopCurrentMusic() {
        if (mediaPlayer != null && mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
            mediaPlayer.stop(); // Arrête la piste en cours si elle est jouée
        }
    }
}
