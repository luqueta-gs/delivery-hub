package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import br.ucsal.deliveryhub.model.Entregador;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntregadorDAO {

    public void inserir(Entregador ent) {
        String sql = "INSERT INTO ENTREGADOR (NOME_ENTREGADOR, TELEFONE_ENTREGADOR, VEICULO_ENTREGADOR, DISPONIVEL_ENTREGADOR) " +
                "VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, ent.getNomeEntregador());
            ps.setString(2, ent.getTelefoneEntregador());
            ps.setString(3, ent.getVeiculoEntregador());
            ps.setBoolean(4, ent.isDisponivelEntregador());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) ent.setIdEntregador(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir entregador: " + e.getMessage(), e);
        }
    }

    public Entregador buscarPorId(int id) {
        String sql = "SELECT * FROM ENTREGADOR WHERE ID_ENTREGADOR = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Entregador ent = new Entregador();
                    ent.setIdEntregador(rs.getInt("ID_ENTREGADOR"));
                    ent.setNomeEntregador(rs.getString("NOME_ENTREGADOR"));
                    ent.setTelefoneEntregador(rs.getString("TELEFONE_ENTREGADOR"));
                    ent.setVeiculoEntregador(rs.getString("VEICULO_ENTREGADOR"));
                    ent.setDisponivelEntregador(rs.getBoolean("DISPONIVEL_ENTREGADOR"));
                    return ent;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar entregador: " + e.getMessage(), e);
        }
    }

    public void atualizarDisponibilidade(int idEntregador, boolean disponivel) {
        String sql = "UPDATE ENTREGADOR SET DISPONIVEL_ENTREGADOR = ? WHERE ID_ENTREGADOR = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, disponivel);
            ps.setInt(2, idEntregador);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar disponibilidade: " + e.getMessage(), e);
        }
    }
}