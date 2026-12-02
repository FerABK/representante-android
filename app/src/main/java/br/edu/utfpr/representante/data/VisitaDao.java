package br.edu.utfpr.representante.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

import br.edu.utfpr.representante.model.Visita;

@Dao
public interface VisitaDao {

    @Insert
    void inserir(Visita visita);

    // Histórico: visita mais recente primeiro
    @Query("SELECT * FROM visita WHERE cnpj = :cnpj ORDER BY data DESC")
    LiveData<List<Visita>> listarPorCliente(String cnpj);
}
