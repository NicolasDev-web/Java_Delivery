package com.delivery.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoFactory {

    // !! IMPORTANTE !!
    // Preencha com seus dados do MySQL.
    private static final String URL = "jdbc:mysql://localhost:3306/ambientededados";
    private static final String USUARIO = "root"; // (ou seu usuário)
    private static final String SENHA = "0000"; // (sua senha)

    public static Connection getConexao() {
        try {
            // Carrega o driver (opcional em versões mais novas, mas boa prática)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Retorna a conexão
            return DriverManager.getConnection(URL, USUARIO, SENHA);

        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            // Lança uma exceção em tempo de execução para parar o app se o BD falhar
            throw new RuntimeException("Falha na conexão com o BD", e);
        }
    }
}