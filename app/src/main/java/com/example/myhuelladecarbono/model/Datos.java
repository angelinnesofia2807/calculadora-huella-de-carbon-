package com.example.myhuelladecarbono.model;


public class Datos {

    private double km;
    private double kwh;
    private double comida;

    public Datos(double km, double kwh, double comida) {
        this.km = km;
        this.kwh = kwh;
        this.comida = comida;
    }

    public double getKm() { return km; }
    public double getKwh() { return kwh; }
    public double getComida() { return comida; }
}