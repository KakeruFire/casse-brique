package org.openjfx.IA;

public class Couche  {
    private Neurone[] neurones;

    public Couche(int nombreDeNeurones) {
        neurones = new Neurone[nombreDeNeurones];
        for (int i = 0; i < nombreDeNeurones; i++) {
            neurones[i] = new Neurone();
        }
    }

    public double[] activer(double[] entrées) {
        double[] sorties = new double[neurones.length];
        for (int i = 0; i < neurones.length; i++) {
            sorties[i] = neurones[i].activer(entrées[i]);
        }
        return sorties;
    }

    public void ajusterPoids(double reward) {
        for (Neurone neurone : neurones) {
            neurone.ajusterPoids(reward);
        }
    }
    
}