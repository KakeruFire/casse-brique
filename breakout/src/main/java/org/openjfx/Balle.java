package org.openjfx;

public class Balle {
    private static final int largeur = 1024;
	private static final int hauteur = 768;
    private int radius;
    private double x;
    private double y;
    private int vy;
	private int vx;
    private int vmin;
    private int vmax;
        
    public Balle(int vx, int vy, int vmin, int vmax) {
        this.x= largeur / 2;
        this.y= hauteur / 2;
        this.vx=vx;
        this.vy=vy;
        this.radius=10;
        this.vmin=1;
        this.vmax=3;
    }

    // Méthode pour gérer la collision avec la raquette
    public boolean checkCollisionWithRaquette(Plateforme plateform) {
        if (this.x + radius >= plateform.getXPos() && this.x - radius <= plateform.getXPos() + plateform.getWidth() &&
            this.y + radius >= plateform.getYPos() && this.y - radius <= plateform.getYPos() + plateform.getHeight()) {
            // this.reboundVertical();
            return true;
        }
        return false;
    }

    // Méthode pour gérer la collision avec une brique
    public boolean checkCollisionWithBrique(Brique brique) {
        if (this.x + radius >= brique.getX() && this.x - radius <= brique.getX() + Brique.getLargeur() &&
            this.y + radius >= brique.getY() && this.y - radius <= brique.getY() + Brique.getHauteur()) {
            this.reboundHorizontal(); // On peut ajuster le rebond en fonction de la direction de l'impact
            return true;
        }
        return false;
    }

    public boolean checkCollisionWithWall(int hauteur, int largeur) {
        // Collision avec les bords gauche et droit
        if (this.x - radius < 0 || this.x + radius > largeur) {
            reboundHorizontal();
            // Ajuster la position pour éviter que la balle ne reste bloquée
            if (this.x - radius < 0) {
                this.x = radius; // Réinitialiser à la limite gauche
            } else if (this.x + radius > largeur) {
                this.x = largeur - radius; // Réinitialiser à la limite droite
            }
            return true;
        }
        // Collision avec les bords supérieur et inférieur
        if (this.y - radius < 0 || this.y + radius > hauteur) {
            reboundVertical();
            // Ajuster la position pour éviter que la balle ne reste bloquée
            if (this.y - radius < 0) {
                this.y = radius; // Réinitialiser à la limite supérieure
            } else if (this.y + radius > hauteur) {
                this.y = hauteur - radius; // Réinitialiser à la limite inférieure
            }
            return true;
        }
        return false;
    }
    

    // public void dessinerballe(gc balle){
    //     balle.setColor(Color.MAGENTA);
    //     balle.fillOval(x, y, radius, radius);
    // }

    // Inverser la direction horizontale
    private void reboundHorizontal() {
        vx = -vx;  // Inverser la vitesse horizontale
    }

    // Inverser la direction verticale
    private void reboundVertical() {
        vy = -vy;  // Inverser la vitesse verticale
    }

    // Méthode pour mettre à jour la position de la balle
    public void updatePosition(double deltaTime) {
        // Mettre à jour la position en fonction de la vitesse
        this.x += vx * deltaTime;
        this.y += vy * deltaTime;
    }

    public void adjustSpeed() {
        // Modifier la vitesse horizontale (vx)
        if (Math.abs(vx) < vmin) {
            vx = (vx < 0) ? -vmin : vmin;  // Si vx est trop petit, l'ajuster
        } else if (Math.abs(vx) > vmax) {
            vx = (vx < 0) ? -vmax : vmax;  // Si vx est trop grand, l'ajuster
        }
    
        // Modifier la vitesse verticale (vy)
        if (Math.abs(vy) < vmin) {
            vy = (vy < 0) ? -vmin : vmin;  // Si vy est trop petit, l'ajuster
        } else if (Math.abs(vy) > vmax) {
            vy = (vy < 0) ? -vmax : vmax;  // Si vy est trop grand, l'ajuster
        }
    }
    

    // Méthode pour vérifier les collisions avant d'appliquer le mouvement
    public void checkFutureCollisionWithWall(int hauteurmur, int largeurmur, double deltaTime) {
        // Calcul de la position prédite
        double nextX = this.x + vx * deltaTime;
        double nextY = this.y + vy * deltaTime;

        // Collision avec les bords gauche et droit
        if (nextX - radius < 0 || nextX + radius > largeurmur) {
            reboundHorizontal();
            // Réinitialiser la position après avoir rebondi
            if (nextX - radius < 0) {
                this.x = radius;
            } else if (nextX + radius > largeurmur) {
                this.x = largeurmur - radius;
            }
        }

        // Collision avec les bords supérieur et inférieur
        if (nextY - radius < 0 || nextY + radius > hauteurmur) {
            reboundVertical();
            // Réinitialiser la position après avoir rebondi
            if (nextY - radius < 0) {
                this.y = radius;
            } else if (nextY + radius > hauteurmur) {
                this.y = hauteurmur - radius;
            }
        }
    }

    // Mise à jour de la balle à chaque frame
    public void update(double deltaTime, int hauteurmur, int largeurmur, Plateforme raquette, Brique[] briques) {
        // Vérifier la future collision avant de mettre à jour la position
        checkFutureCollisionWithWall(hauteurmur, largeurmur, deltaTime);

        // Mettre à jour la position après avoir géré les collisions
        updatePosition(deltaTime);

        // Vérification des collisions avec la raquette
        checkCollisionWithRaquette(raquette);

        // Ajustement de la vitesse de la balle
        adjustSpeed();

        // Vérification des collisions avec les briques
        for (int i = 0; i < briques.length; i++) {
            if (checkCollisionWithBrique(briques[i])) {
                briques[i] = null; // Enlever la brique si collision
                break;
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'launch'");
    }
}
