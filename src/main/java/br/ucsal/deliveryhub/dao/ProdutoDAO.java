package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import br.ucsal.deliveryhub.model.Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public void inserir(Produto prod) {
        String sql = "INSERT INTO PRODUTO (NOME_PRODUTO, DESCRICAO_PRODUTO, PRECO_PRODUTO, CATEGORIA_PRODUTO) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, prod.getNomeProduto());
            ps.setString(2, prod.getDescricaoProduto());
            ps.setBigDecimal(3, prod.getPrecoProduto());
            ps.setString(4, prod.getCategoriaProduto());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) prod.setIdProduto(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto: " + e.getMessage(), e);
        }
    }

    public Produto buscarPorId(int id) {
        String sql = "SELECT * FROM PRODUTO WHERE ID_PRODUTO = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Produto p = new Produto();
                    p.setIdProduto(rs.getInt("ID_PRODUTO"));
                    p.setNomeProduto(rs.getString("NOME_PRODUTO"));
                    p.setDescricaoProduto(rs.getString("DESCRICAO_PRODUTO"));
                    p.setPrecoProduto(rs.getBigDecimal("PRECO_PRODUTO"));
                    p.setCategoriaProduto(rs.getString("CATEGORIA_PRODUTO"));
                    return p;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto: " + e.getMessage(), e);
        }
    }

    public List<Produto> listarTodos() {
        String sql = "SELECT * FROM PRODUTO";
        List<Produto> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Produto p = new Produto();
                p.setIdProduto(rs.getInt("ID_PRODUTO"));
                p.setNomeProduto(rs.getString("NOME_PRODUTO"));
                p.setDescricaoProduto(rs.getString("DESCRICAO_PRODUTO"));
                p.setPrecoProduto(rs.getBigDecimal("PRECO_PRODUTO"));
                p.setCategoriaProduto(rs.getString("CATEGORIA_PRODUTO"));
                lista.add(p);
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos: " + e.getMessage(), e);
        }
    }
}