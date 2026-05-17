package com.example.edumanager;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class NotasMainActivity extends AppCompatActivity {

    RecyclerView rvNotas;
    NotaAdapter adapter;
    DatabaseHelper db;
    List<String[]> listaDatos;
    FloatingActionButton btnIrARegistro;

    MaterialButton btnConsultar;
    MaterialButton btnFiltrarMateria;
    Toolbar toolbar;

    final String[] materias = {
            "Matemáticas",
            "Programación",
            "Base de Datos",
            "Redes de computadoras"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notas_main);

        SharedPreferences pref = getSharedPreferences("Configuracion", MODE_PRIVATE);
        pref.edit()
                .putString("ultimo_acceso", "Hoy")
                .apply();

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (toolbar.getOverflowIcon() != null) {
            toolbar.getOverflowIcon().setTint(getResources().getColor(android.R.color.white));
        }

        db = new DatabaseHelper(this);

        rvNotas = findViewById(R.id.rvNotas);
        rvNotas.setLayoutManager(new LinearLayoutManager(this));

        btnIrARegistro = findViewById(R.id.btnIrARegistro);

        btnConsultar = findViewById(R.id.btnConsultar);
        btnFiltrarMateria = findViewById(R.id.btnFiltrarMateria);

        btnIrARegistro.setOnClickListener(v -> {
            Intent intent = new Intent(NotasMainActivity.this, NotasRegistroActivity.class);
            startActivity(intent);
        });

        btnConsultar.setOnClickListener(v -> {
            cargarNotas(true);
            Toast.makeText(this, "Mostrando bajo rendimiento", Toast.LENGTH_SHORT).show();
        });

        btnFiltrarMateria.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(NotasMainActivity.this);
            builder.setTitle("Seleccione una materia para filtrar");
            builder.setItems(materias, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String materiaSeleccionada = materias[which];
                    filtrarPorMateria(materiaSeleccionada);
                }
            });
            builder.show();
        });

        cargarNotas(false);
    }

    private void cargarNotas(boolean soloBajoRendimiento) {
        listaDatos = new ArrayList<>();
        Cursor cursor = db.obtenerNotasDetalladas();

        if (cursor != null && cursor.moveToFirst()) {
            do {
                double valor = cursor.getDouble(3);

                if (soloBajoRendimiento && valor >= 7.0) {
                    continue;
                }

                String[] nota = new String[7];
                nota[0] = cursor.getString(0);
                nota[1] = cursor.getString(1);
                nota[2] = cursor.getString(2);
                nota[3] = String.valueOf(valor);
                nota[4] = cursor.getString(4);
                nota[5] = cursor.getString(5);
                nota[6] = cursor.getString(6);

                listaDatos.add(nota);

            } while (cursor.moveToNext());

            cursor.close();
        }

        adapter = new NotaAdapter(listaDatos);
        rvNotas.setAdapter(adapter);
    }

    private void filtrarPorMateria(String materia) {
        List<String[]> listaFiltrada = new ArrayList<>();

        for (String[] nota : listaDatos) {
            if (nota[2].equalsIgnoreCase(materia)) {
                listaFiltrada.add(nota);
            }
        }

        if (adapter != null) {
            adapter.filtrarLista(listaFiltrada);
        }

        if (listaFiltrada.isEmpty()) {
            Toast.makeText(this, "No hay notas registradas en: " + materia, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Mostrando notas de: " + materia, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_notas, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_notas_todas) {
            cargarNotas(false);
            Toast.makeText(this, "Mostrando todas las notas", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_notas_bajo) {
            cargarNotas(true);
            Toast.makeText(this, "Filtrando bajo rendimiento", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.menu_notas_acerca) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            View vistaDialogo = getLayoutInflater().inflate(R.layout.dialog_notas_acercade, null);
            builder.setView(vistaDialogo);

            AlertDialog dialog = builder.create();
            dialog.show();

            MaterialButton btnCerrar = vistaDialogo.findViewById(R.id.btnCerrarAcerca);
            btnCerrar.setOnClickListener(v -> dialog.dismiss());
            return true;
        }

        if (id == R.id.menu_notas_inicio) {
            Intent inicio = new Intent(this, MainActivity.class);
            inicio.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(inicio);
            finish();
            return true;
        }

        if (id == R.id.menu_notas_cerrar) {
            Intent login = new Intent(this, LoginActivity.class);
            login.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(login);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarNotas(false);
    }
}