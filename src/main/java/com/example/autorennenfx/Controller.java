package com.example.autorennenfx;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

import java.util.List;

public class Controller {

    private Auto auto1;
    private Auto auto2;
    private Fahrrad bike;

    private List<Fahrzeug> alleFahrzeuge;

    @FXML
    private Canvas cvsFahrbahn;

    @FXML
    private Label lblTacho1;
    @FXML
    private Label lblTacho2;
    @FXML
    private Label lblTacho3;

    public Controller() {
        auto1 = new Auto(50, Color.RED);
        auto2 = new Auto(100, Color.BLUE);
        bike  = new Fahrrad(150, Color.GREEN);

        // Liste aller Fahrzeuge
        alleFahrzeuge = List.of(auto1, auto2, bike);
    }

    @FXML
    void actGas1(ActionEvent event) {
        auto1.beschleunigung();
    }

    @FXML
    void actBremse1(ActionEvent event) {
        auto1.bremsen();
    }

    @FXML
    void actHupe1(ActionEvent event) {
        auto1.hupen(alleFahrzeuge);
    }

    @FXML
    void actGas2(ActionEvent event) {
        auto2.beschleunigung();
    }

    @FXML
    void actBremse2(ActionEvent event) {
        auto2.bremsen();
    }

    @FXML
    void actHupe2(ActionEvent event) {
        auto2.hupen(alleFahrzeuge);
    }

    @FXML
    void actTreten(ActionEvent event) {
        bike.beschleunigung();
    }

    @FXML
    void actBremse3(ActionEvent event) {
        bike.bremsen();
    }

    @FXML
    void actKlingeln(ActionEvent event) {
        bike.klingeln();
    }

    @FXML
    public void initialize() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
            }
        };
        timer.start();
    }

    private void update() {
        GraphicsContext gc = cvsFahrbahn.getGraphicsContext2D();
        gc.clearRect(0, 0, cvsFahrbahn.getWidth(), cvsFahrbahn.getHeight());

        auto1.fahren();
        auto1.rundeGgfVollenden(cvsFahrbahn.getWidth());
        auto1.anzeigen(gc);
        lblTacho1.setText(auto1.getGeschwindigkeit());

        auto2.fahren();
        auto2.rundeGgfVollenden(cvsFahrbahn.getWidth());
        auto2.anzeigen(gc);
        lblTacho2.setText(auto2.getGeschwindigkeit());

        bike.fahren();
        bike.rundeGgfVollenden(cvsFahrbahn.getWidth());
        bike.anzeigen(gc);
        lblTacho3.setText(bike.getGeschwindigkeit());
    }
}