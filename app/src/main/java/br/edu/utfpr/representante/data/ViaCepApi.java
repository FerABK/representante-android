package br.edu.utfpr.representante.data;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import br.edu.utfpr.representante.model.Endereco;

// Faz a chamada REST no ViaCEP.
// ATENÇÃO: precisa rodar fora da thread principal (o Repository cuida disso).
public class ViaCepApi {

    public static Endereco buscar(String cep) {
        Endereco endereco = new Endereco();
        try {
            URL url = new URL("https://viacep.com.br/ws/" + cep + "/json/");
            HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setConnectTimeout(8000);
            conexao.setReadTimeout(8000);

            // Lê a resposta (texto JSON) linha por linha
            BufferedReader leitor = new BufferedReader(
                    new InputStreamReader(conexao.getInputStream()));
            StringBuilder texto = new StringBuilder();
            String linha;
            while ((linha = leitor.readLine()) != null) {
                texto.append(linha);
            }
            leitor.close();

            JSONObject json = new JSONObject(texto.toString());

            // Quando o CEP não existe, o ViaCEP devolve {"erro": true}
            if (json.has("erro")) {
                endereco.erro = true;
                return endereco;
            }

            endereco.cep = json.getString("cep");
            endereco.logradouro = json.getString("logradouro");
            endereco.bairro = json.getString("bairro");
            endereco.cidade = json.getString("localidade");
            endereco.uf = json.getString("uf");
            endereco.ibge = Long.parseLong(json.getString("ibge"));

            String ddd = json.getString("ddd");
            if (!ddd.isEmpty()) {
                endereco.ddd = Integer.parseInt(ddd);
            }
        } catch (Exception e) {
            // sem internet, CEP inválido, etc.
            endereco.erro = true;
        }
        return endereco;
    }
}
