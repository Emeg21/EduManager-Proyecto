package com.example.edumanager;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.Window;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Toolbar toolbar;
    CardView cardUsuarios, cardAsignaturas, cardTareas, cardRecursos, cardNotas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.getOverflowIcon().setTint(getResources().getColor(android.R.color.white));

        cardUsuarios = findViewById(R.id.cardUsuarios);
        cardAsignaturas = findViewById(R.id.cardAsignaturas);
        cardTareas = findViewById(R.id.cardTareas);
        cardRecursos = findViewById(R.id.cardRecursos);
        cardNotas = findViewById(R.id.cardNotas);

        //EVENTOS CLICK
        cardUsuarios.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, UsuariosActivity.class);
            startActivity(intent);
        });
        cardAsignaturas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AsignaturasActivity.class);
            startActivity(intent);
        });
        cardTareas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuPrincipalActivity.class);
            startActivity(intent);
        });
        cardRecursos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RecursosActivity.class);
            startActivity(intent);
        });
        cardNotas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NotasMainActivity.class);
            startActivity(intent);
        });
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