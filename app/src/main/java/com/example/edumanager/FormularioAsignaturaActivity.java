package com.example.edumanager;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class FormularioAsignaturaActivity extends AppCompatActivity {

    Toolbar toolbar;
    TextInputEditText txtNombre, txtDescripcion, txtDocente;
    MaterialButton btnGuardar;
    int posicion = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_formulario_asignatura);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.getOverflowIcon().setTint(getResources().getColor(android.R.color.white));

        txtNombre = findViewById(R.id.txtNombreAsig);
        txtDescripcion = findViewById(R.id.txtDetalleDescripcion);
        txtDocente = findViewById(R.id.txtDocente);

        btnGuardar = findViewById(R.id.btnGuardar);

        //RECIBIR DATOS
        String nombre = getIntent().getStringExtra("nombre");
        String descripcion = getIntent().getStringExtra("descripcion");
        String docente = getIntent().getStringExtra("docente");
        posicion = getIntent().getIntExtra("posicion", -1);
        btnGuardar.setOnClickListener(v -> guardarAsignatura());
    }

    private void guardarBD (String nombre, String descripcion, String docente) {
        BaseDatosAsignaturaSQLite dbEduManager = new BaseDatosAsignaturaSQLite(this);
        final SQLiteDatabase dbEduManagerModoWrite = dbEduManager.getWritableDatabase();

        if (dbEduManagerModoWrite != null)
        {
            ContentValues cv = new ContentValues();
            cv.put("nombre", nombre);
            cv.put("descripcion", descripcion);
            cv.put("docente", docente);

            dbEduManagerModoWrite.insert("asignatura", null, cv);
            Toast.makeText(this, "Se ha guardado los datos en la BD", Toast.LENGTH_LONG).show();
        }
        dbEduManagerModoWrite.close();
    }

    public void guardarAsignatura() {
        String nombre = txtNombre.getText().toString().trim();
        String descripcion = txtDescripcion.getText().toString().trim();
        String docente = txtDocente.getText().toString().trim();

        if (nombre.isEmpty() || descripcion.isEmpty() || docente.isEmpty()) {
            Toast.makeText(this, "Complete todos los datos", Toast.LENGTH_SHORT).show();
            return;
        }

        guardarBD(nombre, descripcion, docente);

        Intent intent = new Intent();
        intent.putExtra("nombre", nombre);
        intent.putExtra("descripcion", descripcion);
        intent.putExtra("docente", docente);
        setResult(RESULT_OK, intent);
        Toast.makeText(this, "Asignatura guardada correctamente", Toast.LENGTH_SHORT).show();

        finish();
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

        // INICIO
        if (id == R.id.menu_Inicio) {
            Intent inicio = new Intent(this, MainActivity.class);
            startActivity(inicio);
            finish();
            return true;
        }
        // ACERCA DE
        if (id == R.id.menu_Acercade) {
            Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.activity_dialog_acercade);

            Button cerrar = dialog.findViewById(R.id.btnCerrar);
            cerrar.setOnClickListener(v -> dialog.dismiss());
            dialog.show();
            return true;
        }
        // BORRAR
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
        // CERRAR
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