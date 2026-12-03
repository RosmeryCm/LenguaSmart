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

    public interface OnUnidadClickListener {
        void onClick(Unidad unidad);
    }

    private final List<Unidad> unidades;
    private final OnUnidadClickListener listener;

    public UnidadAdapter(List<Unidad> unidades, OnUnidadClickListener listener) {
        this.unidades = unidades;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UnidadViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_unidad, parent, false);

        return new UnidadViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull UnidadViewHolder holder, int position) {
        Unidad unidad = unidades.get(position);

        holder.tvTitulo.setText(unidad.getTitulo());
        holder.tvIdioma.setText(unidad.getIdioma());
        holder.tvNivel.setText("Nivel: " + unidad.getNivel());
        holder.tvCantidad.setText(
                unidad.getCantidadPalabras() + " palabras"
        );

        holder.itemView.setOnClickListener(v -> listener.onClick(unidad));
    }

    @Override
    public int getItemCount() {
        return unidades.size();
    }

    static class UnidadViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitulo;
        TextView tvIdioma;
        TextView tvNivel;
        TextView tvCantidad;

        public UnidadViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitulo = itemView.findViewById(R.id.tvTituloUnidad);
            tvIdioma = itemView.findViewById(R.id.tvIdiomaUnidad);
            tvNivel = itemView.findViewById(R.id.tvNivelUnidad);
            tvCantidad = itemView.findViewById(R.id.tvCantidadUnidad);
        }
    }
}
