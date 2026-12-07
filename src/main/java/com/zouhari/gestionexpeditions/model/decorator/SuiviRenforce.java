package com.zouhari.gestionexpeditions.model.decorator;

import com.zouhari.gestionexpeditions.model.strategy.PolitiqueTarifaire;
/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/

public class SuiviRenforce extends TarifDecorator {

    public SuiviRenforce(PolitiqueTarifaire politiqueTarifaire) {
        super(politiqueTarifaire);
    }

    @Override
    public double calculerCout(double poids, double distance) {
        return super.calculerCout(poids, distance) + 3;
    }
}