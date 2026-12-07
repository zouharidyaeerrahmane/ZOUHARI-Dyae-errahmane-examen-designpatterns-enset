package com.zouhari.gestionexpeditions;

import com.zouhari.gestionexpeditions.model.*;
import com.zouhari.gestionexpeditions.model.strategy.*;
import com.zouhari.gestionexpeditions.security.*;


public class Main {

    public static void main(String[] args) {

        Site casablanca = new Site("CAS", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);

        Colis colis = new Colis("COL001", 2.5);

        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(
                new Troncon(casablanca, rabat, 90, new TarifStandard())
        );

        System.out.println("\n--- Role CLIENT ---");

        SecurityContext.setRole(Role.CLIENT);

        try {
            expedition.expedier();
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Etat : " + expedition.getEtat().getNom());

        System.out.println("\n--- Role AGENT ---");

        SecurityContext.setRole(Role.AGENT);

        expedition.expedier();

        System.out.println("Etat : " + expedition.getEtat().getNom());

        System.out.println("\n--- Livraison par CLIENT ---");

        SecurityContext.setRole(Role.CLIENT);

        try {
            expedition.confirmerLivraison();
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Etat : " + expedition.getEtat().getNom());

        System.out.println("\n--- Livraison par AGENT ---");

        SecurityContext.setRole(Role.AGENT);

        expedition.confirmerLivraison();

        System.out.println("Etat final : "
                + expedition.getEtat().getNom());
    }
}