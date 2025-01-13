package org.openjfx.Sprites;

import java.util.ArrayList;

import org.openjfx.gameHandler.BreakOut;

/**
 * La classe Projectile hérite de Sprite et permet de créer des projectiles
 * 
 * <h4>Voici les principales méthodes de la classe: </h4>
 * <ul>
 * <li><strong>Projectile cloneProjectile()</strong> : Méthode permettant de clôner le projectile</li>
 * <li><strong>move()</strong> : Méthode permettant de faire bouger le projectile selon son angle</li>
 * <li><strong>move(int angle)</strong> : Méthode qui fait bouger le projectile en fonction de l'angle donné.</li>
 * <li><strong>boolean isOutOfScreen()</strong> : Méthode informant si le projectile est hors de l'écran</li>
 * <li><strong>shoot()</strong> : Méthode qui permet de clôné le projectile actuel dans allProjectile</li>
 * <li><strong>shoot(double x, double y)</strong> : Méthode qui permet de clôné le projectile actuel dans allProjectile</li>
 * <li><strong>shoot(ArrayList<Projectile> list)</strong> : Méthode qui permet de clôné le projectile actuel dans l'arrayList de Projectile passé en paramètre</li>
 * <li><strong>shoot(double x, double y, ArrayList<Projectile> list)</strong> : Méthode qui permet de clôné le projectile actuel dans l'arrayList de Projectile passé en paramètre</li>
 * <li><strong>add()</strong> :  Méthode qui ajoute le projectile dans allProjectile</li>
 * <li><strong>add(ArrayList<Projectile> list)</strong> : Méthode qui ajoute le projectile de l'arrayList de Projectile passé en paramètre</li>
 * <li><strong>kill()</strong> : Méthode qui supprime le projectile de allProjectile</li>
 * <li><strong>kill(ArrayList<Projectile> list)</strong> : Méthode qui supprime le projectile de l'arrayList de Projectile passé en paramètre</li>
 * <li><strong>circle(int nb)</strong> : Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode</li>
 * <li><strong>circle(int nb, int stAngle)</strong> : Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode</li>
 * <li><strong>circle(int nb, double x, double y)</strong> : Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode</li>
 * <li><strong>circle(int nb, double x, double y, int stAngle, ArrayList<Projectile> list)</strong> : Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode</li>
 * <li><strong>circle(int nb, double x, double y, int stAngle)</strong> : Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode</li>
 * <li><strong>cross()</strong> : Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode</li>
 * <li><strong>cross(double x, double y)</strong> : Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode</li>
 * <li><strong>cross(double x, double y, int stAngle)</strong> : Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode</li>
 * <li><strong>cross(int stAngle)</strong> : Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode</li>
 * <li><strong>cross(double x, double y, int stAngle, ArrayList<Projectile> list)</strong> : Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode</li>
 * <li><strong>track(Hitbox target)</strong> : Méthode pour changer l'angle du projectile actuel pour qu'il suive la direction d'une cible</li>
 * <li><strong>track(double x, double y, Hitbox target)</strong> : Méthode pour changer l'angle du projectile actuel pour qu'il suive la direction d'une cible</li>
 * </ul>
 * 
 * @author Elias Dai et Ouahid Houat
 * @version 2.5
 */
public class Projectile extends Sprite {
    private int vx = 0; //La vitesse en x
    private int vy = 0; //La vitesse en y
    private int speed; //La vitesse générale
    private int angle = 0;//L'angle du projectile
    private static ArrayList<Projectile> allProjectile = new ArrayList<Projectile>();//Liste des projectiles

