package com.example.edumanager;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AsignaturaAdapter extends RecyclerView.Adapter<AsignaturaAdapter.ViewHolder> {
    List<DatosAsignatura> listaAsignaturas;

    public AsignaturaAdapter(List<DatosAsignatura> listaAsignaturas) {
        this.listaAsignaturas = listaAsignaturas;
    }

    @NonNull
    @Override
    //Crea y muestra el diseño de cada tarjeta del RecyclerView
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asignatura, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    //Asignar los datos de asignatura a los elementos de la tarjeta
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DatosAsignatura asignatura = listaAsignaturas.get(position);
        holder.txtNombre.setText(asignatura.getNombre());
        holder.txtDocente.setText(asignatura.getDocente());
        holder.txtDescripcion.setText(asignatura.getDescripcion());

        //BOTON VER DETALLES
        holder.btnVerDetalles.setOnClickListener(v -> {
            Dialog dialog = new Dialog(v.getContext());
            dialog.setContentView(R.layout.dialog_detalle_asignatura);

            TextView nombre = dialog.findViewById(R.id.txtDetalleNombre);
            TextView docente = dialog.findViewById(R.id.txtDetalleDocente);
            TextView descripcion = dialog.findViewById(R.id.txtDetalleDescripcion);
            Button cerrar = dialog.findViewById(R.id.btnCerrar);

            nombre.setText(asignatura.getNombre());
            docente.setText("Docente: " + asignatura.getDocente());
            descripcion.setText("Descripción: " + asignatura.getDescripcion());
            cerrar.setOnClickListener(x -> dialog.dismiss());

            dialog.show();
        });
    }
    //Retorna la cantidad total de asignaturas
    @Override
    public int getItemCount() {
        return listaAsignaturas.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtDocente, txtDescripcion;
        Button btnVerDetalles;

        //Inicializa los elementos visuales de cada tarjeta
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreAsignatura);
            txtDocente = itemView.findViewById(R.id.txtDocente);
            txtDescripcion = itemView.findViewById(R.id.txtDetalleDescripcion);
            btnVerDetalles = itemView.findViewById(R.id.btnVerDetalles);
        }
    }
}