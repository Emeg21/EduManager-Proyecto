package com.example.edumanager;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BaseDatosAsignaturaSQLite extends SQLiteOpenHelper {

    public static final String dbName="edumanager.sqLite";
    public static final int dbversion=1;
    public static final String tableAsignatura="CREATE TABLE asignatura (id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "nombre TEXT, " +
            "descripcion TEXT, " +
            "docente TEXT)";

    public BaseDatosAsignaturaSQLite(Context context) {
        super(context, dbName, null, dbversion);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(tableAsignatura);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
