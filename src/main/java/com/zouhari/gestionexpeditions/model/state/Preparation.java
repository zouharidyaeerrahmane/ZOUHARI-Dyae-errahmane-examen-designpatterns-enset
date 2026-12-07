package com.zouhari.gestionexpeditions.model.state;


/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class Preparation implements EtatExpedition {

    @Override
    public void verifierModificationItineraire() {
        // Modification autorisee
    }

    @Override
    public EtatExpedition expedier(boolean itineraireValide) {
        if (!itineraireValide) {
            throw new IllegalStateException("Itineraire invalide");
        }

        return new EnTransit();
    }

    @Override
    public EtatExpedition confirmerLivraison() {
        throw new IllegalStateException(
                "Expedition pas encore en transit"
        );
    }

    @Override
    public String getNom() {
        return "Preparation";
    }
}