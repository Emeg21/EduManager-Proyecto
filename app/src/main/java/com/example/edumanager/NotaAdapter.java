package com.example.edumanager;

import android.app.AlertDialog;
import android.graphics.Color;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NotaAdapter extends RecyclerView.Adapter<NotaAdapter.NotaViewHolder> {

    private List<String[]> listaNotas;

    public NotaAdapter(List<String[]> listaNotas) {
        this.listaNotas = listaNotas;
    }

    @NonNull
    @Override
    public NotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_nota, parent, false);
        return new NotaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotaViewHolder holder, int position) {
        String[] notaActual = listaNotas.get(position);
        final String idNota = notaActual[0];

        holder.txtNombre.setText(notaActual[1]);
        holder.txtMateria.setText("Materia: " + notaActual[2]);
        holder.txtActividad.setText("Actividad: " + notaActual[4]);
        holder.txtTipoActividad.setText("Tipo: " + notaActual[5]);
        holder.txtEstado.setText(notaActual[6]);
        holder.txtCalificacion.setText(notaActual[3]);

        double valor = Double.parseDouble(notaActual[3]);
        if (valor < 7.0) {
            holder.txtCalificacion.setTextColor(Color.RED);
        } else {
            holder.txtCalificacion.setTextColor(Color.parseColor("#2E7D32"));
        }

        if (notaActual[6].equals("Bajo rendimiento")) {
            holder.txtEstado.setTextColor(Color.RED);
        } else {
            holder.txtEstado.setTextColor(Color.parseColor("#2E7D32"));
        }

        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;

                DatabaseHelper db = new DatabaseHelper(v.getContext());
                db.eliminarNota(Integer.parseInt(idNota));

                listaNotas.remove(pos);
                notifyItemRemoved(pos);

                Toast.makeText(v.getContext(), "Nota eliminada", Toast.LENGTH_SHORT).show();
            }
        });

        holder.btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;

                AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
                builder.setTitle("Editar Calificación");

                LinearLayout contenedor = new LinearLayout(v.getContext());
                contenedor.setOrientation(LinearLayout.VERTICAL);
                contenedor.setPadding(50, 20, 50, 10);

                final EditText inputNota = new EditText(v.getContext());
                inputNota.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                inputNota.setText(notaActual[3]);
                inputNota.setHint("Nueva nota");
                contenedor.addView(inputNota);

                final EditText inputActividad = new EditText(v.getContext());
                inputActividad.setInputType(InputType.TYPE_CLASS_TEXT);
                inputActividad.setText(notaActual[4]);
                inputActividad.setHint("Nueva actividad");
                contenedor.addView(inputActividad);

                builder.setView(contenedor);

                builder.setPositiveButton("Guardar", (dialog, which) -> {
                    String nuevaNota = inputNota.getText().toString().trim();
                    String nuevaActividad = inputActividad.getText().toString().trim();

                    if (!nuevaNota.isEmpty() && !nuevaActividad.isEmpty()) {
                        double nuevoValor = Double.parseDouble(nuevaNota);

                        DatabaseHelper db = new DatabaseHelper(v.getContext());

                        boolean actualizado = db.actualizarNotaCompleta(
                                Integer.parseInt(idNota),
                                nuevoValor,
                                nuevaActividad
                        );

                        if (actualizado) {
                            notaActual[3] = String.valueOf(nuevoValor);
                            notaActual[4] = nuevaActividad;
                            notaActual[6] = (nuevoValor < 7) ? "Bajo rendimiento" : "Aprobado";

                            notifyItemChanged(pos);

                            Toast.makeText(v.getContext(), "Campos actualizados correctamente", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(v.getContext(), "No puedes dejar campos vacíos", Toast.LENGTH_SHORT).show();
                    }
                });

                builder.setNegativeButton("Cancelar", null);
                builder.show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaNotas.size();
    }

    public void filtrarLista(List<String[]> listaFiltrada) {
        this.listaNotas = listaFiltrada;
        notifyDataSetChanged();
    }

    public static class NotaViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtMateria, txtActividad, txtTipoActividad, txtEstado, txtCalificacion;
        Button btnEditar, btnEliminar;

        public NotaViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombreEstudiante);
            txtMateria = itemView.findViewById(R.id.txtMateria);
            txtActividad = itemView.findViewById(R.id.txtActividad);
            txtTipoActividad = itemView.findViewById(R.id.txtTipoActividad);
            txtEstado = itemView.findViewById(R.id.txtEstado);
            txtCalificacion = itemView.findViewById(R.id.txtCalificacion);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}