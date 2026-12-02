package br.edu.utfpr.representante.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.edu.utfpr.representante.R;
import br.edu.utfpr.representante.model.Cidade;
import br.edu.utfpr.representante.model.Cliente;
import br.edu.utfpr.representante.viewmodel.MainViewModel;

// Tela inicial: escolhe a cidade e vê os clientes dela
public class MainActivity extends AppCompatActivity implements ClienteAdapter.Listener {

    private Spinner spinnerCidade;
    private RecyclerView recyclerClientes;
    private Button btnNovoCliente;

    private MainViewModel viewModel;
    private ClienteAdapter adapter;
    private List<Cidade> listaCidades = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerCidade = findViewById(R.id.spinnerCidade);
        recyclerClientes = findViewById(R.id.recyclerClientes);
        btnNovoCliente = findViewById(R.id.btnNovoCliente);

        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        // Configura a lista de clientes
        adapter = new ClienteAdapter(this);
        recyclerClientes.setLayoutManager(new LinearLayoutManager(this));
        recyclerClientes.setAdapter(adapter);

        // Quando a lista de cidades do banco mudar, atualiza o Spinner
        viewModel.cidades.observe(this, cidades -> {
            listaCidades = cidades;
            ArrayAdapter<Cidade> adapterSpinner = new ArrayAdapter<>(
                    this, android.R.layout.simple_spinner_dropdown_item, cidades);
            spinnerCidade.setAdapter(adapterSpinner);
        });

        // Quando escolher uma cidade, avisa o ViewModel
        spinnerCidade.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Cidade cidade = listaCidades.get(position);
                viewModel.selecionarCidade(cidade.ibge);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Quando a lista de clientes mudar, atualiza a tela
        viewModel.clientes.observe(this, clientes -> adapter.setLista(clientes));

        btnNovoCliente.setOnClickListener(v -> {
            Intent intent = new Intent(this, CadastroClienteActivity.class);
            startActivity(intent);
        });
    }

    // Clicou no cliente: abre a tela de visitas
    @Override
    public void aoClicarNoCliente(Cliente cliente) {
        Intent intent = new Intent(this, VisitasActivity.class);
        intent.putExtra("cnpj", cliente.cnpj);
        intent.putExtra("nome", cliente.nomeFantasia);
        startActivity(intent);
    }

    // Clicou em Ligar: abre o discador do celular (não precisa de permissão)
    @Override
    public void aoClicarEmLigar(Cliente cliente) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + cliente.telefone));
        startActivity(intent);
    }
}
