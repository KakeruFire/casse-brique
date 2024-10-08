package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class Menu{

    private static final int width;
	private static final int height;

    // Position et dimensions des boutons du menu
    private double btnWidth = 300;
    private double btnHeight = 60;
    private double btnX;
    private double btnYPlay = 250;
    private double btnYSettings = 350;
    private double btnYQuit = 450;

    public Menu(int width, int height) {
        this.width = width;
        this.height = height;
        this.btnX = (width - btnWidth) / 2;
    }

    @Override
    public void start(Stage stage) throws Exception {

        Canvas canvas = new Canvas(width, height);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> run(gc)));
		tl.setCycleCount(Timeline.INDEFINITE);

        // Gère les clics dans le menu
        canvas.setOnMouseClicked(this::handleMouseClick);

		canvas.setOnMouseMoved(e ->  plateforme.setXPos(e.getX()));
        stage.setWidth(width);
        stage.setHeight(height);
        stage.setTitle("Menu du Cooking-Bricks");
        stage.setScene(new Scene(new StackPane(canvas)));

        stage.show();
        tl.play();
    }

    private void handleMouseClick(MouseEvent event) {
        if (inMenu) {
            double mouseX = event.getX();
            double mouseY = event.getY();

            //JOUER
            if (mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYPlay && mouseY <= btnYPlay + btnHeight) {
                inMenu = false;  //ça quitte le menu
                gameStarted = true; // et lance le jeu
            }
            //QUITTER
            else if (mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYQuit && mouseY <= btnYQuit + btnHeight) {
                System.exit(0);  // Quitter l'application
            }
            //PARAMETRES (jsp quoi mettre dedans, on se mettra d'accord)
            else if (mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYSettings && mouseY <= btnYSettings + btnHeight) {
                System.out.println("qqch");
            }
        }
    }

    private void drawMenu(GraphicsContext gc) {
        // Fond noir pour le menu
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, width, height);

        // Dessiner les boutons
        gc.setFill(Color.LIGHTBLUE);
        gc.fillRect(btnX, btnYPlay, btnWidth, btnHeight);
        gc.fillRect(btnX, btnYSettings, btnWidth, btnHeight);
        gc.fillRect(btnX, btnYQuit, btnWidth, btnHeight);

        // Texte des boutons
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(30));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jouer", width / 2, btnYPlay + 40);
        gc.fillText("Paramètres", width / 2, btnYSettings + 40);
        gc.fillText("Quitter", width / 2, btnYQuit + 40);
    }

    // Méthodes pour vérifier si un bouton a été cliqué
    public boolean isPlayButtonClicked(double mouseX, double mouseY) {
        return mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYPlay && mouseY <= btnYPlay + btnHeight;
    }

    public boolean isSettingsButtonClicked(double mouseX, double mouseY) {
        return mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYSettings && mouseY <= btnYSettings + btnHeight;
    }

    public boolean isQuitButtonClicked(double mouseX, double mouseY) {
        return mouseX >= btnX && mouseX <= btnX + btnWidth && mouseY >= btnYQuit && mouseY <= btnYQuit + btnHeight;
    }
}