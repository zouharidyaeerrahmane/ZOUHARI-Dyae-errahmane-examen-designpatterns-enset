package com.zouhari.gestionexpeditions.model.observer;

import com.zouhari.gestionexpeditions.model.Expedition;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class ServiceInformationClient implements ExpeditionObserver {

    @Override
    public void update(Expedition expedition) {
        System.out.println("[Information client] Votre colis "
                + expedition.getColis().getReference()
                + " : " + expedition.getEtat().getNom());
    }
}