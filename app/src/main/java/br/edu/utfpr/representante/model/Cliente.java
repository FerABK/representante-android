package br.edu.utfpr.representante.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Tabela "cliente". A chave é o CNPJ.
// Obs: a data da última visita é guardada como long (milissegundos),
// assim não precisa de TypeConverter. 0 = nunca foi visitado.
@Entity(tableName = "cliente")
public class Cliente {

    @PrimaryKey
    @NonNull
    public String cnpj = "";

    public String razaoSocial;
    public String nomeFantasia;
    public String contato;
    public String telefone;
    public String email;
    public long ultimaVisita;
    public String cep;
    public String logradouro;
    public String bairro;
    public String numero;
    public long ibgeCidade;   // liga o cliente com a cidade
}
