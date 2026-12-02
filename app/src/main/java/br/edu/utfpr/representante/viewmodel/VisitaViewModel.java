package br.edu.utfpr.representante.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import java.util.List;

import br.edu.utfpr.representante.data.Repository;
import br.edu.utfpr.representante.model.Visita;

// ViewModel da tela de visitas (histórico + nova visita)
public class VisitaViewModel extends AndroidViewModel {

    private Repository repository;
    private MutableLiveData<String> cnpjSelecionado = new MutableLiveData<>();

    public LiveData<List<Visita>> visitas;

    public VisitaViewModel(@NonNull Application application) {
        super(application);
        repository = new Repository(application);

        visitas = Transformations.switchMap(cnpjSelecionado,
                cnpj -> repository.listarVisitas(cnpj));
    }

    public void carregar(String cnpj) {
        cnpjSelecionado.setValue(cnpj);
    }

    public void salvar(Visita visita) {
        repository.salvarVisita(visita);
    }
}
