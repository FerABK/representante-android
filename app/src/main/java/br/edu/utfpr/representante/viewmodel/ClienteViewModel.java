package br.edu.utfpr.representante.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import br.edu.utfpr.representante.data.Repository;
import br.edu.utfpr.representante.model.Cidade;
import br.edu.utfpr.representante.model.Cliente;
import br.edu.utfpr.representante.model.Endereco;

// ViewModel da tela de cadastro de cliente
public class ClienteViewModel extends AndroidViewModel {

    private Repository repository;

    // A tela observa este campo para saber quando o ViaCEP respondeu
    public MutableLiveData<Endereco> endereco = new MutableLiveData<>();

    public ClienteViewModel(@NonNull Application application) {
        super(application);
        repository = new Repository(application);
    }

    public void buscarCep(String cep) {
        repository.buscarCep(cep, endereco);
    }

    public void salvar(Cliente cliente, Endereco end) {
        // Monta a cidade com os dados que vieram do ViaCEP
        Cidade cidade = new Cidade();
        cidade.ibge = end.ibge;
        cidade.nome = end.cidade;
        cidade.ddd = end.ddd;

        repository.salvarCliente(cliente, cidade);
    }
}
