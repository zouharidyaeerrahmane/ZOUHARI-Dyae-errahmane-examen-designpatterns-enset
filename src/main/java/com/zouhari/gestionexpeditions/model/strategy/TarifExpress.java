package com.zouhari.gestionexpeditions.model.strategy;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class TarifExpress implements PolitiqueTarifaire {

    @Override
    public double calculerCout(double poids, double distance) {
        return 10 + 0.12 * distance + 2 * poids;
    }
}
