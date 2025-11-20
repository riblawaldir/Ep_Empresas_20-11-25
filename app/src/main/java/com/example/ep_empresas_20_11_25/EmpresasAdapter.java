package com.example.ep_empresas_20_11_25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EmpresasAdapter extends RecyclerView.Adapter<EmpresasAdapter.ViewHolder> {

    private List<empresas> list;
    private Context context;

    public EmpresasAdapter(Context context, List<empresas> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_empresa, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        empresas s = list.get(position);

        holder.txtempresas.setText(s.getNombre());
        holder.txtcontacto.setText(s.getContacto());

        holder.btnSave.setOnClickListener(v -> {
            empresasRepository repo = new empresasRepository(context);
            repo.addFavorite(s);
            holder.btnSave.setText("Guardado ✔");
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtempresas, txtcontacto;
        Button btnSave;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtempresas = itemView.findViewById(R.id.txtEmpresa);
            txtcontacto = itemView.findViewById(R.id.txtcontacto);
            btnSave = itemView.findViewById(R.id.btnSave);
        }
    }
}
