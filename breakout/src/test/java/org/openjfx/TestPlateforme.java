package org.openjfx.Sprites;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestPlateforme {

    private Plateforme plateforme;
    private Balle balle;

    @BeforeEach
    public void setUp() {
        // Crée une plateforme à une position donnée avec une image fictive
        plateforme = new Plateforme(250, 400, "platform.png");
        balle = new Balle(5); // Crée une balle avec une vitesse initiale de 5
    }

    @Test
    public void testGetPWidth() {
        // Vérifie que la largeur de la plateforme est correcte
        assertEquals(100, Plateforme.getPWidth());
    }

    @Test
    public void testGetPHeight() {
        // Vérifie que la hauteur de la plateforme est correcte
        assertEquals(10, Plateforme.getPHeight());
    }

    @Test
    public void testEndgameWhenBallIsOut() {
        // Positionne la balle en dessous de la plateforme pour tester la méthode endgame
        balle.setPosY(405); // Position en dessous de la plateforme
        assertTrue(plateforme.endgame(balle));
    }

    @Test
    public void testEndgameWhenBallIsNotOut() {
        // Positionne la balle au-dessus de la plateforme pour vérifier que la méthode endgame retourne false
        balle.setPosY(390); // Position au-dessus de la plateforme
        assertFalse(plateforme.endgame(balle));
    }

    @Test
    public void testCheckCollisionWhenBallHitsPlatform() {
        // Positionne la balle juste au-dessus de la plateforme
        balle.setPosX(250);
        balle.setPosY(395); // Juste au-dessus de la plateforme
        assertTrue(plateforme.checkCollision(balle));
    }

    @Test
    public void testCheckCollisionWhenNoCollision() {
        // Positionne la balle en dehors de la portée de la plateforme
        balle.setPosX(200);
        balle.setPosY(395); // À gauche de la plateforme
        assertFalse(plateforme.checkCollision(balle));
    }

    @Test
    public void testGetSectionTouched() {
        // Test pour vérifier quelle section de la plateforme a été touchée par la balle
        balle.setPosX(270); // Position de la balle pour toucher une section spécifique
        int sectionTouched = plateforme.getSectionTouched(balle);
        assertTrue(sectionTouched >= 1 && sectionTouched <= 8); // Vérifie que la section est valide
    }

    @Test
    public void testGetSectionTouchedWhenNoSection() {
        // Positionne la balle en dehors de la plateforme
        balle.setPosX(400);
        assertEquals(0, plateforme.getSectionTouched(balle)); // Aucune section touchée
    }
}
