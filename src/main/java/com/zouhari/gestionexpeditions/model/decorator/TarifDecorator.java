package com.zouhari.gestionexpeditions.model.decorator;

import com.zouhari.gestionexpeditions.model.strategy.PolitiqueTarifaire;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public abstract class TarifDecorator implements PolitiqueTarifaire {

    protected final PolitiqueTarifaire politiqueTarifaire;

    public TarifDecorator(PolitiqueTarifaire politiqueTarifaire) {
        this.politiqueTarifaire = politiqueTarifaire;
    }

    @Override
    public double calculerCout(double poids, double distance) {
        return politiqueTarifaire.calculerCout(poids, distance);
    }
}
