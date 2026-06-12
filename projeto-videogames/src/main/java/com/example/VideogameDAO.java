package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VideogameDAO {
    private Connection conexao;

    public VideogameDAO(String url) throws SQLException {
        conexao = DriverManager.getConnection(url);
        criarTabelaSeNaoExistir();
    }

    private void criarTabelaSeNaoExistir() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS videogame (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "nome TEXT NOT NULL," +
                     "plataforma TEXT," +
                     "preco REAL);";
        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void inserir(Videogame v) throws SQLException {
        String sql = "INSERT INTO videogame (nome, plataforma, preco) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getPlataforma());
            stmt.setDouble(3, v.getPreco());
            stmt.executeUpdate();
        }
    }

    public List<Videogame> listar(String campoOrdenacao) throws SQLException {
        List<Videogame> lista = new ArrayList<>();
        String sql = "SELECT * FROM videogame ORDER BY " + campoOrdenacao + " ASC";
        try (Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Videogame(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("plataforma"),
                    rs.getDouble("preco")
                ));
            }
        }
        return lista;
    }

    public Videogame buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM videogame WHERE nome = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Videogame(rs.getInt("id"), rs.getString("nome"), rs.getString("plataforma"), rs.getDouble("preco"));
                }
            }
        }
        return null;
    }

    public void atualizar(Videogame v) throws SQLException {
        String sql = "UPDATE videogame SET nome=?, plataforma=?, preco=? WHERE id=?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getPlataforma());
            stmt.setDouble(3, v.getPreco());
            stmt.setInt(4, v.getId());
            stmt.executeUpdate();
        }
    }

    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM videogame WHERE id=?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}