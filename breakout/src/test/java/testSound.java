import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;
import org.openjfx.Sound;
import javafx.application.Platform;

public class TestSound {

    @Test
    public void testJouerUnSon() {
        // Vérifie si JavaFX est déjà initialisé
        if (!Platform.isFxApplicationThread()) {
            Platform.startup(() -> {
                // JavaFX est maintenant initialisé
                executerTestAudio();
            });
        } else {
            executerTestAudio(); // Lance executerTestAudio
        }
    }

    private void executerTestAudio() {
        Sound son = new Sound();
        try {
            son.playSound(0); // Indice de la musique à jouer
        } catch (Exception e) {
            fail("L'audio n'a pas été trouvé.\n" + e);
        }
    }
}
