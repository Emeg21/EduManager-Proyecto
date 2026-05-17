package com.example.edumanager;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;

public class RegisterActivity extends AppCompatActivity {

    TextInputEditText nombre, fecha, usuario, clave;
    RadioButton masculino, femenino, otro;
    Spinner rol;
    CheckBox terminos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        nombre = findViewById(R.id.txtNombreAsig);
        fecha = findViewById(R.id.txtFecha);
        usuario = findViewById(R.id.txtUsuario);
        clave = findViewById(R.id.txtClave);

        masculino = findViewById(R.id.rbMasculino);
        femenino = findViewById(R.id.rbFemenino);
        otro = findViewById(R.id.rbOtro);

        rol = findViewById(R.id.spRol);

        terminos = findViewById(R.id.chkTerminos);

        ImageButton btnFecha = findViewById(R.id.imageButton);
        btnFecha.setOnClickListener(v -> {
            mostrarCalendar();
        });

        //Spinner:
        String[] roles = {"Seleccione", "Estudiante", "Docente"};
        ArrayAdapter<String> adapterRoles = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, roles);
        adapterRoles.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        rol.setAdapter(adapterRoles);
    }

    private void guardarSD(String datos) {
        try {
            File f = new File(getExternalFilesDir(null), "RegistroUsuario.txt");
            OutputStreamWriter out = new OutputStreamWriter(new FileOutputStream(f, true));
            out.write(datos);
            out.close();
            Toast.makeText(this, "Se ha guardado correctamente los datos", Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Log.e("SD", "Error al guardar los datos");
            Toast.makeText(this, "Ocurrió un error al guardar los datos", Toast.LENGTH_LONG).show();
        }
    }

    public void mostrarCalendar() {
        CalendarFragment fragment = new CalendarFragment(fechaSeleccionada -> {
            fecha.setText(fechaSeleccionada);
        });
        fragment.show(getSupportFragmentManager(), "calendar");
    }

    public void registrar(View v) {
        if (!terminos.isChecked()) {
            Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_LONG).show();
            return;
        }
        String genero = "";

        if (masculino.isChecked()) {
            genero = "Masculino";
        } else if (femenino.isChecked()) {
            genero = "Femenino";
        } else if (otro.isChecked()) {
            genero = "Otro";
        }
        String data =
                nombre.getText().toString() + ";" +
                        fecha.getText().toString() + ";" +
                        usuario.getText().toString() + ";" +
                        clave.getText().toString() + ";" +
                        rol.getSelectedItem().toString() + ";" +
                        genero + ";" + "\n";
        guardarSD(data);
        Log.e("Data: ", data);
        Toast.makeText(this, "Datos registrados correctamente", Toast.LENGTH_LONG).show();
    }

    public void cancelar(View v) {
        finish();
    }
}