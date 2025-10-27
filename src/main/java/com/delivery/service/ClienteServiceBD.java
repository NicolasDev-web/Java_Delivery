package com.delivery.service;

import com.delivery.model.Cliente;
import com.delivery.repository.ClienteDAO;
import java.util.List;

/**
 * Implementação REAL (com Banco de Dados) do serviço de cliente.
 */
public class ClienteServiceBD implements IClienteService {

    // O Service depende do DAO (Repositório)
    private final ClienteDAO clienteDAO;

    public ClienteServiceBD() {
        this.clienteDAO = new ClienteDAO();
    }

    @Override
    public List<Cliente> listarTodos() {
        // A lógica de negócio é apenas repassar a chamada
        return clienteDAO.listarTodos();
    }

    @Override
    public Cliente adicionarCliente(Cliente cliente) {
        // (Aqui poderia ter lógica de negócio,
        // ex: if (cliente.getEmail().contains("@")) ...)

        return clienteDAO.adicionar(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        // (Você precisaria implementar o método buscarPorId no DAO)
        return null; // TODO
    }
}