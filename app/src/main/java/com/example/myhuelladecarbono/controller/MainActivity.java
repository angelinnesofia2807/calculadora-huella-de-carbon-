package com.example.myhuelladecarbono.controller;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myhuelladecarbono.R;
import com.example.myhuelladecarbono.model.ConexionBD;
import com.example.myhuelladecarbono.model.Datos;
import com.example.myhuelladecarbono.model.Manager;

public class MainActivity extends AppCompatActivity {

    EditText edtkm, edtKwh, edtComida;
    Button btnCalcular, btnVerDatos;
    TextView txtResultado;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 ABRIR LA BASE DE DATOS (NECESARIO PARA DATABASE INSPECTOR)
        ConexionBD conexionBD = new ConexionBD(this);
        SQLiteDatabase db = conexionBD.getWritableDatabase();

        edtkm = findViewById(R.id.edtkm);
        edtKwh = findViewById(R.id.edtKwh);
        edtComida = findViewById(R.id.edtComida);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnVerDatos = findViewById(R.id.btnVerDatos);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(v -> {

            try {
                double km = Double.parseDouble(edtkm.getText().toString().trim());
                double kwh = Double.parseDouble(edtKwh.getText().toString().trim());
                double comida = Double.parseDouble(edtComida.getText().toString().trim());

                Datos datos = new Datos(km, kwh, comida);
                Manager manager = new Manager();

                double total = manager.calcularHuella(datos);
                manager.guardar(this, datos, total);

                txtResultado.setText("Resultado: " + total + " kg CO₂");

            } catch (Exception e) {
                Toast.makeText(this, "Ingrese todos los valores correctamente", Toast.LENGTH_SHORT).show();
            }
        });

        btnVerDatos.setOnClickListener(v ->
                startActivity(new Intent(this, Mostrardatos.class))
        );
    }
}
