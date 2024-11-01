// import org.junit.jupiter.api.Test;
// import static org.junit.jupiter.api.Assertions.*;
// import org.openjfx.Sprites.Plateforme;
// import org.openjfx.Sprites.Balle;

// public class TestPlateforme {

//     @Test
//     public void testGetPWidth() {
//         assertEquals(100, Plateforme.getPWidth(), "La largeur de la plateforme devrait être 100.");
//     }

//     @Test
//     public void testGetPHeight() {
//         assertEquals(10, Plateforme.getPHeight(), "La hauteur de la plateforme devrait être 10.");
//     }

//     @Test
//     public void testEndgame_BalleSousPlateforme() {
//         Plateforme plateforme = new Plateforme(50, 50, "plateforme.png");
//         Balle balle = new Balle(60, 65, 0, 0); // Position en dessous de la plateforme

//         assertTrue(plateforme.endgame(balle), "La méthode endgame devrait retourner true si la balle est en dessous de la plateforme.");
//     }

//     @Test
//     public void testEndgame_BalleAuDessusPlateforme() {
//         Plateforme plateforme = new Plateforme(50, 50, "plateforme.png");
//         Balle balle = new Balle(60, 30, 0, 0); // Position au-dessus de la plateforme

//         assertFalse(plateforme.endgame(balle), "La méthode endgame devrait retourner false si la balle est au-dessus de la plateforme.");
//     }

//     @Test
//     public void testCheckCollision_Collision() {
//         Plateforme plateforme = new Plateforme(50, 50, "plateforme.png");
//         Balle balle = new Balle(60, 45, 0, 0); // Position entrant en collision avec la plateforme

//         assertTrue(plateforme.checkCollision(balle), "La méthode checkCollision devrait détecter une collision.");
//     }

//     @Test
//     public void testCheckCollision_PasDeCollision() {
//         Plateforme plateforme = new Plateforme(50, 50, "plateforme.png");
//         Balle balle = new Balle(200, 200, 0, 0); // Position loin de la plateforme

//         assertFalse(plateforme.checkCollision(balle), "La méthode checkCollision ne devrait pas détecter de collision.");
//     }

//     @Test
//     public void testGetSectionTouched_Section2() {
//         Plateforme plateforme = new Plateforme(0, 50, "plateforme.png");
//         Balle balle = new Balle(20, 50, 0, 0); // Position dans la 2ème section

//         assertEquals(2, plateforme.getSectionTouched(balle), "La balle devrait toucher la section 2 de la plateforme.");
//     }

//     @Test
//     public void testGetSectionTouched_Section5() {
//         Plateforme plateforme = new Plateforme(0, 50, "plateforme.png");
//         Balle balle = new Balle(65, 50, 0, 0); // Position dans la 5ème section

//         assertEquals(5, plateforme.getSectionTouched(balle), "La balle devrait toucher la section 5 de la plateforme.");
//     }

//     @Test
//     public void testGetSectionTouched_HorsDeSection() {
//         Plateforme plateforme = new Plateforme(0, 50, "plateforme.png");
//         Balle balle = new Balle(150, 50, 0, 0); // Position en dehors de la plateforme

//         assertEquals(0, plateforme.getSectionTouched(balle), "La balle ne devrait pas toucher de section.");
//     }
// }
