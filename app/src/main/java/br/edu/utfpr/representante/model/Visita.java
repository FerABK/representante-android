package br.edu.utfpr.representante.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Tabela "visita". Cada visita pertence a um cliente (pelo cnpj).
@Entity(tableName = "visita")
public class Visita {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String cnpj;
    public long data;          // data e hora em milissegundos
    public int satisfacao;     // 1 a 5 estrelas
    public double valorPedido; // 0.0 se não teve pedido
    public String observacao;
}
