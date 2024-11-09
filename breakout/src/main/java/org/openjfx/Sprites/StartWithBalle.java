package org.openjfx.Sprites;

import javafx.scene.input.KeyEvent;

/**
 * La classe {@code StartWithBalle} est responsable de démarrer le mouvement de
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

    private static boolean isMoving = false;


    @Override
    public boolean isKeyPressed(KeyEvent event) {
        return event != null && event.getCode() == javafx.scene.input.KeyCode.SPACE;
    }

    @Override
    public void startball(KeyEvent e) {
        // Si un clic de souris ou une pression de touche a eu lieu et que le mouvement
        // n'a pas encore commencé
        if (isKeyPressed(e) && !isMoving) {
            System.out.println("espace");
            isMoving = true;
            Balle.startingBall(isMoving);
        }
    }

    /**
     * Définit l'état de mouvement de la balle.
     *
     * @param moving {@code true} pour indiquer que la balle est en mouvement,
     *               {@code false} sinon
     */
    public static void setIsMoving(boolean moving) {
        isMoving = moving;
    }
}
