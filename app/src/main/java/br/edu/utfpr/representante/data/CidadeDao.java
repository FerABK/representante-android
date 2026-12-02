package br.edu.utfpr.representante.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import br.edu.utfpr.representante.model.Cidade;

@Dao
public interface CidadeDao {

    // IGNORE: se a cidade já existe, não faz nada (não dá erro)
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void inserir(Cidade cidade);

    @Query("SELECT * FROM cidade ORDER BY nome")
    LiveData<List<Cidade>> listar();
}
