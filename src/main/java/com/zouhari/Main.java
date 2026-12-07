package com.zouhari;


import com.zouhari.gestionexpeditions.model.Colis;
import com.zouhari.gestionexpeditions.model.Site;
import com.zouhari.gestionexpeditions.model.Troncon;
import com.zouhari.gestionexpeditions.model.TypeSite;
import com.zouhari.gestionexpeditions.model.strategy.TarifExpress;
import com.zouhari.gestionexpeditions.model.strategy.TarifStandard;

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

        Troncon t1 = new Troncon(
                casablanca, rabat, 90, new TarifStandard()
        );

        Troncon t2 = new Troncon(
                rabat, kenitra, 45, new TarifExpress()
        );

        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(t1);
        expedition.ajouterTroncon(t2);

        System.out.printf("Cout expedition : %.2f DH%n",
                expedition.estimerCout());

        t2.setPolitiqueTarifaire(
                new TarifAdapter(new AncienCalculateur())
        );

        System.out.printf("Cout avec Adapter : %.2f DH%n",
                expedition.estimerCout());
    }
}