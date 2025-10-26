package com.delivery.controller;

import com.delivery.model.Cliente; // Importa o modelo do backend
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.List;

public class MainController {

    @FXML
    private Label statusLabel;

    // (Futuramente, injetaríamos os Services aqui)
    // private ClienteService clienteService;

    @FXML
    public void initialize() {
        // method chamado quando o FXML é carregado
        statusLabel.setText("Sistema iniciado. Pronto para operar (modo mock).");
    }

    /**
     * Ação do botão Carregar Clientes (tudo em Mock)".
     * Como não tem banco de dados, criamos dados falsos.
     */
    @FXML
    private void handleCarregarClientes() {
        System.out.println("Botão Clicado: Carregando clientes mock...");

        // --- LÓGICA DE BACKEND (Mock) ---
        // Isso normalmente viria de um 'ClienteService'
        List<Cliente> clientesMock = new ArrayList<>();

        Cliente c1 = new Cliente();
        c1.setId(1L);
        c1.setNome("João da Silva");
        c1.setEmail("joao@email.com");
        clientesMock.add(c1);

        Cliente c2 = new Cliente();
        c2.setId(2L);
        c2.setNome("Maria Souza");
        c2.setTelefone("85999998888");
        clientesMock.add(c2);

        // Atualiza o Frontend
        statusLabel.setText("Carregados " + clientesMock.size() + " clientes (mock).");

        // (Aqui você pegaria essa lista e popularia uma Tabela (TableView) no JavaFX)
        for (Cliente c : clientesMock) {
            System.out.println("Cliente: " + c.getNome());
        }
    }
}