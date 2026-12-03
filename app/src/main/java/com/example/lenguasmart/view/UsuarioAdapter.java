package com.example.lenguasmart.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.UsuarioEntity;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.UsuarioViewHolder> {

    public interface UsuarioListener {
        void onEditar(UsuarioEntity usuario);
        void onEliminar(UsuarioEntity usuario);
    }

    private final List<UsuarioEntity> usuarios = new ArrayList<>();
    private final UsuarioListener listener;

    public UsuarioAdapter(UsuarioListener listener) {
        this.listener = listener;
    }

    public void actualizarLista(List<UsuarioEntity> nuevaLista) {
        usuarios.clear();
        if (nuevaLista != null) usuarios.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UsuarioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_usuario, parent, false);
        return new UsuarioViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull UsuarioViewHolder holder, int position) {
        UsuarioEntity usuario = usuarios.get(position);
        String nombre = usuario.getNombre() == null ? "Usuario" : usuario.getNombre().trim();
        holder.tvInicial.setText(nombre.isEmpty() ? "U" : nombre.substring(0, 1).toUpperCase(Locale.getDefault()));
        holder.tvNombre.setText(nombre);
        holder.tvCorreo.setText(usuario.getCorreo() == null ? "" : usuario.getCorreo());
        holder.tvId.setText("ID: " + usuario.getId());
        holder.btnEditar.setOnClickListener(v -> {
            if (listener != null) listener.onEditar(usuario);
        });
        holder.btnEliminar.setOnClickListener(v -> {
            if (listener != null) listener.onEliminar(usuario);
        });
    }

    @Override
    public int getItemCount() {
        return usuarios.size();
    }

    static class UsuarioViewHolder extends RecyclerView.ViewHolder {
        final TextView tvInicial, tvNombre, tvCorreo, tvId;
        final MaterialButton btnEditar, btnEliminar;

        UsuarioViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInicial = itemView.findViewById(R.id.tvInicial);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvCorreo = itemView.findViewById(R.id.tvCorreo);
            tvId = itemView.findViewById(R.id.tvId);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
