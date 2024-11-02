package org.openjfx.IA;

public class RéseauNeuronal{
    
    private Couche couche;

    public RéseauNeuronal(int nombreDeNeurones) {
        couche = new Couche(nombreDeNeurones);
    }

    public double décider(double[] entrées) {
        double[] sorties = couche.activer(entrées);
        double décision = 0;
        for (double sortie : sorties) {
            décision += sortie;
        }
        return décision;
    }

    public void ajusterPoids(double reward) {
        couche.ajusterPoids(reward);
    }

}