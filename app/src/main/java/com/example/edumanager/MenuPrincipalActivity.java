package com.example.edumanager;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class MenuPrincipalActivity extends AppCompatActivity {

    Button btnRegistro, btnListado, btnSeguimiento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_principal);

        btnRegistro = findViewById(R.id.btnRegistro);
        btnListado = findViewById(R.id.btnListado);
        btnSeguimiento = findViewById(R.id.btnSeguimiento);

        btnRegistro.setOnClickListener(v -> loadFragment(new TareasFragment()));
        btnListado.setOnClickListener(v -> loadFragment(new ListaTareasFragment()));
        btnSeguimiento.setOnClickListener(v -> loadFragment(new SeguimientoFragment()));
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.contenedorFragment, fragment);
        transaction.commit();
    }
}
