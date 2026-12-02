package br.edu.utfpr.representante.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import java.util.List;

import br.edu.utfpr.representante.data.Repository;
import br.edu.utfpr.representante.model.Cidade;
import br.edu.utfpr.representante.model.Cliente;

// ViewModel da tela inicial
public class MainViewModel extends AndroidViewModel {

    private Repository repository;

    // Guarda qual cidade está selecionada no Spinner
    private MutableLiveData<Long> cidadeSelecionada = new MutableLiveData<>();

    public LiveData<List<Cidade>> cidades;
    public LiveData<List<Cliente>> clientes;

    public MainViewModel(@NonNull Application application) {
        super(application);
        repository = new Repository(application);

        cidades = repository.listarCidades();

        // switchMap: toda vez que a cidade selecionada muda,
        // busca de novo a lista de clientes daquela cidade
        clientes = Transformations.switchMap(cidadeSelecionada,
                ibge -> repository.listarClientes(ibge));
    }

    public void selecionarCidade(long ibge) {
        cidadeSelecionada.setValue(ibge);
    }
}
