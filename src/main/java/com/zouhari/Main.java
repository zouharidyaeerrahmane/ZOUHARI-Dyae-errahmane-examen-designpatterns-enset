package com.zouhari;


import com.zouhari.gestionexpeditions.model.*;
import com.zouhari.gestionexpeditions.model.strategy.*;
import com.zouhari.gestionexpeditions.model.observer.*;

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

        ExpeditionObserver tableauDeBord = new TableauDeBord();
        ExpeditionObserver serviceClient = new ServiceInformationClient();

        expedition.addObserver(tableauDeBord);
        expedition.addObserver(serviceClient);

        System.out.println("--- Expedition ---");

        expedition.expedier();

        expedition.removeObserver(serviceClient);

        System.out.println("--- Livraison ---");

        expedition.confirmerLivraison();
    }
}