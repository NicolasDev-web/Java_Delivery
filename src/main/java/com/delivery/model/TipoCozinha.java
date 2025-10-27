package com.delivery.model;

// Baseado em ambientededados_tipo_cozinha.sql
public class TipoCozinha {

    private Integer id; //
    private String nome; //
    private String descricao; //

    public TipoCozinha() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}