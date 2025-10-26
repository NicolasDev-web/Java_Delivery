package com.delivery.model;
import java.time.LocalDateTime;

public class Pedido {
    private Long id;
    private Long idCliente;
    private String status;
    private String pagamento; // (Pode ser o ID ou o nome do método)
    private String avaliacao;
    private double precoPedido;
    private String motoboy;
    private LocalDateTime inicioPedido;
    private LocalDateTime fimPedido;
    private String enderecoRestaurante;
    private Long idRestaurante;
    private Long enderecoId;

    public Pedido() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPagamento() {
        return pagamento;
    }

    public void setPagamento(String pagamento) {
        this.pagamento = pagamento;
    }

    public String getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(String avaliacao) {
        this.avaliacao = avaliacao;
    }

    public double getPrecoPedido() {
        return precoPedido;
    }

    public void setPrecoPedido(double precoPedido) {
        this.precoPedido = precoPedido;
    }

    public String getMotoboy() {
        return motoboy;
    }

    public void setMotoboy(String motoboy) {
        this.motoboy = motoboy;
    }

    public LocalDateTime getInicioPedido() {
        return inicioPedido;
    }

    public void setInicioPedido(LocalDateTime inicioPedido) {
        this.inicioPedido = inicioPedido;
    }

    public LocalDateTime getFimPedido() {
        return fimPedido;
    }

    public void setFimPedido(LocalDateTime fimPedido) {
        this.fimPedido = fimPedido;
    }

    public String getEnderecoRestaurante() {
        return enderecoRestaurante;
    }

    public void setEnderecoRestaurante(String enderecoRestaurante) {
        this.enderecoRestaurante = enderecoRestaurante;
    }

    public Long getIdRestaurante() {
        return idRestaurante;
    }

    public void setIdRestaurante(Long idRestaurante) {
        this.idRestaurante = idRestaurante;
    }

    public Long getEnderecoId() {
        return enderecoId;
    }

    public void setEnderecoId(Long enderecoId) {
        this.enderecoId = enderecoId;
    }
}

