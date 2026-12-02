package br.edu.utfpr.representante.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import br.edu.utfpr.representante.R;
import br.edu.utfpr.representante.model.Visita;
import br.edu.utfpr.representante.viewmodel.VisitaViewModel;

// Tela do cliente: registra uma nova visita e mostra o histórico
public class VisitasActivity extends AppCompatActivity {

    private TextView txtTitulo, txtDataHora;
    private RatingBar ratingSatisfacao;
    private EditText edtValorPedido, edtObservacao;
    private Button btnSalvarVisita;
    private RecyclerView recyclerVisitas;

    private VisitaViewModel viewModel;
    private VisitaAdapter adapter;
    private String cnpj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visitas);

        txtTitulo = findViewById(R.id.txtTitulo);
        txtDataHora = findViewById(R.id.txtDataHora);
        ratingSatisfacao = findViewById(R.id.ratingSatisfacao);
        edtValorPedido = findViewById(R.id.edtValorPedido);
        edtObservacao = findViewById(R.id.edtObservacao);
        btnSalvarVisita = findViewById(R.id.btnSalvarVisita);
        recyclerVisitas = findViewById(R.id.recyclerVisitas);

        // Dados que a MainActivity mandou
        cnpj = getIntent().getStringExtra("cnpj");
        String nome = getIntent().getStringExtra("nome");
        txtTitulo.setText(nome);

        // A data/hora da visita é a de agora
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        txtDataHora.setText("Data e hora: " + formato.format(new Date()));

        viewModel = new ViewModelProvider(this).get(VisitaViewModel.class);

        adapter = new VisitaAdapter();
        recyclerVisitas.setLayoutManager(new LinearLayoutManager(this));
        recyclerVisitas.setAdapter(adapter);

        // Carrega e observa o histórico deste cliente
        viewModel.carregar(cnpj);
        viewModel.visitas.observe(this, visitas -> adapter.setLista(visitas));

        btnSalvarVisita.setOnClickListener(v -> salvarVisita());
    }

    private void salvarVisita() {
        int estrelas = (int) ratingSatisfacao.getRating();
        if (estrelas == 0) {
            Toast.makeText(this, "Informe a satisfação (1 a 5 estrelas)", Toast.LENGTH_SHORT).show();
            return;
        }

        // Valor do pedido: se estiver vazio, é 0
        double valor = 0;
        String valorTexto = edtValorPedido.getText().toString().trim();
        if (!valorTexto.isEmpty()) {
            try {
                valor = Double.parseDouble(valorTexto.replace(",", "."));
            } catch (NumberFormatException e) {
                edtValorPedido.setError("Valor inválido");
                return;
            }
        }

        Visita visita = new Visita();
        visita.cnpj = cnpj;
        visita.data = System.currentTimeMillis();
        visita.satisfacao = estrelas;
        visita.valorPedido = valor;
        visita.observacao = edtObservacao.getText().toString();

        viewModel.salvar(visita);

        // Limpa o formulário para a próxima visita
        ratingSatisfacao.setRating(0);
        edtValorPedido.setText("");
        edtObservacao.setText("");
        Toast.makeText(this, "Visita registrada!", Toast.LENGTH_SHORT).show();
    }
}
