package com.zouhari.gestionexpeditions.model;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class Colis {

    private final String reference;
    private final double poids;

    public Colis(String reference, double poids) {
        if (!Double.isFinite(poids) || poids <= 0) {
            throw new IllegalArgumentException(
                    "Le poids doit etre strictement positif"
            );
        }

        this.reference = reference;
        this.poids = poids;
    }

    public String getReference() {
        return reference;
    }

    public double getPoids() {
        return poids;
    }
}
