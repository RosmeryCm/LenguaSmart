package com.example.lenguasmart.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.ProgresoEntity;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class ProgresoAdapter extends RecyclerView.Adapter<ProgresoAdapter.ProgresoViewHolder> {

    public interface Listener {
        void onEditar(ProgresoEntity progreso);
        void onEliminar(ProgresoEntity progreso);
    }

    private final List<ProgresoEntity> registros = new ArrayList<>();
    private final Listener listener;

    public ProgresoAdapter(Listener listener) {
        this.listener = listener;
    }

    public void actualizar(List<ProgresoEntity> nuevos) {
        registros.clear();
        if (nuevos != null) registros.addAll(nuevos);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProgresoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_progreso, parent, false);
        return new ProgresoViewHolder(view);
    }


    @Override
    public void onBindViewHolder(
            @NonNull ProgresoViewHolder holder,
            int position) {

        ProgresoEntity registro = registros.get(position);

        holder.unidad.setText(registro.getUnidad());

        String dificultad = registro.getDificultad();

        if (dificultad != null &&
                dificultad.startsWith("Resultado:")) {

            holder.dificultad.setText(
                    dificultad.replace(
                            "Resultado:",
                            "Puntuación:"
                    )
            );

        } else {

            holder.dificultad.setText(
                    "Dificultad: " + dificultad
            );
        }

        holder.fecha.setText(
                "Registrado: " + registro.getFecha()
        );

        holder.repetir.setText(
                registro.isNecesitaRepetir()
                        ? "Pendiente de repaso"
                        : "Práctica realizada"
        );

        holder.editar.setOnClickListener(
                v -> listener.onEditar(registro)
        );

        holder.eliminar.setOnClickListener(
                v -> listener.onEliminar(registro)
        );
    }


    @Override
    public int getItemCount() {
        return registros.size();
    }

    static class ProgresoViewHolder extends RecyclerView.ViewHolder {
        final TextView unidad, dificultad, fecha, repetir;
        final MaterialButton editar, eliminar;

        ProgresoViewHolder(@NonNull View itemView) {
            super(itemView);
            unidad = itemView.findViewById(R.id.tvProgresoUnidad);
            dificultad = itemView.findViewById(R.id.tvProgresoDificultad);
            fecha = itemView.findViewById(R.id.tvProgresoFecha);
            repetir = itemView.findViewById(R.id.tvProgresoRepetir);
            editar = itemView.findViewById(R.id.btnEditarProgresoItem);
            eliminar = itemView.findViewById(R.id.btnEliminarProgresoItem);
        }
    }
}
