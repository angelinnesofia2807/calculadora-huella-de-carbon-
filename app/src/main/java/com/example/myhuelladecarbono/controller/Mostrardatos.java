package com.example.myhuelladecarbono.controller;

import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;

import com.example.myhuelladecarbono.R;
import com.example.myhuelladecarbono.model.ConexionBD;

public class Mostrardatos extends AppCompatActivity {

    TextView txtDatos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mostrardatos);

        txtDatos = findViewById(R.id.txtDatos);

        StringBuilder sb = new StringBuilder();

        ConexionBD conexion = new ConexionBD(this);
        SQLiteDatabase db = conexion.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM registro", null);

        if (cursor.moveToFirst()) {
            do {
                sb.append("Km: ").append(cursor.getDouble(cursor.getColumnIndexOrThrow("km")))
                        .append(" | kWh: ").append(cursor.getDouble(cursor.getColumnIndexOrThrow("kwh")))
                        .append(" | Comida: ").append(cursor.getDouble(cursor.getColumnIndexOrThrow("comida")))
                        .append(" | Total: ").append(cursor.getDouble(cursor.getColumnIndexOrThrow("total")))
                        .append("\n\n");
            } while (cursor.moveToNext());
        } else {
            sb.append("No hay datos guardados");
        }


        //  MOSTRAR DESPUÉS DE CERRAR LA BD
        txtDatos.setText(sb.toString());
    }
}