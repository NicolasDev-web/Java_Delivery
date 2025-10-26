package com.delivery.service;

import com.delivery.model.Cliente;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// ainda estou utilizando dados locais
public class ClienteService {

    // Nossa "base de dados" mock
    private final List<Cliente> clientesMock = new ArrayList<>();
    private long proximoId = 1;

    public ClienteService() {
        // Carga inicial de dados falsos
        //Essa parte tá dando erro, vou ajeitar depois
        adicionarCliente(new Cliente("João da Silva", "joao@email.com", "85911112222"));
        adicionarCliente(new Cliente("Maria Souza", "maria@email.com", "85933334444"));
    }

    //retorna a lista de clientes
    public List<Cliente> listarTodos() {
        // Retorna uma cópia da lista para evitar modificações externas
        return new ArrayList<>(clientesMock);
    }

    // só simula o mock dos clientes e dimuka um id
    public Cliente adicionarCliente(Cliente cliente) {
        // Simula o auto-incremento de um banco de dados
        cliente.setId(proximoId++);
        clientesMock.add(cliente);
        System.out.println("Cliente adicionado: " + cliente.getNome());
        return cliente;
    }

    /**
     * Busca um cliente pelo ID.
     * Retorna null se não encontrar.
     */
    public Cliente buscarPorId(Long id) {
        for (Cliente c : clientesMock) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    // (adicionar metodos como atualizarCliente, removerCliente, etc.)
}