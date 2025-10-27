package com.delivery.repository;

import com.delivery.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para a entidade Cliente.
 * Contém todo o SQL para CRUD.
 */
public class ClienteDAO {

    /**
     * Lista todos os clientes do banco de dados.
     */
    public List<Cliente> listarTodos() {
        String sql = "SELECT * FROM cliente";
        List<Cliente> clientes = new ArrayList<>();

        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setEmail(rs.getString("email"));
                cliente.setTelefone(rs.getInt("telefone"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar clientes: " + e.getMessage());
        }
        return clientes;
    }

    /**
     * Adiciona um novo cliente ao banco de dados.
     */
    public Cliente adicionar(Cliente cliente) {
        //
        String sql = "INSERT INTO cliente (nome, email, telefone) VALUES (?, ?, ?)";

        // Usamos try-with-resources para garantir que a conexão e o statement fechem
        try (Connection conexao = ConexaoFactory.getConexao();
             PreparedStatement ps = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getEmail());
            ps.setInt(3, cliente.getTelefone());

            ps.executeUpdate(); // Executa o INSERT

            // Pega o ID gerado pelo banco
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    cliente.setId(generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao adicionar cliente: " + e.getMessage());
        }
        return cliente;
    }

    // (Aqui você criaria os métodos atualizar(Cliente c) e remover(Integer id) ...)
}