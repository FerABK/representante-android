package br.edu.utfpr.representante.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import br.edu.utfpr.representante.model.Cliente;

@Dao
public interface ClienteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void inserir(Cliente cliente);

    // ASC = data mais antiga primeiro. Quem nunca foi visitado tem 0,
    // então aparece no topo da lista (é o mais urgente).
    @Query("SELECT * FROM cliente WHERE ibgeCidade = :ibge ORDER BY ultimaVisita ASC")
    LiveData<List<Cliente>> listarPorCidade(long ibge);

    @Query("UPDATE cliente SET ultimaVisita = :data WHERE cnpj = :cnpj")
    void atualizarUltimaVisita(String cnpj, long data);
}
