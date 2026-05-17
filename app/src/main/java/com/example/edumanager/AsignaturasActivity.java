package com.example.edumanager;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class AsignaturasActivity extends AppCompatActivity {
    Toolbar toolbar;
    RecyclerView recyclerAsignaturas;
    ArrayList<DatosAsignatura> listaAsignaturas;
    AsignaturaAdapter adapter;
    FloatingActionButton btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_asignaturas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //TOOLBAR
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.getOverflowIcon().setTint(getResources().getColor(android.R.color.white));

        //RECYCLERVIEW
        recyclerAsignaturas = findViewById(R.id.recyclerAsignaturas);
        recyclerAsignaturas.setLayoutManager(new LinearLayoutManager(this));

        //BOTON AGREGAR
        btnAgregar = findViewById(R.id.btnAgregar);
        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(AsignaturasActivity.this, FormularioAsignaturaActivity.class);
            startActivityForResult(intent, 1);
        });

        //LISTA
        listaAsignaturas =new ArrayList<>();
        listaAsignaturas.add(new DatosAsignatura ("Matemáticas", "Juan Rodríguez", "Álgebra y geometría."));
        listaAsignaturas.add(new DatosAsignatura ("Programación", "Ana María Camino", "Java y Android Studio."));
        listaAsignaturas.add(new DatosAsignatura ("Base de Datos", "Carlos Ruiz", "SQLite y MySQL."));
        listaAsignaturas.add(new DatosAsignatura ("Redes de Computadoras", "Miguel Torres", "Seguridad informática."));
        //ADAPTER
        adapter = new AsignaturaAdapter(listaAsignaturas);
        recyclerAsignaturas.setAdapter(adapter);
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

        //BORRAR DATOS
        if (id == R.id.menu_Borrar) {
            SharedPreferences spLogin = getSharedPreferences("Credenciales", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = spLogin.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(this, "Datos borrados correctamente", Toast.LENGTH_SHORT).show();
            Intent rutaLogin = new Intent(this, LoginActivity.class);
            startActivity(rutaLogin);
            finish();
            return true;
        }

        //CERRAR SESION
        if (id == R.id.menu_Cerrar) {
            Intent login = new Intent(this, LoginActivity.class);
            login.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(login);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    //Recibe y muestra la nueva asignatura (adapter)
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 1 && resultCode == RESULT_OK){
            String nombre = data.getStringExtra("nombre");
            String descripcion = data.getStringExtra("descripcion");
            String docente = data.getStringExtra("docente");
            listaAsignaturas.add(new DatosAsignatura(nombre, docente, descripcion));
            adapter.notifyDataSetChanged();
        }
    }

    public void abrirConsulta(View v) {
        Intent rutaConsulta = new Intent(this, ConsultaAsignatura.class);
        startActivity(rutaConsulta);
    }
}


