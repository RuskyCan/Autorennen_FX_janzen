package com.example.autorennenfx;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.text.DecimalFormat;

public abstract class Fahrzeug {

    private double x;
    private final double y;
    private final int laenge;
    private final Color farbe;
    protected double geschwindigkeit;
    private final double maxGeschwindigkeit;
    private final double beschleunigung;
    private final double bremskraft;

    public Fahrzeug(double y, int laenge, Color farbe, double maxGeschwindigkeit, double beschleunigung, double bremskraft) {
        this.x = 100 - laenge;
        this.y = y;
        this.laenge = laenge;
        this.farbe = farbe;
        this.geschwindigkeit = 0;
        this.maxGeschwindigkeit = maxGeschwindigkeit;
        this.beschleunigung = beschleunigung;
        this.bremskraft = bremskraft;
    }

    public void beschleunigung() {
        geschwindigkeit = Math.min(geschwindigkeit + beschleunigung, maxGeschwindigkeit);
    }

    public void bremsen() {
        geschwindigkeit = Math.max(geschwindigkeit - bremskraft, 0);
    }

    public void bremsen(double wert) {
        geschwindigkeit = Math.max(geschwindigkeit - wert, 0);
    }

    public void fahren() {
        x += geschwindigkeit;
    }

    public void rundeGgfVollenden(double fensterBreite) {
        if (x > fensterBreite) x = -laenge;
    }

    public double abstandZu(Fahrzeug anderes) {
        return Math.abs(this.x - anderes.x);
    }

    public String getGeschwindigkeit() {
        return new DecimalFormat("000").format(geschwindigkeit * 10);
    }

    public abstract void anzeigen(GraphicsContext gc);

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getLaenge() {
        return laenge;
    }

    public Color getFarbe() {
        return farbe;
    }

    public Point2D getPoint() {
        return new Point2D(x, y);
    }
}