    /**
     * Constructeur de la classe Projectile qui permet d'initialiser les attributs de la classe
     * @param posX un double qui est la position en x du projectile
     * @param posY un double qui est la position en y du projectile
     * @param width un entier qui est la largeur du projectile
     * @param height un entier qui est la hauteur du projectile
     * @param speed un entier qui est la vitesse du projectile
     * @param angle un entier qui est l'angle du projectile
     * @param imageName le nom de l'image du projectile
     */
    public Projectile(double posX, double posY, int width, int height, int speed, int angle, String imageName) {
        super(posX, posY, width, height, imageName);
        this.speed = speed;
        this.vx = speed;
        this.vy = speed;
        this.angle = angle;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ allProjectile qui est l'arrayList ou sont stockés les projectiles
     * @return la valeur de allProjectile
     */
    public static ArrayList<Projectile> getAllProjectile() {
        return allProjectile;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ speed qui est la vitesse du projectile
     * @return la valeur de speed
     */
    public int getSpeed() {
        return speed;
    }
    /**
     * Méthode qui permet d'obtenir la valeur du champ angle qui est l'angle du projectile
     * Cet angle est dans le sens horaire, 0 veut dire que le projectile se dirige à droite à l'horizontal
     * @return la valeur de speed
     */
    public int getAngle() {
        return angle;
    }
    /**
     * Méthode qui permet de modifier le champ speed qui est la vitesse du projectile
     * @param speed la nouvelle vitesse
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    /**
     * Méthode qui permet de modifier le champ angle qui est l'angle du projectile
     * @param angle le nouvel angle
     */
    public void setAngle(int angle) {
        this.angle = angle;
    }

    /**
     * Méthode permettant de clôner le projectile
     * @return le clône du projectile ayant appelé cette méthode qui est de type Projectile
     */
    public Projectile cloneProjectile() {
        Projectile ret = new Projectile(this.posX, this.posY, this.width, this.height, this.speed, this.angle, "");
        ret.setImage(this.image);
        return ret;
    }

    /**
     * Méthode permettant de faire bouger le projectile selon son angle
     */
    public void move() {
        this.move(this.angle);
    }
    /**
     * Méthode qui fait bouger le projectile en fonction de l'angle donné.
     * @param angle l'angle en degrés, où 0 correspond à un mouvement horizontal vers la droite.
     */
    public void move(int angle) {

        double angleRad = Math.toRadians(angle);

        double dx = Math.cos(angleRad);
        double dy = Math.sin(angleRad);

        double vitesse = Math.max(1, Math.sqrt(vx * vx + vy * vy));

        double deplacementX = dx * vitesse / 100.0;
        double deplacementY = dy * vitesse / 100.0;

        //On fait bouger le projectile
        this.setPosX(this.posX + deplacementX);
        this.setPosY(this.posY + deplacementY);

        vx = (int) Math.round(vitesse * dx);
        vy = (int) Math.round(vitesse * dy);
    }

    /**
     * Méthode informant si le projectile est hors de l'écran
     * @return true si c'est le cas, false sinon
     */
    public boolean isOutOfScreen() {
        return this.posX < 0 || this.posX > BreakOut.getScreenWidth() || this.posY < 0
                || this.posY > BreakOut.getScreenHeight();
    }
    /**
     * Méthode qui permet de clôné le projectile actuel dans allProjectile
     */
    public void shoot() {
        Projectile projectile = cloneProjectile();
        projectile.add();
    }
    /**
     * Méthode qui permet de clôné le projectile actuel dans allProjectile
     * @param x un double qui est la position en x ou sera le nouveau projectile
     * @param y un double qui est la position en y ou sera le nouveau projectile
     */
    public void shoot(double x, double y){
        Projectile projectile = cloneProjectile();
        projectile.setPosX(x);
        projectile.setPosY(y);
        projectile.add();
    }
    /**
     * Méthode qui permet de clôné le projectile actuel dans l'arrayList de Projectile passé en paramètre
     * @param list de type ArrayList<Projectile> qui est l'arraylist de projectile ou sera ajouté le projectile clôné
     */
    public void shoot(ArrayList<Projectile> list){
        Projectile projectile = cloneProjectile();
        list.add(projectile);
    }
    /**
     * Méthode qui permet de clôné le projectile actuel dans l'arrayList de Projectile passé en paramètre
     * @param x un double qui est la position en x ou sera le nouveau projectile
     * @param y un double qui est la position en y ou sera le nouveau projectile
     * @param list de type ArrayList<Projectile> qui est l'arraylist de projectile ou sera ajouté le projectile clôné
     */
    public void shoot(double x, double y, ArrayList<Projectile> list){
        Projectile projectile = cloneProjectile();
        projectile.setPosX(x);
        projectile.setPosY(y);
        list.add(projectile);
    }
    /**
     * Méthode qui ajoute le projectile dans allProjectile
     */
    public void add(){
        allProjectile.add(this);
    }
    /**
     * Méthode qui ajoute le projectile de l'arrayList de Projectile passé en paramètre
     * @param list un arrayList de Projectile
     */
    public void add(ArrayList<Projectile> list){
        list.add(this);
    }
    /**
     * Méthode qui supprime le projectile de allProjectile
     */
    public void kill(){
        allProjectile.remove(this);
    }
    /**
     * Méthode qui supprime le projectile de l'arrayList de Projectile passé en paramètre
     * @param list un arrayList de Projectile
     */
    public void kill(ArrayList<Projectile> list){
        list.remove(this);
    }
    /**
     * Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode
     * @param nb le nombre de projectile à créer
     */
    public void circle(int nb){
        circle(nb, this.posX, this.posY);
    }
    /**
     * Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode
     * @param nb le nombre de projectile à créer
     * @param stAngle l'angle de départ
     */
    public void circle(int nb, int stAngle){
        circle(nb, this.posX, this.posY, stAngle);
    }
    /**
    * Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode
    * @param nb le nombre de projectile à créer
    * @param x un double qui est la position en x ou sera les nouveaux projectiles
    * @param y un double qui est la position en y ou sera les nouveaux projectiles
    */
    public void circle(int nb, double x, double y){
        circle(nb, x, y, 0, allProjectile);
    }
    /**
    * Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode
    * @param nb le nombre de projectile à créer
    * @param x un double qui est la position en x ou sera les nouveaux projectiles
    * @param y un double qui est la position en y ou sera les nouveaux projectiles
    * @param stAngle l'angle de départ
    */
    public void circle(int nb, double x, double y, int stAngle){
        circle(nb, x, y, stAngle, allProjectile);
    }
    /**
    * Méthode permettant de créer des projectiles tiré de manière circulaire à partir du projectile appelant cette méthode
    * @param nb le nombre de projectile à créer
    * @param x un double qui est la position en x ou sera les nouveaux projectiles
    * @param y un double qui est la position en y ou sera les nouveaux projectiles
    * @param stAngle l'angle de départ
    * @param list de type ArrayList<Projectile> qui est l'arraylist de projectile ou sera ajouté le projectile clôné
    */
    public void circle(int nb, double x, double y, int stAngle, ArrayList<Projectile> list){
        if(nb != 0){
            int agl = 360/nb; //L'angle
            //Création de nb projectile
            for (int i = 0; i < nb; i++) {
                this.shoot(x,y, list);
                list.get(list.size() - 1).setAngle(stAngle + i*agl); //On change l'angle du dernier projectile qui a été créer
            }
        }
    }
    /**
     * Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode
     */
    public void cross(){
        circle(4);
    }
    /**
     * Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode
     * @param x un double qui est la position en x ou sera les nouveaux projectiles
     * @param y un double qui est la position en y ou sera les nouveaux projectiles
     */
    public void cross(double x, double y){
        circle(4, x, y);
    }
    /**
     * Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode
     * @param x un double qui est la position en x ou sera les nouveaux projectiles
     * @param y un double qui est la position en y ou sera les nouveaux projectiles
     * @param stAngle l'angle de départ
     */
    public void cross(double x, double y, int stAngle){
        circle(4, x, y, stAngle);
    }
    /**
     * Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode
     * @param stAngle l'angle de départ
     */
    public void cross(int stAngle){
        circle(4, stAngle);
    }
    /**
     * Méthode permettant de créer des projectiles tiré en 'croix' à partir du projectile appellant cette méthode
     * @param x un double qui est la position en x ou sera les nouveaux projectiles
     * @param y un double qui est la position en y ou sera les nouveaux projectiles
     * @param stAngle l'angle de départ
     * @param list de type ArrayList<Projectile> qui est l'arraylist de projectile ou sera ajouté le projectile clôné
     */
    public void cross(double x, double y, int stAngle, ArrayList<Projectile> list){
        circle(0, x, y, angle, list);
    }
    /**
     * Méthode pour changer l'angle du projectile actuel pour qu'il suive la direction d'une cible
     * @param target la cible
     */
    public void track(Hitbox target){
         track(this.posX, this.posY, target);
    }
    /**
     * Méthode pour changer l'angle du projectile actuel pour qu'il suive la direction d'une cible
     * @param target la cible
     * @param x la position en x ou est le projectile tiré
     * @param y la position en y ou est le projectile tiré
     */
    public void track(double x, double y, Hitbox target){
        // Calcul des distances horizontale et verticale entre le projectile et la cible
        double dx = target.posX - x;
        double dy = target.posY - y;

        // Calcul de l'angle en radians
       double angleRad = Math.atan2(dy, dx);

       // Conversion en degrés
       int angleDeg = (int) Math.toDegrees(angleRad);

       // Normalisation de l'angle pour qu'il soit compris entre 0° et 360°
       if (angleDeg < 0) {
           angleDeg += 360;
       }this.angle = angleDeg;
   }
}