package br.edu.utfpr.representante.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import br.edu.utfpr.representante.R;
import br.edu.utfpr.representante.model.Visita;

// Adapter do histórico de visitas
public class VisitaAdapter extends RecyclerView.Adapter<VisitaAdapter.ViewHolder> {

    private List<Visita> lista = new ArrayList<>();

    public void setLista(List<Visita> novaLista) {
        this.lista = novaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_visita, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Visita v = lista.get(position);

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        holder.txtData.setText(formato.format(new Date(v.data)));

        // Monta as estrelas: ★ para as preenchidas e ☆ para as vazias
        String estrelas = "";
        for (int i = 1; i <= 5; i++) {
            if (i <= v.satisfacao) {
                estrelas = estrelas + "★";
            } else {
                estrelas = estrelas + "☆";
            }
        }
        holder.txtSatisfacao.setText(estrelas);

        holder.txtValor.setText(String.format(Locale.getDefault(), "Pedido: R$ %.2f", v.valorPedido));
        holder.txtObservacao.setText(v.observacao);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtData, txtSatisfacao, txtValor, txtObservacao;

        ViewHolder(View itemView) {
            super(itemView);
            txtData = itemView.findViewById(R.id.txtData);
            txtSatisfacao = itemView.findViewById(R.id.txtSatisfacao);
            txtValor = itemView.findViewById(R.id.txtValor);
            txtObservacao = itemView.findViewById(R.id.txtObservacao);
        }
    }
}
