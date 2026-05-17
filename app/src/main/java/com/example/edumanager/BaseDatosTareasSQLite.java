package com.example.edumanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class BaseDatosTareasSQLite extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "tareas.db";
    private static final int DATABASE_VERSION = 1;

    public BaseDatosTareasSQLite(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE_TAREA = "CREATE TABLE tarea (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT," +
                "descripcion TEXT," +
                "fecha TEXT," +
                "asignatura TEXT," +
                "prioridad TEXT," +
                "estado TEXT)";

        db.execSQL(CREATE_TABLE_TAREA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS tarea");

        onCreate(db);
    }

    // =========================
    // INSERTAR TAREA
    // =========================
    public boolean insertarTarea(String titulo,
                                 String descripcion,
                                 String fecha,
                                 String asignatura,
                                 String prioridad,
                                 String estado) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("titulo", titulo);
        values.put("descripcion", descripcion);
        values.put("fecha", fecha);
        values.put("asignatura", asignatura);
        values.put("prioridad", prioridad);
        values.put("estado", estado);

        long resultado = db.insert("tarea", null, values);

        return resultado != -1;
    }

    // =========================
    // OBTENER TAREAS
    // =========================
    public List<Tarea> obtenerTareas() {

        List<Tarea> listaTareas = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM tarea", null);

        if (cursor.moveToFirst()) {

            do {

                Tarea tarea = new Tarea(
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        false
                );

                listaTareas.add(tarea);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return listaTareas;
    }

    // =========================
    // ELIMINAR TAREA
    // =========================
    public boolean eliminarTarea(String titulo) {

        SQLiteDatabase db = this.getWritableDatabase();

        int resultado = db.delete(
                "tarea",
                "TRIM(titulo)=TRIM(?)",
                new String[]{titulo.trim()}
        );

        db.close();

        return resultado > 0;
    }
}