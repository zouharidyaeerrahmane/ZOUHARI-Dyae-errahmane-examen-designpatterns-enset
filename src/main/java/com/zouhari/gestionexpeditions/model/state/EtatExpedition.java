package com.zouhari.gestionexpeditions.model.state;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public interface EtatExpedition {

    void verifierModificationItineraire();

    EtatExpedition expedier(boolean itineraireValide);

    EtatExpedition confirmerLivraison();

    String getNom();
}
