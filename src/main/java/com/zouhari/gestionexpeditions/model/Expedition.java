package com.zouhari.gestionexpeditions.model;


import com.zouhari.gestionexpeditions.model.state.*;
import com.zouhari.gestionexpeditions.model.observer.ExpeditionObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
public class Expedition {

    private final Colis colis;
    private final List<Troncon> itineraire = new ArrayList<>();
    private EtatExpedition etat = new Preparation();

    private final List<ExpeditionObserver> observers = new ArrayList<>();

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
        notifyObservers();
    }

    public void confirmerLivraison() {
        etat = etat.confirmerLivraison();
        notifyObservers();
    }

    // Observer

    public void addObserver(ExpeditionObserver observer) {
        Objects.requireNonNull(observer);

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(ExpeditionObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (ExpeditionObserver observer : List.copyOf(observers)) {
            observer.update(this);
        }
    }

    // Getters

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