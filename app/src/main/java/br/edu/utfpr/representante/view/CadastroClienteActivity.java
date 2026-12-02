package br.edu.utfpr.representante.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

import br.edu.utfpr.representante.R;
import br.edu.utfpr.representante.model.Cliente;
import br.edu.utfpr.representante.model.Endereco;
import br.edu.utfpr.representante.viewmodel.ClienteViewModel;

// Tela de cadastro de cliente. Primeiro busca o CEP, depois salva.
public class CadastroClienteActivity extends AppCompatActivity {

    private EditText edtCep, edtLogradouro, edtNumero, edtBairro, edtCnpj, edtRazao,
            edtFantasia, edtContato, edtTelefone, edtEmail, edtUltimaVisita;
    private TextView txtCidade;
    private Button btnBuscarCep, btnSalvar;

    private ClienteViewModel viewModel;

    // Guarda o endereço que veio do ViaCEP
    private Endereco enderecoAtual = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_cliente);

        edtCep = findViewById(R.id.edtCep);
        btnBuscarCep = findViewById(R.id.btnBuscarCep);
        txtCidade = findViewById(R.id.txtCidade);
        edtLogradouro = findViewById(R.id.edtLogradouro);
        edtNumero = findViewById(R.id.edtNumero);
        edtBairro = findViewById(R.id.edtBairro);
        edtCnpj = findViewById(R.id.edtCnpj);
        edtRazao = findViewById(R.id.edtRazao);
        edtFantasia = findViewById(R.id.edtFantasia);
        edtContato = findViewById(R.id.edtContato);
        edtTelefone = findViewById(R.id.edtTelefone);
        edtEmail = findViewById(R.id.edtEmail);
        edtUltimaVisita = findViewById(R.id.edtUltimaVisita);
        btnSalvar = findViewById(R.id.btnSalvar);

        viewModel = new ViewModelProvider(this).get(ClienteViewModel.class);

        // Quando o ViaCEP responder, preenche os campos
        viewModel.endereco.observe(this, endereco -> {
            if (endereco == null) {
                return;
            }
            if (endereco.erro) {
                enderecoAtual = null;
                Toast.makeText(this, "CEP não encontrado", Toast.LENGTH_SHORT).show();
                return;
            }
            enderecoAtual = endereco;
            txtCidade.setText("Cidade: " + endereco.cidade + " - " + endereco.uf);
            edtLogradouro.setText(endereco.logradouro);
            edtBairro.setText(endereco.bairro);
        });

        btnBuscarCep.setOnClickListener(v -> {
            String cep = edtCep.getText().toString().trim();
            if (cep.length() != 8) {
                edtCep.setError("O CEP deve ter 8 números");
                return;
            }
            viewModel.buscarCep(cep);
        });

        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        if (enderecoAtual == null) {
            Toast.makeText(this, "Busque o CEP primeiro", Toast.LENGTH_SHORT).show();
            return;
        }

        String cnpj = edtCnpj.getText().toString().trim();
        if (cnpj.isEmpty()) {
            edtCnpj.setError("Informe o CNPJ");
            return;
        }

        // Data da última visita (opcional). Se ficar vazia, fica 0 = nunca visitado
        long ultimaVisita = 0;
        String dataTexto = edtUltimaVisita.getText().toString().trim();
        if (!dataTexto.isEmpty()) {
            try {
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                ultimaVisita = formato.parse(dataTexto).getTime();
            } catch (ParseException e) {
                edtUltimaVisita.setError("Use o formato dd/mm/aaaa");
                return;
            }
        }

        Cliente cliente = new Cliente();
        cliente.cnpj = cnpj;
        cliente.razaoSocial = edtRazao.getText().toString();
        cliente.nomeFantasia = edtFantasia.getText().toString();
        cliente.contato = edtContato.getText().toString();
        cliente.telefone = edtTelefone.getText().toString();
        cliente.email = edtEmail.getText().toString();
        cliente.ultimaVisita = ultimaVisita;
        cliente.cep = enderecoAtual.cep;
        cliente.logradouro = edtLogradouro.getText().toString();
        cliente.bairro = edtBairro.getText().toString();
        cliente.numero = edtNumero.getText().toString();
        cliente.ibgeCidade = enderecoAtual.ibge;

        viewModel.salvar(cliente, enderecoAtual);

        Toast.makeText(this, "Cliente salvo!", Toast.LENGTH_SHORT).show();
        finish(); // volta para a tela inicial
    }
}
