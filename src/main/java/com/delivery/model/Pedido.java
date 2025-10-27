package com.delivery.model;
import java.time.LocalTime;

public class Pedido {
    private Integer id; //
    private Integer idCliente; //
    private StatusPedido status; //
    private Integer idPagamento; //
    private int avaliacao; //
    private double precoPedido; //
    private Integer idEntregador; //
    private Integer idRestaurante; //
    private LocalTime inicioPedido; //
    private LocalTime fimPedido; //
    private Integer idEnderecoCliente; //

    public Pedido() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public Integer getIdPagamento() {
        return idPagamento;
    }

    public void setIdPagamento(Integer idPagamento) {
        this.idPagamento = idPagamento;
    }

    public int getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(int avaliacao) {
        this.avaliacao = avaliacao;
    }

    public double getPrecoPedido() {
        return precoPedido;
    }

    public void setPrecoPedido(double precoPedido) {
        this.precoPedido = precoPedido;
    }

    public Integer getIdEntregador() {
        return idEntregador;
    }

    public void setIdEntregador(Integer idEntregador) {
        this.idEntregador = idEntregador;
    }

    public Integer getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(Integer idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public LocalTime getInicioPedido() {
        return inicioPedido;
    }

    public void setInicioPedido(LocalTime inicioPedido) {
        this.inicioPedido = inicioPedido;
    }

    public LocalTime getFimPedido() {
        return fimPedido;
    }

    public void setFimPedido(LocalTime fimPedido) {
        this.fimPedido = fimPedido;
    }

    public Integer getIdEnderecoCliente() {
        return idEnderecoCliente;
    }

    public void setIdEnderecoCliente(Integer idEnderecoCliente) {
        this.idEnderecoCliente = idEnderecoCliente;
    }
}