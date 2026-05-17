package com.example.edumanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListaTareasFragment extends Fragment {

    private RecyclerView recyclerTareas;
    private TareaAdapter tareaAdapter;

    private Spinner spTipoBusqueda, spValorBusqueda;

    private List<Tarea> listaOriginal;
    private List<Tarea> listaFiltrada;

    public ListaTareasFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.activity_lista_tareas, container, false);

        recyclerTareas = view.findViewById(R.id.recyclerTareas);
        spTipoBusqueda = view.findViewById(R.id.spTipoBusqueda);
        spValorBusqueda = view.findViewById(R.id.spValorBusqueda);

        recyclerTareas.setLayoutManager(new LinearLayoutManager(getContext()));

        // =========================
        // OBTENER DATOS SQLITE
        // =========================
        BaseDatosTareasSQLite dbHelper =
                new BaseDatosTareasSQLite(getContext());

        listaOriginal = new ArrayList<>();

        listaOriginal.addAll(dbHelper.obtenerTareas());

        // =========================
        // LISTA FILTRADA
        // =========================
        listaFiltrada = new ArrayList<>(listaOriginal);

        tareaAdapter = new TareaAdapter(listaFiltrada);

        recyclerTareas.setAdapter(tareaAdapter);

        tareaAdapter.notifyDataSetChanged();

        // =========================
        // SPINNER TIPO FILTRO
        // =========================
        ArrayAdapter<CharSequence> adapterTipo = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.tipo_busqueda_array,
                android.R.layout.simple_spinner_item
        );

        adapterTipo.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spTipoBusqueda.setAdapter(adapterTipo);

        // =========================
        // CAMBIO TIPO FILTRO
        // =========================
        spTipoBusqueda.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent,
                                       View view,
                                       int position,
                                       long id) {

                if (position == 1) {

                    cargarSpinner(R.array.asignaturas_array);

                } else if (position == 2) {

                    cargarSpinner(R.array.prioridad_array);

                } else {

                    spValorBusqueda.setAdapter(null);
                }

                aplicarFiltros();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // =========================
        // CAMBIO VALOR FILTRO
        // =========================
        spValorBusqueda.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> parent,
                                       View view,
                                       int position,
                                       long id) {

                aplicarFiltros();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        return view;
    }

    // =========================
    // CARGAR SPINNER
    // =========================
    private void cargarSpinner(int arrayId) {

        ArrayAdapter<CharSequence> adapter =
                ArrayAdapter.createFromResource(
                        requireContext(),
                        arrayId,
                        android.R.layout.simple_spinner_item
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spValorBusqueda.setAdapter(adapter);
    }

    // =========================
    // APLICAR FILTROS
    // =========================
    private void aplicarFiltros() {

        String tipo = spTipoBusqueda.getSelectedItem() != null
                ? spTipoBusqueda.getSelectedItem().toString()
                : "";

        String valor = spValorBusqueda.getSelectedItem() != null
                ? spValorBusqueda.getSelectedItem().toString()
                : "";

        listaFiltrada.clear();

        // =========================
        // MOSTRAR TODO
        // =========================
        if (tipo.isEmpty()
                || valor.isEmpty()
                || valor.startsWith("Seleccionar")
                || tipo.startsWith("Selecciona")) {

            listaFiltrada.addAll(listaOriginal);

            tareaAdapter.notifyDataSetChanged();

            return;
        }

        // =========================
        // FILTRAR
        // =========================
        for (Tarea t : listaOriginal) {

            if (tipo.equals("Asignatura")
                    && t.getAsignatura().equalsIgnoreCase(valor)) {

                listaFiltrada.add(t);
            }

            if (tipo.equals("Prioridad")
                    && t.getPrioridad().equalsIgnoreCase(valor)) {

                listaFiltrada.add(t);
            }
        }

        tareaAdapter.notifyDataSetChanged();
    }
}