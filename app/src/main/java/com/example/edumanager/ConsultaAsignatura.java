package com.example.edumanager;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class ConsultaAsignatura extends AppCompatActivity {
    Toolbar toolbar;
    int idAsignatura = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_consulta_asignatura);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //TOOLBAR
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.getOverflowIcon().setTint(getResources().getColor(android.R.color.white));
    }

    @SuppressLint("Range")
    public void buscarAsignatura(View v) {
        BaseDatosAsignaturaSQLite dbEduManager = new BaseDatosAsignaturaSQLite(this);
        final SQLiteDatabase dbEduManagerModoRead = dbEduManager.getWritableDatabase();

        TextInputEditText buscar = findViewById(R.id.consultaAsig_txtBuscar);
        TextInputEditText nombre = findViewById(R.id.consultaAsig_txtNombre);
        TextInputEditText descripcion = findViewById(R.id.consultaAsig_txtDescripcion);
        TextInputEditText docente = findViewById(R.id.consultaAsig_txtDocente);

        String valor = buscar.getText().toString().trim();

        Cursor c = dbEduManagerModoRead.rawQuery(
                "SELECT id, nombre, descripcion, docente FROM asignatura WHERE LOWER(nombre) = LOWER(?)",
                new String[]{valor}
        );

        if(c != null)
        {
            if(c.getCount()==0)
            {
                Toast.makeText(this, "No se encontraron registros en la base de datos", Toast.LENGTH_LONG).show();
            }
            else {
                c.moveToFirst();
                idAsignatura = c.getInt(c.getColumnIndex("id"));
                nombre.setText(c.getString(c.getColumnIndex("nombre")).toString());
                descripcion.setText(c.getString(c.getColumnIndex("descripcion")).toString());
                docente.setText(c.getString(c.getColumnIndex("docente")).toString());
            }
            c.close();
            dbEduManager.close();
        }
    }

    public void actualizarAsignatura(View v) {
        if (idAsignatura == -1) {
            Toast.makeText(this, "Primero busque una asignatura", Toast.LENGTH_SHORT).show();
            return;
        }
        BaseDatosAsignaturaSQLite db = new BaseDatosAsignaturaSQLite(this);
        SQLiteDatabase dbWrite = db.getWritableDatabase();

        TextInputEditText nombre = findViewById(R.id.consultaAsig_txtNombre);
        TextInputEditText descripcion = findViewById(R.id.consultaAsig_txtDescripcion);
        TextInputEditText docente = findViewById(R.id.consultaAsig_txtDocente);

        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre.getText().toString());
        valores.put("descripcion", descripcion.getText().toString());
        valores.put("docente", docente.getText().toString());

        int filas = dbWrite.update("asignatura", valores, "id=?", new String[]{String.valueOf(idAsignatura)});

        if (filas > 0) {
            Toast.makeText(this, "Asignatura actualizada correctamente", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No se pudo actualizar la asignatura", Toast.LENGTH_SHORT).show();
        }
        db.close();
    }

    public void eliminarAsignatura(View v) {
        if (idAsignatura == -1) {
            Toast.makeText(this, "Primero busque una asignatura", Toast.LENGTH_SHORT).show();
            return;
        }
        BaseDatosAsignaturaSQLite db = new BaseDatosAsignaturaSQLite(this);
        SQLiteDatabase dbWrite = db.getWritableDatabase();

        int filas = dbWrite.delete("asignatura", "id=?", new String[]{String.valueOf(idAsignatura)});

        if (filas > 0) {
            Toast.makeText(this, "Asignatura eliminada correctamente", Toast.LENGTH_SHORT).show();
            //limpiar campos
            TextInputEditText nombre = findViewById(R.id.consultaAsig_txtNombre);
            TextInputEditText descripcion = findViewById(R.id.consultaAsig_txtDescripcion);
            TextInputEditText docente = findViewById(R.id.consultaAsig_txtDocente);

            nombre.setText("");
            descripcion.setText("");
            docente.setText("");
            idAsignatura = -1;

        } else {
            Toast.makeText(this, "No se pudo eliminar la asignatura", Toast.LENGTH_SHORT).show();
        }
        db.close();
    }

    //MENU
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuPrincipal = getMenuInflater();
        menuPrincipal.inflate(R.menu.menuprincipal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        //INICIO
        if (id == R.id.menu_Inicio) {
            Intent inicio = new Intent(this, MainActivity.class);
            startActivity(inicio);
            finish();
            return true;
        }

        //ACERCA DE
        if (id == R.id.menu_Acercade) {
            Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.activity_dialog_acercade);

            Button cerrar = dialog.findViewById(R.id.btnCerrar);
            cerrar.setOnClickListener(v -> dialog.dismiss());
            dialog.show();
            return true;
        }
        //BORRAR
        if (id == R.id.menu_Borrar) {
            SharedPreferences spLogin = getSharedPreferences("Credenciales", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = spLogin.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(this, "Datos borrados correctamente", Toast.LENGTH_SHORT).show();
            //regresar al Login después de borrar
            Intent rutaLogin = new Intent(this, LoginActivity.class);
            startActivity(rutaLogin);
            finish();
            return true;
        }
        //CERRAR
        if (id == R.id.menu_Cerrar) {
            Intent login = new Intent(this, LoginActivity.class);
            //eliminar actividades anteriores
            login.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(login);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}