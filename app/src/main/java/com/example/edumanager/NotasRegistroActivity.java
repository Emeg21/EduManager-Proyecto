package com.example.edumanager;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class NotasRegistroActivity extends AppCompatActivity {

    TextInputEditText etEstudiante;
    TextInputEditText etNota;
    TextInputEditText etActividad;

    Spinner spinnerMaterias;
    RadioGroup rgTipo;
    MaterialButton btnGuardar;
    DatabaseHelper db;

    private final String PATRON_LETRAS_TILDES = "^[a-zA-Z\\u00e1\\u00e9\\u00ed\\u00f3\\u00fa\\u00c1\\u00c9\\u00cd\\u00d3\\u00da\\u00f1\\u00d1\\s]+$";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notas_registro);

        db = new DatabaseHelper(this);

        etEstudiante = findViewById(R.id.etEstudiante);
        etNota = findViewById(R.id.etNota);
        etActividad = findViewById(R.id.etActividad);
        spinnerMaterias = findViewById(R.id.spinnerMaterias);
        rgTipo = findViewById(R.id.rgTipo);
        btnGuardar = findViewById(R.id.btnGuardar);

        String[] materias = {
                "Matemáticas",
                "Programación",
                "Base de Datos",
                "Redes de computadoras"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                materias
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMaterias.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> {
            String nombre = etEstudiante.getText().toString().trim();
            String notaS = etNota.getText().toString().trim();
            String actividad = etActividad.getText().toString().trim();
            String materia = spinnerMaterias.getSelectedItem().toString();
            int selectedId = rgTipo.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "Seleccione un tipo de actividad",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            RadioButton rb = findViewById(selectedId);
            String tipo = rb.getText().toString();

            if (nombre.isEmpty() || notaS.isEmpty() || actividad.isEmpty()) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (!nombre.matches(PATRON_LETRAS_TILDES)) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "El nombre del estudiante solo debe contener letras, espacios y tildes",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (!actividad.matches(PATRON_LETRAS_TILDES)) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "La actividad solo debe contener letras, espacios y tildes",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            double valor;
            try {
                valor = Double.parseDouble(notaS);
            } catch (NumberFormatException e) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "Ingrese un formato de número decimal válido",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (valor < 0.0 || valor > 10.0) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "La calificación debe estar entre 0.0 y 10.0",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            db.insertarEstudiante(nombre);
            int idEstudiante = db.obtenerIdEstudiante(nombre);
            int idMateria = db.obtenerIdMateria(materia);

            boolean ok = db.insertarNota(
                    idEstudiante,
                    idMateria,
                    valor,
                    actividad,
                    tipo
            );

            if (ok) {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "Nota registrada correctamente",
                        Toast.LENGTH_SHORT
                ).show();
                finish();
            } else {
                Toast.makeText(
                        NotasRegistroActivity.this,
                        "Error al guardar",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}