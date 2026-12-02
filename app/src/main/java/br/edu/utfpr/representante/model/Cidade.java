package br.edu.utfpr.representante.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Tabela "cidade". A chave é o código do IBGE (vem do ViaCEP).
@Entity(tableName = "cidade")
public class Cidade {

    @PrimaryKey
    public long ibge;
    public String nome;
    public int ddd;

    // O Spinner usa o toString() para mostrar o texto de cada item
    @Override
    public String toString() {
        return nome;
    }
}
