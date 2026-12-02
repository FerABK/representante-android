package br.edu.utfpr.representante.model;

// Resultado da consulta ao ViaCEP (NÃO é tabela do banco)
public class Endereco {
    public String cep;
    public String logradouro;
    public String bairro;
    public String cidade;
    public String uf;
    public long ibge;
    public int ddd;
    public boolean erro;   // true se o CEP não foi encontrado / deu problema
}
