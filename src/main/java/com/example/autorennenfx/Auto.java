package com.example.autorennenfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.List;

public class Auto extends Fahrzeug {

    private static final Media HUPE;

    static {
        URL url = Auto.class.getResource("/com/example/autorennenfx/hupe.wav");
        HUPE = (url != null) ? new Media(url.toExternalForm()) : null;
    }

    public Auto(double y, Color farbe) {
        super(y, 55, farbe, 30, 0.5, 1.5);
    }

    public String getGeschwindigkeit() {
        return new DecimalFormat("000").format(geschwindigkeit * 10);
    }

    public void hupen(List<Fahrzeug> fahrzeuge) {
        if (HUPE != null) new MediaPlayer(HUPE).play();
        else System.out.println("hupe.wav nicht gefunden!");

        double radius = 80;
        double bremswert = 0.4;

        fahrzeuge.stream()
                .filter(f -> f != this && abstandZu(f) < radius)
                .forEach(f -> f.bremsen(bremswert));
    }

    @Override
    public void anzeigen(GraphicsContext gc) {
        double x = getX();
        double y = getY();
        Color body = getFarbe();

        gc.setFill(Color.BLACK);
        double[][] reifen = {
                {x + 20, y - 8}, {x + 20, y + 26},
                {x + 80, y - 8}, {x + 80, y + 26}
        };
        for (double[] r : reifen) gc.fillOval(r[0], r[1], 20, 12);

        gc.setFill(body);
        gc.fillRect(x, y + 5, 15, 20);
        gc.fillRect(x + 15, y + 10, 20, 10);
        gc.fillRect(x + 35, y + 5, 50, 20);
        gc.fillRect(x + 60, y + 5, 8, 6);
        gc.fillRect(x + 90, y + 3, 15, 24);

        gc.setFill(Color.WHITE);
        gc.fillOval(x + 50, y + 7, 20, 15);
    }
}