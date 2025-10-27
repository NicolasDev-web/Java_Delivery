package com.delivery.model;

// Baseado em ambientededados_restaurante_pagamento.sql
public class RestaurantePagamento {

    private Integer idRestaurante; //
    private Integer idPagamento; //

    public RestaurantePagamento() {}

    public Integer getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(Integer idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public Integer getIdPagamento() {
        return idPagamento;
    }

    public void setIdPagamento(Integer idPagamento) {
        this.idPagamento = idPagamento;
    }
}