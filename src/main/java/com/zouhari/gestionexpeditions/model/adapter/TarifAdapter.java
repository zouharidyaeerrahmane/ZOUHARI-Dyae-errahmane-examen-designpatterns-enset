package com.zouhari.gestionexpeditions.model.adapter;

import com.zouhari.gestionexpeditions.model.strategy.PolitiqueTarifaire;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class TarifAdapter implements PolitiqueTarifaire {

    private final AncienCalculateur ancienCalculateur;

    public TarifAdapter(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public double calculerCout(double poids, double distance) {

        int poidsGrammes = Math.toIntExact(Math.round(poids * 1000));

        int prixCentimes = ancienCalculateur.prixCentimes(
                poidsGrammes, distance
        );

        return prixCentimes / 100.0;
    }
}
