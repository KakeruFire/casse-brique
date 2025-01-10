package org.openjfx.Sprites;

import javafx.scene.input.KeyEvent;

/**
 * La classe abstraite {@code Start} définit les méthodes nécessaires pour gérer
 * le démarrage d'un objet avec un événement de pression de touche. Cette classe
 * sert de base pour des implémentations spécifiques où le démarrage est
 * déclenché
 * par une touche spécifique.
 * <p>
 * Les classes qui étendent {@code Start} doivent implémenter les méthodes pour
 * vérifier l'état de la touche pressée et pour démarrer l'objet.
 * </p>
 * 
 * @author Ibrir Mohamed
 */
public abstract class Start {

    /**
     * Vérifie si une touche spécifique a été pressée.
     *
     * @param event l'événement de la touche appuyée
     * @return {@code true} si la touche spécifique a été pressée, {@code false}
     *         sinon
     */
    public abstract boolean isKeyPressed(KeyEvent event);

    /**
     * Démarre le mouvement ou l'action associée à l'objet lorsqu'un événement de
     * pression de touche est détecté.
     *
     * @param event l'événement de la touche appuyée
     */
    public abstract void startBall(KeyEvent event);
}
