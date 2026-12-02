package br.edu.utfpr.representante.view;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import br.edu.utfpr.representante.R;
import br.edu.utfpr.representante.model.Cliente;

// Adapter = "ensina" o RecyclerView a desenhar cada cliente da lista
public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ViewHolder> {

    // A MainActivity implementa isso para saber dos cliques
    public interface Listener {
        void aoClicarNoCliente(Cliente cliente);
        void aoClicarEmLigar(Cliente cliente);
    }

    private List<Cliente> lista = new ArrayList<>();
    private Listener listener;

    public ClienteAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setLista(List<Cliente> novaLista) {
        this.lista = novaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cliente, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Cliente c = lista.get(position);

        holder.txtNome.setText(c.nomeFantasia);
        holder.txtContato.setText("Contato: " + c.contato + " - " + c.telefone);

        if (c.ultimaVisita == 0) {
            holder.txtUltimaVisita.setText("Nunca visitado");
        } else {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            holder.txtUltimaVisita.setText("Última visita: " + formato.format(new Date(c.ultimaVisita)));
        }

        // 7 dias em milissegundos
        long seteDias = 7L * 24 * 60 * 60 * 1000;
        long passou = System.currentTimeMillis() - c.ultimaVisita;
        boolean visitadoRecentemente = c.ultimaVisita != 0 && passou <= seteDias;

        if (visitadoRecentemente) {
            holder.itemView.setBackgroundColor(Color.parseColor("#C8E6C9")); // verde
        } else {
            holder.itemView.setBackgroundColor(Color.WHITE);
        }

        holder.itemView.setOnClickListener(v -> listener.aoClicarNoCliente(c));
        holder.btnLigar.setOnClickListener(v -> listener.aoClicarEmLigar(c));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    // Guarda as referências das views de uma linha
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNome, txtContato, txtUltimaVisita;
        Button btnLigar;

        ViewHolder(View itemView) {
            super(itemView);
            txtNome = itemView.findViewById(R.id.txtNome);
            txtContato = itemView.findViewById(R.id.txtContato);
            txtUltimaVisita = itemView.findViewById(R.id.txtUltimaVisita);
            btnLigar = itemView.findViewById(R.id.btnLigar);
        }
    }
}
