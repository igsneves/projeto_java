/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author PTOLEDO
 */
public class Produto {

    private int id;
    private String nome_time;
    private double preco;
    private String tamanhos;
    private int quantidade_estoque;
    private String material;
    private int ano_temporada;
    private String categoria;
    private String descricao_detalhada;
    private String numero_jogador;
    private String nome_jogador;

    public String getTamanhos() {
        return tamanhos;
    }

    public void setTamanhos(String tamanhoSelecionado) {
        this.tamanhos = tamanhoSelecionado;
    }

    public int getQuantidade_estoque() {
        return quantidade_estoque;
    }

    public void setQuantidade_estoque(int quantidade_estoque) {
        this.quantidade_estoque = quantidade_estoque;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getAno_temporada() {
        return ano_temporada;
    }

    public void setAno_temporada(int ano_temporada) {
        this.ano_temporada = ano_temporada;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescricao_detalhada() {
        return descricao_detalhada;
    }

    public void setDescricao_detalhada(String descricao_detalhada) {
        this.descricao_detalhada = descricao_detalhada;
    }

    public String getNumero_jogador() {
        return numero_jogador;
    }

    public void setNumero_jogador(String numero_jogador) {
        this.numero_jogador = numero_jogador;
    }

    public String getNome_jogador() {
        return nome_jogador;
    }

    public void setNome_jogador(String nome_jogador) {
        this.nome_jogador = nome_jogador;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_time() {
        return nome_time;
    }

    public void setNome_time(String descricao) {
        this.nome_time = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

}
