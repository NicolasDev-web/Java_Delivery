package com.delivery.model;
// Baseado no ENUM('Ativo','Inativo','Em entrega')
public enum StatusEntregador {
    ATIVO("Ativo"),
    INATIVO("Inativo"),
    EM_ENTREGA("Em entrega");

    private final String valor;
    StatusEntregador(String valor) { this.valor = valor; }
    public String getValor() { return valor; }

    public static StatusEntregador fromString(String texto) {
        // ... (lógica similar ao StatusPedido.fromString) ...
        for (StatusEntregador s : StatusEntregador.values()) {
            if (s.valor.equalsIgnoreCase(texto)) return s;
        }
        return INATIVO;
    }
}