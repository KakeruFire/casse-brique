package org.openjfx.IA;

public class ReseauNeuronal{
    
    private Couche couche;

    public ReseauNeuronal(int nombreDeNeurones) {
        couche = new Couche(nombreDeNeurones);
    }

    public double decider(double[] entrées) {
        double[] sorties = couche.activer(entrées);
        double décision = 0;
        for (double sortie : sorties) {
            décision += sortie;
        }
        décision = Math.max(-1, Math.min(décision, 1));
        return décision;
    }

    public void ajusterPoids(double reward) {
        // Limiter le reward entre -1 et 1.5
        reward = Math.max(-1, Math.min(reward, 1));
        couche.ajusterPoids(reward);
    }

}