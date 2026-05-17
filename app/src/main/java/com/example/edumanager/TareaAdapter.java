package com.example.edumanager;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    private List<Tarea> listaTareas;

    public TareaAdapter(List<Tarea> listaTareas) {
        this.listaTareas = listaTareas;
    }

    @NonNull
    @Override
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_tarea, parent, false);

        return new TareaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {

        Tarea tarea = listaTareas.get(position);

        // =========================
        // TITULO
        // =========================
        holder.tvTitulo.setText(tarea.getTitulo());

        // =========================
        // ASIGNATURA
        // =========================
        holder.tvAsignatura.setText("Asignatura: " + tarea.getAsignatura());

        // =========================
        // PRIORIDAD
        // =========================
        holder.tvPrioridad.setText("Prioridad: " + tarea.getPrioridad());

        int colorBase = 0xFF1565C0;

        switch (tarea.getPrioridad()) {

            case "Alta":
                holder.tvPrioridad.setBackgroundColor(colorBase);
                break;

            case "Media":
                holder.tvPrioridad.setBackgroundColor(colorBase);
                break;

            case "Baja":
                holder.tvPrioridad.setBackgroundColor(colorBase);
                break;
        }

        holder.tvPrioridad.setTextColor(0xFFFFFFFF);

        // =========================
        // BOTÓN VISUALIZAR
        // =========================
        holder.btnEditarItem.setOnClickListener(v -> {

            String detalle =
                    "Título: " + tarea.getTitulo() +
                            "\n\nDescripción: " + tarea.getDescripcion() +
                            "\n\nFecha: " + tarea.getFecha() +
                            "\n\nAsignatura: " + tarea.getAsignatura() +
                            "\n\nPrioridad: " + tarea.getPrioridad();

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Detalle de tarea")
                    .setMessage(detalle)
                    .setPositiveButton("Cerrar", null)
                    .show();
        });

        // =========================
        // BOTÓN ELIMINAR
        // =========================
        holder.btnEliminarItem.setOnClickListener(v -> {

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Eliminar tarea")
                    .setMessage("¿Seguro que deseas eliminar esta tarea?")
                    .setPositiveButton("Sí", (dialog, which) -> {

                        BaseDatosTareasSQLite dbHelper =
                                new BaseDatosTareasSQLite(v.getContext());

                        boolean eliminado =
                                dbHelper.eliminarTarea(tarea.getTitulo());

                        if (eliminado) {

                            listaTareas.remove(position);

                            notifyItemRemoved(position);

                            Toast.makeText(
                                    v.getContext(),
                                    "Tarea eliminada correctamente",
                                    Toast.LENGTH_SHORT
                            ).show();

                        } else {

                            Toast.makeText(
                                    v.getContext(),
                                    "Error al eliminar tarea",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return listaTareas.size();
    }

    // =========================
    // VIEW HOLDER
    // =========================
    public static class TareaViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitulo, tvAsignatura, tvPrioridad;

        MaterialButton btnEditarItem, btnEliminarItem;

        public TareaViewHolder(@NonNull View itemView) {

            super(itemView);

            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvAsignatura = itemView.findViewById(R.id.tvAsignatura);
            tvPrioridad = itemView.findViewById(R.id.tvPrioridad);

            btnEditarItem = itemView.findViewById(R.id.btnEditarItem);
            btnEliminarItem = itemView.findViewById(R.id.btnEliminarItem);
        }
    }
}