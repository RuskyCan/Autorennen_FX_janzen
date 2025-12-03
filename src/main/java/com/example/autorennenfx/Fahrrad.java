package com.example.autorennenfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;

import java.net.URL;
import java.text.DecimalFormat;

public class Fahrrad extends Fahrzeug {

    private static final Media KLINGEL;

    static {
        URL url = Fahrrad.class.getResource("/com/example/autorennenfx/klingel.wav");
        KLINGEL = (url != null) ? new Media(url.toExternalForm()) : null;
    }

    public Fahrrad(double y, Color farbe) {
        super(y, 40, farbe, 15, 0.3, 1.0);
    }

    public String getGeschwindigkeit() {
        return new DecimalFormat("000").format(geschwindigkeit * 10);
    }

    public void klingeln() {
        if (KLINGEL != null) new MediaPlayer(KLINGEL).play();
    }

    @Override
    public void anzeigen(GraphicsContext gc) {
        double x = getX();
        double y = getY();
        Color farbe = getFarbe();

        gc.setStroke(farbe);
        gc.setLineWidth(3);
        gc.setFill(Color.BLACK);

        // Räder
        gc.fillOval(x, y + 10, 25, 25);
        gc.fillOval(x + 45, y + 10, 25, 25);

        // Rahmen
        gc.setLineWidth(2);
        gc.strokeLine(x + 12, y + 22, x + 57, y + 22);
        gc.strokeLine(x + 20, y + 12, x + 48, y + 12);
        gc.strokeLine(x + 48, y + 12, x + 57, y + 22);
        gc.strokeLine(x + 20, y + 12, x + 12, y + 22);

        // Lenker
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(3);
        gc.strokeLine(x + 48, y + 6, x + 48, y + 12);
        gc.strokeLine(x + 42, y + 6, x + 54, y + 6);
        gc.strokeLine(x + 12, y + 12, x + 12, y + 6);
        gc.strokeLine(x + 2, y + 6, x + 22, y + 6);

        // Pedale
        gc.setStroke(Color.DARKGRAY);
        gc.setLineWidth(3);
        gc.strokeOval(x + 35, y + 16, 6, 6);
        gc.strokeLine(x + 38, y + 19, x + 48, y + 25);
    }
}