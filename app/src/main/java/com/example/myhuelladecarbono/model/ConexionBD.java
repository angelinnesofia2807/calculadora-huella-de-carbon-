package com.example.myhuelladecarbono.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ConexionBD extends SQLiteOpenHelper {

    private static final String BD = "huella.db";
    private static final int VERSION = 1;

    public static final String TABLA = "registro";

    public ConexionBD(Context context) {
        super(context, BD, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS " + TABLA + " (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "km REAL, " +
                        "kwh REAL, " +
                        "comida REAL, " +
                        "total REAL)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA);
        onCreate(db);
    }
}
