package com.zouhari.gestionexpeditions.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import com.zouhari.gestionexpeditions.model.state.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class Expedition {

    private final Colis colis;
    private final List<Troncon> itineraire = new ArrayList<>();
    private EtatExpedition etat = new Preparation();

    public Expedition(Colis colis) {
        this.colis = Objects.requireNonNull(colis);
    }

    public void ajouterTroncon(Troncon troncon) {

        etat.verifierModificationItineraire();

        Objects.requireNonNull(troncon);

        if (!itineraire.isEmpty()) {
            Troncon dernier = itineraire.get(itineraire.size() - 1);

            String codeArrivee = dernier.getArrivee().getCode();

            if (codeArrivee == null ||
                    !codeArrivee.equals(troncon.getDepart().getCode())) {
                throw new IllegalArgumentException(
                        "Itineraire non continu"
                );
            }
        }

        itineraire.add(troncon);
    }

    public boolean itineraireValide() {
        return !itineraire.isEmpty();
    }

    public double estimerCout() {
        if (!itineraireValide()) {
            throw new IllegalStateException("Itineraire invalide");
        }

        return itineraire.stream()
                .mapToDouble(t -> t.calculerCout(colis.getPoids()))
                .sum();
    }

    public void expedier() {
        etat = etat.expedier(itineraireValide());
    }

    public void confirmerLivraison() {
        etat = etat.confirmerLivraison();
    }

    public EtatExpedition getEtat() {
        return etat;
    }

    public Colis getColis() {
        return colis;
    }

    public List<Troncon> getItineraire() {
        return List.copyOf(itineraire);
    }
}