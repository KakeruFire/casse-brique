    package org.openjfx.Sprites;

    import javafx.scene.input.KeyEvent;


    public class StartWithBalle extends Start {
        private static boolean move = false;

        // Constructeur qui accepte une instance de Balle

        @Override
        public boolean keyPressed(KeyEvent e) {
            // Vérifie si la touche pressée est la barre d'espace
                if(e != null){
                    return  e.getCode() == javafx.scene.input.KeyCode.SPACE;
                }
                return false;
        }

        @Override
        public void startball(KeyEvent e) {
            // Si un clic de souris ou une pression de touche a eu lieu et que le mouvement n'a pas encore commencé
            if (keyPressed(e) && !move) {
                System.out.println("espace");
                move = true;
                Balle.startingball(move);
            }
        }

        public static void setMove(boolean x){
            move = x;
        }

    }
