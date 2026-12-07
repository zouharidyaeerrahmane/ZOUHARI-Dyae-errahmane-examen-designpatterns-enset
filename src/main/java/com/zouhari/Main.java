package com.zouhari;

import com.zouhari.gestionexpeditions.model.*;
import com.zouhari.gestionexpeditions.model.strategy.*;
import com.zouhari.gestionexpeditions.model.decorator.*;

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

        System.out.printf("Cout sans options : %.2f DH%n",
                expedition.estimerCout());

        t1.setPolitiqueTarifaire(
                new SuiviRenforce(t1.getPolitiqueTarifaire())
        );

        System.out.printf("Cout avec suivi renforce : %.2f DH%n",
                expedition.estimerCout());

        t1.setPolitiqueTarifaire(
                new ManutentionSpeciale(t1.getPolitiqueTarifaire())
        );

        System.out.printf("Cout avec les deux options : %.2f DH%n",
                expedition.estimerCout());
    }
}