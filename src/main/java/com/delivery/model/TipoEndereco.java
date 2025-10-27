package com.delivery.model;
// Baseado no ENUM('Residencial','Comercial','Entrega','Cobranca')
public enum TipoEndereco {
    RESIDENCIAL("Residencial"),
    COMERCIAL("Comercial"),
    ENTREGA("Entrega"),
    COBRANCA("Cobranca");

    private final String valor;
    TipoEndereco(String valor) { this.valor = valor; }
    public String getValor() { return valor; }

    public static TipoEndereco fromString(String texto) {
        for (TipoEndereco t : TipoEndereco.values()) {
            if (t.valor.equalsIgnoreCase(texto)) return t;
        }
        return RESIDENCIAL;
    }
}