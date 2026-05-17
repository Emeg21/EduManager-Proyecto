package com.example.edumanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // BASE DE DATOS
    private static final String DATABASE_NAME = "ColegioDB";

    private static final int DATABASE_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // TABLA ESTUDIANTES
        db.execSQL(
                "CREATE TABLE estudiantes (" +
                        "id_estudiante INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nombre TEXT)"
        );

        // TABLA MATERIAS
        db.execSQL(
                "CREATE TABLE materias (" +
                        "id_materia INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nombre_materia TEXT)"
        );

        // TABLA NOTAS
        db.execSQL(
                "CREATE TABLE notas (" +
                        "id_nota INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "id_estudiante INTEGER, " +
                        "id_materia INTEGER, " +
                        "valor REAL, " +
                        "actividad TEXT, " +
                        "tipo_actividad TEXT, " +
                        "estado TEXT, " +
                        "FOREIGN KEY(id_estudiante) REFERENCES estudiantes(id_estudiante), " +
                        "FOREIGN KEY(id_materia) REFERENCES materias(id_materia))"
        );

        // DATOS INICIALES
        db.execSQL(
                "INSERT INTO materias (nombre_materia) VALUES " +
                        "('Matemáticas'), " +
                        "('Programación'), " +
                        "('Base de Datos'), " +
                        "('Redes de computadoras')"
        );

        db.execSQL(
                "INSERT INTO estudiantes (nombre) VALUES ('Estudiante de Prueba')"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS notas");

        db.execSQL("DROP TABLE IF EXISTS estudiantes");

        db.execSQL("DROP TABLE IF EXISTS materias");

        onCreate(db);
    }
    public boolean insertarNota(int idEst,
                                int idMat,
                                double valor,
                                String actividad,
                                String tipoActividad) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        String estado;

        if (valor < 7) {

            estado = "Bajo rendimiento";

        } else {

            estado = "Aprobado";
        }

        values.put("id_estudiante", idEst);

        values.put("id_materia", idMat);

        values.put("valor", valor);

        values.put("actividad", actividad);

        values.put("tipo_actividad", tipoActividad);

        values.put("estado", estado);

        long result = db.insert("notas", null, values);

        return result != -1;
    }
    public Cursor obtenerNotasDetalladas() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT " +
                        "n.id_nota, " +
                        "e.nombre, " +
                        "m.nombre_materia, " +
                        "n.valor, " +
                        "n.actividad, " +
                        "n.tipo_actividad, " +
                        "n.estado " +
                        "FROM notas n " +
                        "JOIN estudiantes e ON n.id_estudiante = e.id_estudiante " +
                        "JOIN materias m ON n.id_materia = m.id_materia",
                null
        );
    }
    public void eliminarNota(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(
                "notas",
                "id_nota = ?",
                new String[]{String.valueOf(id)}
        );
    }
    public boolean actualizarNotaCompleta(int id, double nuevoValor, String nuevaActividad) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        // RECALCULAR EL ESTADO ACADÉMICO AUTOMÁTICAMENTE
        String estado;
        if (nuevoValor < 7) {
            estado = "Bajo rendimiento";
        } else {
            estado = "Aprobado";
        }

        values.put("valor", nuevoValor);
        values.put("actividad", nuevaActividad);
        values.put("estado", estado);

        int result = db.update(
                "notas",
                values,
                "id_nota = ?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }
    public long insertarEstudiante(String nombre) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("nombre", nombre);

        return db.insert("estudiantes", null, values);
    }

    public int obtenerIdEstudiante(String nombre) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id_estudiante FROM estudiantes WHERE nombre = ?",
                new String[]{nombre}
        );

        if (cursor.moveToFirst()) {

            int id = cursor.getInt(0);

            cursor.close();

            return id;
        }

        cursor.close();

        return -1;
    }

    public int obtenerIdMateria(String materia) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id_materia FROM materias WHERE nombre_materia = ?",
                new String[]{materia}
        );

        if (cursor.moveToFirst()) {

            int id = cursor.getInt(0);

            cursor.close();

            return id;
        }

        cursor.close();

        return -1;
    }
}