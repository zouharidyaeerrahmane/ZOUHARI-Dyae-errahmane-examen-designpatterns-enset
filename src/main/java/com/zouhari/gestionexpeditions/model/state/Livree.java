package com.zouhari.gestionexpeditions.model.state;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class Livree implements EtatExpedition {

    @Override
    public void verifierModificationItineraire() {
        throw new IllegalStateException(
                "Modification de l'itineraire interdite"
        );
    }

    @Override
    public EtatExpedition expedier(boolean itineraireValide) {
        throw new IllegalStateException(
                "Expedition deja livree"
        );
    }

    @Override
    public EtatExpedition confirmerLivraison() {
        throw new IllegalStateException(
                "Expedition deja livree"
        );
    }

    @Override
    public String getNom() {
        return "Livree";
    }
}
