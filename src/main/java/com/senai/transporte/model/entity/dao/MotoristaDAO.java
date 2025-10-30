package com.senai.transporte.model.entity.dao;

import java.sql.Connection;        // Importa a classe Connection (necessária para conexões com o banco de dados)
import java.sql.PreparedStatement; // Importa a classe PreparedStatement (importante para evitar SQL Injection)
import java.sql.ResultSet;         // Importa a classe ResultSet (necessária para manipular resultados de consultas)
import java.sql.SQLException;      // Importa a classe SQLException (necessária para tratar erros de SQL)
import java.util.ArrayList;        // Importa a classe ArrayList (necessária para manipular listas)
import java.util.List;             // Importa a interface List (necessária para manipular listas)

import com.senai.transporte.config.ConnectionFactory; // Importa a classe ConnectionFactory (responsável por gerenciar conexões com o banco de dados)
import com.senai.transporte.model.entity.Motorista;   // Importa a classe Motorista (entidade que representa um motorista)

public class MotoristaDAO {

    /**
     * Insere um novo Motorista no banco de dados.
     */
    public void inserir(Motorista motorista) {
        String sql = "INSERT INTO Motorista (nome, cpf) VALUES (?, ?)"; // SQL parametrizado para evitar SQL Injection
        Connection conn = null; // Inicializa a conexão
        PreparedStatement stmt = null; // Inicializa o PreparedStatement
        try {
            conn = ConnectionFactory.getConnection(); // 🌟 Obtém a conexão
            stmt = conn.prepareStatement(sql); // Prepara a declaração SQL
            stmt.setString(1, motorista.getNome()); // Define o valor do primeiro parâmetro (nome)
            stmt.setString(2, motorista.getCpf()); // Define o valor do segundo parâmetro (cpf)
            stmt.executeUpdate(); // Executa a inserção
            System.out.println("Motorista inserido com sucesso!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir Motorista.", e);
        } finally {
            // Garante o fechamento dos recursos
            ConnectionFactory.closeConnection(conn);
        }
    }

    /**
     * Busca todos os Motoristas.
     */
    public List<Motorista> buscarTodos() {
        String sql = "SELECT id_motorista, nome, cpf FROM Motorista";
        List<Motorista> motoristas = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = ConnectionFactory.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery(); // Executa a consulta

            while (rs.next()) {
                Motorista m = new Motorista();
                m.setIdMotorista(rs.getInt("id_motorista"));
                m.setNome(rs.getString("nome"));
                m.setCpf(rs.getString("cpf"));
                motoristas.add(m);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar Motoristas.", e);
        } finally {
            // Fechar RS, STMT, CONN (boas práticas)
            ConnectionFactory.closeConnection(conn);
        }
        return motoristas;
    }
    // Exercício:
    // Implementar buscarPorId, atualizar, deletar

    public Motorista buscarPorId(int id) { // Implementa o método buscarPorId
        String sql = "SELECT id_motorista, nome, cpf FROM Motorista WHERE id_motorista = ?";
        Motorista motorista = null;    // Inicializa o Motorista como null
        Connection conn = null;        // Inicializa a conexão
        PreparedStatement stmt = null; // Inicializa o PreparedStatement
        ResultSet rs = null;           // Inicializa o ResultSet

        try { // Tenta executar o bloco de código
            conn = ConnectionFactory.getConnection(); // Obtém a conexão
            stmt = conn.prepareStatement(sql); // Prepara a declaração SQL
            stmt.setInt(1, id); // Define o valor do parâmetro (id_motorista)
            rs = stmt.executeQuery(); // Executa a consulta

            if (rs.next()) { // Se houver um resultado
                motorista = new Motorista(); // Cria um novo objeto Motorista
                motorista.setIdMotorista(rs.getInt("id_motorista")); // Define o ID do Motorista
                motorista.setNome(rs.getString("nome")); // Define o nome do Motorista
                motorista.setCpf(rs.getString("cpf")); // Define o CPF do Motorista
            }
        } catch (SQLException e) { // Captura exceções SQL
            throw new RuntimeException("Erro ao buscar Motorista por ID.", e); // Lança uma RuntimeException com a mensagem de erro
        } finally { // Bloco finally para garantir o fechamento da conexão
            ConnectionFactory.closeConnection(conn); // Garante o fechamento da conexão
        }
        return motorista; // Retorna o Motorista encontrado (ou null se não encontrado)
    }

    public void atualizar(Motorista motorista) { // Implementa o método atualizar                          
        String sql = "UPDATE Motorista SET nome = ?, cpf = ? WHERE id_motorista = ?"; // SQL parametrizado para evitar SQL Injection
        Connection conn = null; // Inicializa a conexão
        PreparedStatement stmt = null; // Inicializa o PreparedStatement

        try {
            conn = ConnectionFactory.getConnection(); // Obtém a conexão
            stmt = conn.prepareStatement(sql); // Prepara a declaração SQL
            stmt.setString(1, motorista.getNome()); // Define o valor do primeiro parâmetro (nome)
            stmt.setString(2, motorista.getCpf()); // Define o valor do segundo parâmetro (cpf)
            stmt.setInt(3, motorista.getIdMotorista()); // Define o valor do terceiro parâmetro (id_motorista)
            stmt.executeUpdate(); // Executa a atualização
            System.out.println("Motorista atualizado com sucesso!"); // Mensagem de sucesso
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar Motorista.", e); // Lança uma RuntimeException com a mensagem de erro
        } finally {
            ConnectionFactory.closeConnection(conn); // Garante o fechamento da conexão
        }
    }


    public void deletar(int id) {
        String sql = "DELETE FROM Motorista WHERE id_motorista = ?"; // SQL parametrizado para evitar SQL Injection
        Connection conn = null; // Inicializa a conexão
        PreparedStatement stmt = null; // Inicializa o PreparedStatement

        try {
            conn = ConnectionFactory.getConnection(); // Obtém a conexão
            stmt = conn.prepareStatement(sql); // Prepara a declaração SQL
            stmt.setInt(1, id); // Define o valor do parâmetro (id_motorista)
            stmt.executeUpdate(); // Executa a deleção
            System.out.println("Motorista deletado com sucesso!"); // Mensagem de sucesso
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar Motorista.", e); // Lança uma RuntimeException com a mensagem de erro
        } finally {
            ConnectionFactory.closeConnection(conn); // Garante o fechamento da conexão
        }
    }
}