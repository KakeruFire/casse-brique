package org.openjfx.IA;

public class Neurone{
    
    private double poids;

    public Neurone() {
        this.poids = Math.random() - 0.5;
    }
    
    public double activer(double entrée) {
        return Math.max(0, poids * entrée);  // Fonction d'activation ReLU
    }

    public void ajusterPoids(double reward) {
        this.poids += 0.1 * reward;
    }
}