package com.zouhari;


import com.zouhari.gestionexpeditions.model.Colis;
import com.zouhari.gestionexpeditions.model.Site;
import com.zouhari.gestionexpeditions.model.Troncon;
import com.zouhari.gestionexpeditions.model.TypeSite;
import com.zouhari.gestionexpeditions.model.strategy.TarifExpress;
import com.zouhari.gestionexpeditions.model.strategy.TarifStandard;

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

        Colis colis = new Colis("COL001", 2.5);

        Troncon troncon = new Troncon(
                casablanca, rabat, 90, new TarifStandard()
        );

        System.out.printf("Tarif standard : %.2f DH%n",
                troncon.calculerCout(colis.getPoids()));

        troncon.setPolitiqueTarifaire(new TarifExpress());

        System.out.printf("Tarif express : %.2f DH%n",
                troncon.calculerCout(colis.getPoids()));
    }
}