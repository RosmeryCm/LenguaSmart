package com.example.lenguasmart.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.model.Unidad;

import java.util.List;

public class UnidadAdapter extends RecyclerView.Adapter<UnidadAdapter.UnidadViewHolder> {

    private final List<Unidad> listaUnidades;
    private final OnUnidadClickListener listener;

    public interface OnUnidadClickListener {
        void onUnidadClick(Unidad unidad);
    }

    public UnidadAdapter(
            List<Unidad> listaUnidades,
            OnUnidadClickListener listener) {

        this.listaUnidades = listaUnidades;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UnidadViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_unidad, parent, false);

        return new UnidadViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull UnidadViewHolder holder,
            int position) {

        Unidad unidad = listaUnidades.get(position);

        holder.txtTitulo.setText(unidad.getTitulo());
        holder.txtIdioma.setText(unidad.getIdioma());
        holder.txtNivel.setText("Nivel: " + unidad.getNivel());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUnidadClick(unidad);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaUnidades.size();
    }

    public static class UnidadViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtTitulo;
        TextView txtIdioma;
        TextView txtNivel;

        public UnidadViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTitulo = itemView.findViewById(R.id.txtTituloUnidad);
            txtIdioma = itemView.findViewById(R.id.txtIdiomaUnidad);
            txtNivel = itemView.findViewById(R.id.txtNivelUnidad);
        }
    }
}
