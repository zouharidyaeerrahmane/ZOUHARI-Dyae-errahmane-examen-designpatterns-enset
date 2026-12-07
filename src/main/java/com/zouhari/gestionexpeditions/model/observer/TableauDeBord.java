package com.zouhari.gestionexpeditions.model.observer;


import com.zouhari.gestionexpeditions.model.Expedition;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class TableauDeBord implements ExpeditionObserver {

    @Override
    public void update(Expedition expedition) {
        System.out.println("[Tableau de bord] Colis "
                + expedition.getColis().getReference()
                + " : " + expedition.getEtat().getNom());
    }
}
