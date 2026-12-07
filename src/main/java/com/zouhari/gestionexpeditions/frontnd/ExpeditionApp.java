package com.zouhari.gestionexpeditions.frontnd;

import com.zouhari.gestionexpeditions.model.*;
import com.zouhari.gestionexpeditions.model.strategy.*;
import com.zouhari.gestionexpeditions.model.adapter.*;
import com.zouhari.gestionexpeditions.model.decorator.*;
import com.zouhari.gestionexpeditions.model.observer.*;
import com.zouhari.gestionexpeditions.security.*;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Map;

/**
 * @author ZOUHARI Dyae errahmane
 * @Pseudo dezy
 */
public class ExpeditionApp extends Application {

    private Expedition expedition;

    private final Map<String, Site> sites = Map.of(
            "Casablanca", new Site("CAS", "Casablanca", TypeSite.DEPOT),
            "Rabat", new Site("RAB", "Rabat", TypeSite.CENTRE_TRI),
            "Kenitra", new Site("KEN", "Kenitra", TypeSite.POINT_RELAIS)
    );

    private final TextField reference = new TextField("COL001");
    private final TextField poids = new TextField("2.5");
    private final TextField distance = new TextField("90");

    private final ComboBox<String> depart = new ComboBox<>();
    private final ComboBox<String> arrivee = new ComboBox<>();
    private final ComboBox<String> tarif = new ComboBox<>();
    private final ComboBox<Role> role = new ComboBox<>();

    private final CheckBox suivi = new CheckBox("Suivi renforce (+3 DH)");
    private final CheckBox manutention = new CheckBox("Manutention (+7 DH)");

    private final ListView<String> troncons = new ListView<>();

    private final Label cout = new Label("Cout total : 0.00 DH");
    private final Label etat = new Label("Etat : -");
    private final Label message = new Label("Creer une expedition.");

    @Override
    public void start(Stage stage) {

        depart.getItems().addAll("Casablanca", "Rabat", "Kenitra");
        arrivee.getItems().addAll("Casablanca", "Rabat", "Kenitra");

        depart.setValue("Casablanca");
        arrivee.setValue("Rabat");

        tarif.getItems().addAll("Standard", "Express", "Ancien tarif");
        tarif.setValue("Standard");

        role.getItems().addAll(Role.values());
        role.setValue(Role.CLIENT);

        Label titre = new Label("Gestion des expeditions");
        titre.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        GridPane formulaire = new GridPane();
        formulaire.setHgap(12);
        formulaire.setVgap(10);

        formulaire.addRow(0, new Label("Reference :"), reference,
                new Label("Poids (kg) :"), poids);

        Button creer = new Button("Nouvelle expedition");
        creer.setOnAction(e -> executer(this::creerExpedition));

        GridPane trajet = new GridPane();
        trajet.setHgap(12);
        trajet.setVgap(10);

        trajet.addRow(0, new Label("Depart :"), depart,
                new Label("Arrivee :"), arrivee);

        trajet.addRow(1, new Label("Distance (km) :"), distance,
                new Label("Tarif :"), tarif);

        Button ajouter = new Button("Ajouter le troncon");
        ajouter.setOnAction(e -> executer(this::ajouterTroncon));

        troncons.setPrefHeight(120);

        Button expedier = new Button("Expedier");
        expedier.setOnAction(e -> executer(() -> {
            verifierExpedition();
            SecurityContext.setRole(role.getValue());
            expedition.expedier();
        }));

        Button livrer = new Button("Confirmer livraison");
        livrer.setOnAction(e -> executer(() -> {
            verifierExpedition();
            SecurityContext.setRole(role.getValue());
            expedition.confirmerLivraison();
        }));

        cout.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");
        message.setWrapText(true);

        VBox root = new VBox(12,
                titre,
                new Separator(),
                new Label("Informations du colis"),
                formulaire,
                creer,
                new Separator(),
                new Label("Ajouter un troncon"),
                trajet,
                new HBox(15, suivi, manutention),
                ajouter,
                new Label("Itineraire"),
                troncons,
                new HBox(30, cout, etat),
                new Separator(),
                new HBox(12, new Label("Role :"), role),
                new HBox(12, expedier, livrer),
                message
        );

        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f7f7f7;");

        ScrollPane scroll = new ScrollPane(root);
        scroll.setFitToWidth(true);

        stage.setTitle("Gestion des expeditions");
        stage.setScene(new Scene(scroll, 720, 650));
        stage.show();
    }

    private void creerExpedition() {

        Colis colis = new Colis(
                reference.getText(),
                Double.parseDouble(poids.getText())
        );

        expedition = new Expedition(colis);

        expedition.addObserver(new TableauDeBord());
        expedition.addObserver(new ServiceInformationClient());

        troncons.getItems().clear();
    }

    private void ajouterTroncon() {

        verifierExpedition();

        PolitiqueTarifaire politique = switch (tarif.getValue()) {
            case "Express" -> new TarifExpress();
            case "Ancien tarif" ->
                    new TarifAdapter(new AncienCalculateur());
            default -> new TarifStandard();
        };

        if (suivi.isSelected()) {
            politique = new SuiviRenforce(politique);
        }

        if (manutention.isSelected()) {
            politique = new ManutentionSpeciale(politique);
        }

        Troncon troncon = new Troncon(
                sites.get(depart.getValue()),
                sites.get(arrivee.getValue()),
                Double.parseDouble(distance.getText()),
                politique
        );

        expedition.ajouterTroncon(troncon);

        troncons.getItems().add(
                depart.getValue() + " -> " + arrivee.getValue()
                        + " | " + troncon.getDistance() + " km"
                        + " | " + tarif.getValue()
                        + String.format(" | %.2f DH",
                        troncon.calculerCout(expedition.getColis().getPoids()))
        );
    }

    private void verifierExpedition() {
        if (expedition == null) {
            throw new IllegalStateException(
                    "Creer une expedition d'abord."
            );
        }
    }

    private void actualiser() {

        if (expedition == null) {
            return;
        }

        etat.setText("Etat : " + expedition.getEtat().getNom());

        double total = expedition.itineraireValide()
                ? expedition.estimerCout() : 0;

        cout.setText(String.format("Cout total : %.2f DH", total));
    }

    private void executer(Runnable action) {
        try {
            action.run();
            actualiser();
            message.setText("Operation effectuee avec succes.");
        } catch (RuntimeException e) {
            message.setText("Erreur : " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}