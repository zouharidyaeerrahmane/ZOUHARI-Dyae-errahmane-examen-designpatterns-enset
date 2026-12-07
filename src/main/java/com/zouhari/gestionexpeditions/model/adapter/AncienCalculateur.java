package com.zouhari.gestionexpeditions.model.adapter;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class AncienCalculateur {

    public int prixCentimes(int poidsGrammes, double distanceKm) {
        return Math.toIntExact(Math.round(
                500 + 8 * distanceKm + 0.15 * poidsGrammes
        ));
    }
}
