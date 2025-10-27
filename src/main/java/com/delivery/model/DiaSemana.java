package com.delivery.model;
// Baseado no ENUM('Segunda','Terça','Quarta','Quinta','Sexta','Sábado','Domingo')
public enum DiaSemana {
    SEGUNDA("Segunda"),
    TERCA("Terça"),
    QUARTA("Quarta"),
    QUINTA("Quinta"),
    SEXTA("Sexta"),
    SABADO("Sábado"),
    DOMINGO("Domingo");

    private final String valor;
    DiaSemana(String valor) { this.valor = valor; }
    public String getValor() { return valor; }

    public static DiaSemana fromString(String texto) {
        for (DiaSemana d : DiaSemana.values()) {
            if (d.valor.equalsIgnoreCase(texto)) return d;
        }
        return SEGUNDA;
    }
}