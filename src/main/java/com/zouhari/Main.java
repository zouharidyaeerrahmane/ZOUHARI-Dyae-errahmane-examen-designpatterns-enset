package com.zouhari;


import com.zouhari.gestionexpeditions.model.Colis;
import com.zouhari.gestionexpeditions.model.Site;
import com.zouhari.gestionexpeditions.model.Troncon;
import com.zouhari.gestionexpeditions.model.TypeSite;

import com.zouhari.gestionexpeditions.model.*;
import com.zouhari.gestionexpeditions.model.strategy.*;
import com.zouhari.gestionexpeditions.model.adapter.*;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 **/
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Site casablanca = new Site("CAS", "Casablanca", TypeSite.DEPOT);
        Site rabat = new Site("RAB", "Rabat", TypeSite.CENTRE_TRI);
        Site kenitra = new Site("KEN", "Kenitra", TypeSite.POINT_RELAIS);

        Colis colis = new Colis("COL001", 2.5);

        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(
                new Troncon(casablanca, rabat, 90, new TarifStandard())
        );

        expedition.ajouterTroncon(
                new Troncon(rabat, kenitra, 45, new TarifExpress())
        );

        System.out.println("Etat : " + expedition.getEtat().getNom());

        expedition.expedier();

        System.out.println("Etat : " + expedition.getEtat().getNom());

        try {
            expedition.ajouterTroncon(
                    new Troncon(kenitra, rabat, 45, new TarifStandard())
            );
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        expedition.confirmerLivraison();

        System.out.println("Etat : " + expedition.getEtat().getNom());

        try {
            expedition.expedier();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Etat final : " + expedition.getEtat().getNom());
    }
}