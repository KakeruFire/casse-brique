package org.openjfx.Sprites;

import org.openjfx.Levels;
import javafx.scene.canvas.GraphicsContext;

/**
 * La classe Brick est hérité de sprite et représente les briques ou une brique.
 * 
 * Les différents types de briques:
 * <ul>
 * <li><strong>Brique de n niveau de résistance</strong></li>
 * <li><strong>Brique incassable</strong> ayant une résistance négative pour les
 * dinstinguer des autres</li>
 * </ul>
 * <h4>Voici les principales méthodes de la classe:</h4>
 * <ul>
 * <li><strong>brickInit(int i)</strong> : rempli le tableau de brique allBrick
 * selon l'index du niveau souhaité i</li>
 * <li><strong>display(GraphicsContext gc)</strong> : affiche toutes les briques
 * du tableau de brique allBrick</li>
 * <li><strong>boolean isDead()</strong> : informe si la brique est 'morte'
 * (détruite -> résistance à 0)</li>
 * <li><strong>dicrease()</strong> : diminue la résistance de la brique</li>
 * <li><strong>morph()</strong> : change l'apparence de la brique selon son
 * niveau de résistance</li>
 * </ul>
 * <h5>Méthode qui empêche une brique de se faire anhiler en un coup si c'est le
 * cas</h5>
 * <ul>
 * <li><strong>setLoopStart(long loop)</strong> : Methode qui fait que loopStart
 * a la valeur du tour de boucle actuel et fait en sorte aussi que la brique
 * devient invincible</li>
 * <li><strong>setLoopStop(long loop)</strong> : Methode qui fait que loopStop
 * devient le tour de boucle ou la brique doit redevenir vincible</li>
 * <li><strong>resetInvincible()</strong> : Methode qui rend la brique vincible
 * en renitialisant invincible, loopStart et loopStop par leur valeur par
 * défaut</li>
 * <li><strong>isMoment()</strong> : Methode qui calcul le moment ou la brique
 * doit redevenir vincible. Et si ce moment est venu alors la brique redevenient
 * vincible</li>
 * </ul>
 * 
 * @author Elias Dai
 * @version 2.5
 */

public class Brick extends Sprite {

    // Constante
    private static final int brickWidth = 80;// Longueur d'une brique. 80 de base
    private static final int brickHeight = 20;// Hauteur d'une brique. 20 de base
    private static final int gap = 5;// Espace qu'il y a entre les briques
    private String[] brickImage = new String[3];// Images des briques classiques

    private static Brick[][] allBrick = new Brick[Levels.getBrickRows()][Levels.getBrickCols()]; // Tableau contenant
                                                                                                 // les
                                                                                                 // briques

    // Attribut d'instance
    private int resistance;
    // Rendre la brique invicible pendant une fraction de seconde pour éviter un
    // soucis de collision:
    private boolean invincible;// Si la brique est invincible ou non
    private long loopStart = -1; // tour de boucle quand la balle est devenu invincible
    private long loopStop = -2; // tour de boucle quand la balle doit redevenir vincible

    // Powerup
    private PowerUp powerup;

    // Hitboxs de la Brique
    // réglages des dimensions
    private int lRWidth = this.width / 8;
    private int lRHeight = this.height / 6;

    private Hitbox up = new Hitbox(this.posX, this.posY, this.width, this.height / 2);
    private Hitbox down = new Hitbox(this.posX, this.posY + this.height / 2, this.width, this.height / 2);

    private Hitbox left = new Hitbox(this.posX, this.posY + this.lRHeight, this.lRWidth,
            this.height - 2 * this.lRHeight);
    private Hitbox right = new Hitbox(this.posX + 7 * this.lRWidth, this.posY + this.lRHeight, this.lRWidth,
            this.height - 2 * this.lRHeight);

    /**
     * Constructeur de la classe Brick.
     * Initialise tous les attributs d'instance de Brick et de Sprite.
     * 
     * @param posX       un entier qui est la position en x de la brique
     * @param posY       un entier qui est la position en x de la brique
     * @param resistance un entier qui est la resistance de la brique
     * @param imageName  un String qui est le nom de l'image de la brique
     */
    public Brick(int posX, int posY, int resistance, String imageName) {
        super(posX, posY, brickWidth, brickHeight,
                (imageName.equals("Bricks/unbreakableBrick.png") ? imageName : imageName + resistance + ".png"));
        if (resistance < -1) {
            resistance = -1;
        }
        this.resistance = resistance;
        if (resistance == -1) {
            this.invincible = true;
        } else {
            brickImage = new String[] { imageName + 1 + ".png", imageName + 2 + ".png", imageName + 3 + ".png" };
        }
    }

