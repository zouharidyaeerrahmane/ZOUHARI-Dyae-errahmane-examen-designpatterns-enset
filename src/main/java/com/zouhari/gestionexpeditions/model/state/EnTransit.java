package com.zouhari.gestionexpeditions.model.state;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class EnTransit implements EtatExpedition {

    @Override
    public void verifierModificationItineraire() {
        throw new IllegalStateException(
                "Modification de l'itineraire interdite"
        );
    }

    @Override
    public EtatExpedition expedier(boolean itineraireValide) {
        throw new IllegalStateException(
                "Expedition deja en transit"
        );
    }

    @Override
    public EtatExpedition confirmerLivraison() {
        return new Livree();
    }

    @Override
    public String getNom() {
        return "En transit";
    }
}
