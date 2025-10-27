package com.delivery.model;

// Baseado em ambientededados_restaurante_tipo_cozinha.sql
public class RestauranteTipoCozinha {

    private Integer idRestaurante; //
    private Integer idTipoCozinha; //

    public RestauranteTipoCozinha() {}

    public Integer getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(Integer idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public Integer getIdTipoCozinha() {
        return idTipoCozinha;
    }

    public void setIdTipoCozinha(Integer idTipoCozinha) {
        this.idTipoCozinha = idTipoCozinha;
    }
}