    /**
     * Constructeur de la classe Brick avec Powerup.
     * Initialise tous les attributs d'instance de Brick et de Sprite.
     * 
     * @param posX       un entier qui est la position en x de la brique
     * @param posY       un entier qui est la position en x de la brique
     * @param resistance un entier qui est la resistance de la brique
     * @param imageName  un String qui est le nom de l'image de la brique
     * @param powerup    un Powerup attitre a la brique
     */
    public Brick(int posX, int posY, int resistance, String imageName, PowerUp powerup) {
        super(posX, posY, brickWidth, brickHeight,
                (imageName.equals("Bricks/unbreakableBrick.png") ? imageName : imageName + resistance + ".png"));
        if (resistance < -1) {
            resistance = -1;
        }
        this.resistance = resistance;
        if (resistance == -1) {
            this.invincible = true;
        } else {
            brickImage = new String[] { imageName + 1 + ".png", imageName + 2 + ".png", imageName + 3 + ".png" };
        }
        this.powerup = powerup;
    }

    /**
     * Méthode qui permet d'obtenir gap qui est l'espace entre les briques
     * 
     * @return gap un entier
     */
    public static int getGap() {
        return gap;
    }

    /**
     * Méthode qui permet d'obtenir brickImage le tableau des noms des images de la
     * brique selon sa resistance
     * 
     * @return brickImage un tableau de String
     */
    public String[] getBrickImage() {
        return brickImage;
    }

    //Invincibilité
    /**
     * Méthode qui permet d'obtenir le champ loopStart
     * 
     * @return un entier qui est la valeur de loopStart
     */
    public long getLoopStart() {
        return this.loopStart;
    }

    /**
     * Méthode qui permet d'obtenir le champ loopStop
     * 
     * @return un entier qui est la valeur de loopStop
     */
    public long getLoopStop() {
        return this.loopStop;
    }

    /**
     * Méthode qui permet d'obtenir le champ invincible
     * 
     * @return un booléen qui est la valeur de invincible
     */
    public boolean isInvincible() {
        return this.invincible;
    }

    /**
     * Méthode qui change le champ invicible selon b
     * 
     * @param b un booléen
     */
    public void setInvincible(boolean b) {
        this.invincible = b;
    }

    /**
     * Methode qui fait que loopStop devient le tour de boucle ou la brique doit
     * redevenir vincible
     * 
     * @param loop un entier étant le tour de boucle actuel
     */
    public void setLoopStop(long loop) {
        this.loopStop = loop + 15;
    }

    /**
     * Methode qui fait que loopStart a la valeur du tour de boucle actuel et fait
     * en sorte aussi que la brique devient invincible
     * 
     * @param loop un entier étant le tour de boucle actuel
     */
    public void setLoopStart(long loop) {
        this.loopStart = loop;
        this.setInvincible(true);
    }

    /**
     * Méthode qui permet d'obtenir le champ allBrick
     * 
     * @return allBrick qui est un double tableau de Brick qui sont les briques du
     *         niveau
     */
    public static Brick[][] getAllBrick() {
        return allBrick;
    }

    /**
     * Méthode qui permet d'obtenir le champ brickHeight
     * 
     * @return brickHeight un entier qui est la hauteur des briques
     */
    public static int getBrickHeight() {
        return brickHeight;
    }

    /**
     * Méthode qui permet d'obtenir le champ brickWidth
     * 
     * @return brickWidth un entier qui est la largeur des briques
     */
    public static int getBrickWidth() {
        return brickWidth;
    }

    /**
     * Méthode qui permet d'obtenir le champ resistance
     * 
     * @return resistance qui est un entier étant la résistance de la brique
     */
    public int getResistance() {
        return resistance;
    }

    /**
     * Méthode qui permet de modifier le champ resistance
     * 
     * @param resistance un entier étant la nouvelle resistance
     */
    public void setResistance(int resistance) {
        this.resistance = resistance;
    }

    /**
     * Méthode qui permet de modifier le champ allBrick
     * 
     * @param allBrick un double tableau de Brick
     */
    public static void setAllBrick(Brick[][] allBrick) {
        Brick.allBrick = allBrick;
    }

