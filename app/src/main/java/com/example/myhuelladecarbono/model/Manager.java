package com.example.myhuelladecarbono.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class Manager {

    public double calcularHuella(Datos datos) {

        double transporte = datos.getKm() * Constante.FACTOR_KM;
        double energia = datos.getKwh() * Constante.FACTOR_KWH;
        double comida = datos.getComida() * Constante.FACTOR_COMIDA;

        return transporte + energia + comida;
    }

    public void guardar(Context context, Datos datos, double total) {

        ConexionBD conexion = new ConexionBD(context);
        SQLiteDatabase db = conexion.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("km", datos.getKm());
        values.put("kwh", datos.getKwh());
        values.put("comida", datos.getComida());
        values.put("total", total);

        db.insert(ConexionBD.TABLA, null, values);

    }
}
