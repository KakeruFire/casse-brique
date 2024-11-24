package org.openjfx.Sprites;

import java.util.function.BooleanSupplier;

import org.openjfx.Sound;

import javafx.scene.input.KeyEvent;

/** La classe {@code StartWithBalle} est responsable de démarrer le mouvement de
 * la balle dans le jeu lorsque
 * la barre d'espace est pressée. Cette classe étend {@code Start} et fournit
 * les implémentations nécessaires
 * pour détecter l'événement de pression de touche et pour lancer la balle.
 * <p>
 * Une fois la barre d'espace pressée, la balle commence son mouvement. La
 * classe utilise un drapeau statique
 * {@code isMoving} pour s'assurer que la balle ne démarre qu'une seule fois.
 * </p>
 * @author Ibrir Mohamed
 */
public class StartWithBalle extends Start {
    static Sound effect = new Sound();
    /**
     * Indicateur statique pour suivre l'état de mouvement de la balle.
     * Si {@code true}, la balle est en mouvement.
     */
    private static boolean isMoving = false;

    /**
     * Détecte si la touche d'espace a été pressée.
     *
     * @param event l'événement de la touche appuyée
     * @return {@code true} si la barre d'espace a été pressée, {@code false} sinon
     */
    @Override
    public boolean isKeyPressed(KeyEvent event) {
        return event != null && event.getCode() == javafx.scene.input.KeyCode.SPACE;
    }

    /**
     * Démarre la balle si la barre d'espace a été pressée et que la balle n'est pas déjà en mouvement.
     *
     * @param event l'événement de la touche appuyée
     */
    @Override
    public void startBall(KeyEvent event) {
        if (isKeyPressed(event) && !isMoving) {
            effect.playSound(0);
            isMoving = true;
            Balle.launch(isMoving); // Active le mouvement de la balle
        }
    }

    /**
     * Définit l'état de mouvement de la balle.
     *
     * @param moving {@code true} pour indiquer que la balle est en mouvement, 
     * {@code false} sinon
     */
    public static void setIsMoving(boolean moving) {
        isMoving = moving;
    }

    public static boolean getIsMoving() {
        return isMoving;
    }
}
