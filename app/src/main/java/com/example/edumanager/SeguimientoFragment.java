package com.example.edumanager;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class SeguimientoFragment extends Fragment {

    TextView txtPendientes, txtCompletadas, txtTotal;
    ProgressBar progressBar;

    public SeguimientoFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_seguimiento, container, false);

        txtPendientes = view.findViewById(R.id.txtPendientes);
        txtCompletadas = view.findViewById(R.id.txtCompletadas);
        txtTotal = view.findViewById(R.id.txtTotal);
        progressBar = view.findViewById(R.id.progressBar);

        cargarDatos();

        return view;
    }

    private void cargarDatos() {
        BaseDatosTareasSQLite dbHelper = new BaseDatosTareasSQLite(getContext());
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        // TOTAL
        Cursor cTotal = db.rawQuery("SELECT COUNT(*) FROM tarea", null);
        cTotal.moveToFirst();
        int total = cTotal.getInt(0);
        cTotal.close();

        // PENDIENTES
        Cursor cPend = db.rawQuery(
                "SELECT COUNT(*) FROM tarea WHERE LOWER(estado)='pendiente'",
                null
        );
        cPend.moveToFirst();
        int pendientes = cPend.getInt(0);
        cPend.close();

        // COMPLETADAS
        Cursor cComp = db.rawQuery(
                "SELECT COUNT(*) FROM tarea WHERE LOWER(estado)='completado'",
                null
        );
        cComp.moveToFirst();
        int completadas = cComp.getInt(0);
        cComp.close();

        db.close();

        txtTotal.setText("Total tareas: " + total);
        txtPendientes.setText("Pendientes: " + pendientes);
        txtCompletadas.setText("Completadas: " + completadas);

        // Calcular porcentaje y actualizar ProgressBar
        int porcentaje = 0;
        if (total > 0) {
            porcentaje = (completadas * 100) / total;
        }
        progressBar.setProgress(porcentaje);
    }
}
