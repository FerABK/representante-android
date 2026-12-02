package br.edu.utfpr.representante.data;

import android.app.Application;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import br.edu.utfpr.representante.model.Cidade;
import br.edu.utfpr.representante.model.Cliente;
import br.edu.utfpr.representante.model.Endereco;
import br.edu.utfpr.representante.model.Visita;

// O Repository é quem conversa com o banco e com a internet.
// Os ViewModels só falam com ele.
public class Repository {

    private AppDatabase db;

    // Gravar no banco e acessar a internet não pode ser na thread principal,
    // então usamos uma thread separada.
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    public Repository(Application app) {
        db = AppDatabase.getInstance(app);
    }

    // ---------- Consultas (LiveData já roda fora da thread principal) ----------

    public LiveData<List<Cidade>> listarCidades() {
        return db.cidadeDao().listar();
    }

    public LiveData<List<Cliente>> listarClientes(long ibgeCidade){
        return db.clienteDao().listarPorCidade(ibgeCidade);
    }

    public LiveData<List<Visita>> listarVisitas(String cnpj) {
        return db.visitaDao().listarPorCliente(cnpj);
    }

    // ---------- Gravações ----------

    // Insere a cidade (se ainda não existir) e depois o cliente
    public void salvarCliente(Cliente cliente, Cidade cidade) {
        executor.execute(() -> {
            db.cidadeDao().inserir(cidade);
            db.clienteDao().inserir(cliente);
        });
    }

    // Insere a visita e atualiza a "última visita" do cliente
    public void salvarVisita(Visita visita) {
        executor.execute(() -> {
            db.visitaDao().inserir(visita);
            db.clienteDao().atualizarUltimaVisita(visita.cnpj, visita.data);
        });
    }

    // ---------- Internet ----------

    public void buscarCep(String cep, MutableLiveData<Endereco> destino) {
        executor.execute(() -> {
            Endereco resultado = ViaCepApi.buscar(cep);
            destino.postValue(resultado); // postValue = pode ser chamado de outra thread
        });
    }
}