    /**
     * Méthode permettant d'obtenir le champ up
     * 
     * @return up de type Hitbox qui est la hitbox de la partie supérieure de la
     *         brique
     */
    public Hitbox getUp() {
        return this.up;
    }

    /**
     * Méthode permettant d'obtenir le champ down
     * 
     * @return down de type Hitbox qui est la hitbox de la partie inférieure de la
     *         brique
     */
    public Hitbox getDown() {
        return this.down;
    }

    /**
     * Méthode permettant d'obtenir le champ left
     * 
     * @return left de type Hitbox qui est la hitbox de la partie gauche de la
     *         brique
     */
    public Hitbox getLeft() {
        return this.left;
    }

    /**
     * Méthode permettant d'obtenir le champ right
     * 
     * @return right de type Hitbox qui est la hitbox de la partie droite de la
     *         brique
     */
    public Hitbox getRight() {
        return this.right;
    }

    /**
     * Fonction qui rempli le tableau de briques allBrick selon l'index du niveau
     * souhaité
     * 
     * @param i un entier étant l'index du niveau compris entre 0 et le nombre total
     *          de niveau existant - 1
     */
    public static void brickInit(int i) {
        Levels.generate(i);
    }
    /**
     * Méthode qui permet d'afficher les hitbox du boss
     * @param gc de type GraphicsContext qui permet de savoir sur quel GraphicsContext affiché les hitbox
     */
    public void drawH(GraphicsContext gc){
        up.drawHitbox(gc, "#F09000");
        down.drawHitbox(gc, "#38F000");
        left.drawHitbox(gc, "#0060F0");
        right.drawHitbox(gc, "#F642FF");
    }

    /**
     * affiche toutes les briques du tableau de brique allBrick
     * 
     * @param gc de type GraphicsContext qui permet de savoir sur quel
     *           GraphicsContext affiché les briques
     */
    public static void display(GraphicsContext gc) {
        for (int i = 0; i < Levels.getBrickRows(); i++) {
            for (int j = 0; j < Levels.getBrickCols(); j++) {

                if (allBrick[i][j] != null && !allBrick[i][j].isDead()) {
                    // Affichage de l'image de la brique
                    gc.drawImage(allBrick[i][j].image, allBrick[i][j].posX, allBrick[i][j].posY, brickWidth,
                            brickHeight);

                    // Vérifier si la brique a un PowerUp
                    if (allBrick[i][j].hasPowerUp()) {
                        PowerUp powerUp = allBrick[i][j].getPowerUp();
                        if (powerUp != null) {
                            gc.drawImage(powerUp.getImage(), allBrick[i][j].posX + 30, allBrick[i][j].posY, 20, 20);
                        }
                    }
                }
            }
        }

    }
    /**
     * informe si la brique est 'morte' (détruite -> résistance à 0)
     * 
     * @return true si la brique est détruite et false sinon
     */
    public boolean isDead() {
        return this.resistance == 0;
    }

    /**
     * diminue la résistance de la brique
     */
    public void dicrease() {
        this.resistance--;
        if (this.resistance < 0) {
            resistance = 0;
        }
    }

    /**
     * change l'apparence de la brique selon son niveau de résistance
     */
    public void morph() {
        this.setImage(brickImage[this.resistance - 1]);
    }

    /**
     * Methode qui rend la brique invincible
     * 
     */
    public void resetInvincible() {
        loopStart = -1;
        loopStop = -2;
        invincible = false;
    }

    /**
     * Méthode qui incrémente le champ loopStart
     */
    private void STIncrement() {
        this.loopStart++;
    }

    /**
     * Methode qui calcul le moment ou la brique doit redevenir vincible
     * Et si ce moment est venu alors la brique redevenient vincible
     */
    public void isMoment() {
        this.STIncrement();
        if (this.loopStart == this.loopStop) {
            this.resetInvincible();
        }
    }

    public PowerUp releasePowerUp() {
        PowerUp temp = powerup;
        powerup = null; // Le power-up est libéré

        return temp;
    }

    public boolean hasPowerUp() {
        return powerup != null;
    }

    public void setPowerUp(PowerUp powerUp) {
        this.powerup = powerUp;
    }

    public PowerUp getPowerUp() {
        return powerup;
    }

}
