package com.example.edumanager;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import java.util.Calendar;

public class TareasFragment extends Fragment {

    private EditText etTitulo, etDescripcion, etFecha;
    private Spinner spAsignatura, spPrioridad;
    private Button btnGuardar, btnEditar, btnEliminar;
    private BaseDatosTareasSQLite dbHelper;


    public TareasFragment() {
        // Constructor vacío
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_tareas, container, false);
        dbHelper = new BaseDatosTareasSQLite(getContext());

        // REFERENCIAS
        etTitulo = view.findViewById(R.id.etTitulo);
        etDescripcion = view.findViewById(R.id.etDescripcion);
        etFecha = view.findViewById(R.id.etFecha);

        spAsignatura = view.findViewById(R.id.spAsignatura);
        spPrioridad = view.findViewById(R.id.spPrioridad);

        btnGuardar = view.findViewById(R.id.btnGuardar);
        btnEditar = view.findViewById(R.id.btnEditar);
        btnEliminar = view.findViewById(R.id.btnEliminar);

        // =========================
        // CALENDARIO
        // =========================
        etFecha.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(
                    requireContext(),
                    (view1, y, m, d) -> {
                        String fecha = d + "/" + (m + 1) + "/" + y;
                        etFecha.setText(fecha);
                    },
                    year, month, day
            );
            dialog.show();
        });

        // =========================
        // SPINNER ASIGNATURA
        // =========================
        ArrayAdapter<CharSequence> adapterAsignatura =
                ArrayAdapter.createFromResource(
                        requireContext(),
                        R.array.asignaturas_array,
                        android.R.layout.simple_spinner_item
                );
        adapterAsignatura.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAsignatura.setAdapter(adapterAsignatura);

        spAsignatura.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                TextView textView = (TextView) view;
                if (position == 0) {
                    textView.setTextColor(Color.parseColor("#7B8A9A"));
                    textView.setTextSize(16);
                    textView.setTypeface(Typeface.SANS_SERIF, Typeface.ITALIC);
                } else {
                    textView.setTextColor(Color.parseColor("#1E3A5F"));
                    textView.setTextSize(16);
                    textView.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // =========================
        // SPINNER PRIORIDAD
        // =========================
        ArrayAdapter<CharSequence> adapterPrioridad =
                ArrayAdapter.createFromResource(
                        requireContext(),
                        R.array.prioridad_array,
                        android.R.layout.simple_spinner_item
                );
        adapterPrioridad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPrioridad.setAdapter(adapterPrioridad);

        spPrioridad.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                TextView textView = (TextView) view;
                if (position == 0) {
                    textView.setTextColor(Color.parseColor("#7B8A9A"));
                    textView.setTextSize(16);
                    textView.setTypeface(Typeface.SANS_SERIF, Typeface.ITALIC);
                } else {
                    textView.setTextColor(Color.parseColor("#1E3A5F"));
                    textView.setTextSize(16);
                    textView.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // =========================
        // BOTÓN GUARDAR
        // =========================
        btnGuardar.setOnClickListener(v -> {

            String titulo = etTitulo.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();
            String fecha = etFecha.getText().toString().trim();
            String asignatura = spAsignatura.getSelectedItem().toString();
            String prioridad = spPrioridad.getSelectedItem().toString();

            if (titulo.isEmpty() || descripcion.isEmpty() || fecha.isEmpty()
                    || asignatura.equals("Seleccionar asignatura")
                    || prioridad.equals("Seleccionar prioridad")) {

                Toast.makeText(getContext(),
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean insertado = dbHelper.insertarTarea(
                        titulo,
                        descripcion,
                        fecha,
                        asignatura,
                        prioridad,
                        "Pendiente"
                );

                if (insertado) {

                    Toast.makeText(getContext(),
                            "Tarea guardada correctamente",
                            Toast.LENGTH_SHORT).show();

                    etTitulo.setText("");
                    etDescripcion.setText("");
                    etFecha.setText("");

                    spAsignatura.setSelection(0);
                    spPrioridad.setSelection(0);

                } else {

                    Toast.makeText(getContext(),
                            "Error al guardar tarea",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // =========================
        // BOTÓN EDITAR
        // =========================
        btnEditar.setOnClickListener(v -> {
            // Aquí simulas cargar datos existentes (ejemplo)
            etTitulo.setText("Ejemplo título");
            etDescripcion.setText("Ejemplo descripción");
            etFecha.setText("10/06/2026");
            spAsignatura.setSelection(1); // ejemplo: segunda opción
            spPrioridad.setSelection(2);  // ejemplo: tercera opción

            Toast.makeText(getContext(), "Formulario cargado para modificar", Toast.LENGTH_SHORT).show();

            // Al guardar después de modificar
            btnGuardar.setOnClickListener(v2 -> {
                Toast.makeText(getContext(), "Tarea modificada correctamente", Toast.LENGTH_SHORT).show();
            });
        });

        // =========================
        // BOTÓN ELIMINAR
        // =========================
        btnEliminar.setOnClickListener(v -> {
            new AlertDialog.Builder(getContext())
                    .setTitle("Eliminar tarea")
                    .setMessage("¿Seguro que deseas eliminar esta tarea?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        Toast.makeText(getContext(), "Tarea eliminada correctamente", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

        return view;
    }
}
