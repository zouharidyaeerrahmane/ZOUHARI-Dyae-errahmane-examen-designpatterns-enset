package com.zouhari.gestionexpeditions.model;

import com.zouhari.gestionexpeditions.model.strategy.PolitiqueTarifaire;
import java.util.Objects;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class Troncon {

    private final Site depart;
    private final Site arrivee;
    private final double distance;
    private PolitiqueTarifaire politiqueTarifaire;

    public Troncon(Site depart, Site arrivee, double distance,
                   PolitiqueTarifaire politiqueTarifaire) {

        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException(
                    "La distance doit etre strictement positive"
            );
        }

        this.depart = Objects.requireNonNull(depart);
        this.arrivee = Objects.requireNonNull(arrivee);
        this.distance = distance;
        this.politiqueTarifaire = Objects.requireNonNull(politiqueTarifaire);
    }

    public double calculerCout(double poids) {
        return politiqueTarifaire.calculerCout(poids, distance);
    }

    public void setPolitiqueTarifaire(PolitiqueTarifaire politiqueTarifaire) {
        this.politiqueTarifaire = Objects.requireNonNull(politiqueTarifaire);
    }

    public Site getDepart() {
        return depart;
    }

    public Site getArrivee() {
        return arrivee;
    }

    public double getDistance() {
        return distance;
    }

    public PolitiqueTarifaire getPolitiqueTarifaire() {
        return politiqueTarifaire;
    }
}
