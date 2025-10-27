package com.delivery.model;

// Baseado em ambientededados_pagamento.sql
public class Pagamento {

    private Integer id; //
    private String nome; //

    public Pagamento() {}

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
}