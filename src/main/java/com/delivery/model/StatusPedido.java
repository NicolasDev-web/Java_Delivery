package com.delivery.model;
// Baseado no ENUM('Pendente','Em preparo','Saiu para entrega','Entregue','Cancelado')
public enum StatusPedido {
    PENDENTE("Pendente"),
    EM_PREPARO("Em preparo"),
    SAIU_PARA_ENTREGA("Saiu para entrega"),
    ENTREGUE("Entregue"),
    CANCELADO("Cancelado");

    private final String valor;
    StatusPedido(String valor) { this.valor = valor; }
    public String getValor() { return valor; }

    // Converte a String do BD para o Enum
    public static StatusPedido fromString(String texto) {
        for (StatusPedido s : StatusPedido.values()) {
            if (s.valor.equalsIgnoreCase(texto)) {
                return s;
            }
        }
        return PENDENTE; // Padrão
    }
}