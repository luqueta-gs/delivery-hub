package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import br.ucsal.deliveryhub.model.Endereco;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnderecoDAO {

    public void inserir(Endereco end) {
        String sql = "INSERT INTO ENDERECO (LOGRADOURO_ENDERECO, NUMERO_ENDERECO, COMPLEMENTO_ENDERECO, " +
                "BAIRRO_ENDERECO, CIDADE_ENDERECO, ESTADO_ENDERECO, CEP_ENDERECO, PONTO_REFERENCIA_ENDERECO, ID_CLIENTE) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, end.getLogradouroEndereco());
            ps.setString(2, end.getNumeroEndereco());
            ps.setString(3, end.getComplementoEndereco());
            ps.setString(4, end.getBairroEndereco());
            ps.setString(5, end.getCidadeEndereco());
            ps.setString(6, end.getEstadoEndereco());
            ps.setString(7, end.getCepEndereco());
            ps.setString(8, end.getPontoReferenciaEndereco());
            ps.setInt(9, end.getIdCliente());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) end.setIdEndereco(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir endereço: " + e.getMessage(), e);
        }
    }

    public List<Endereco> listarPorCliente(int idCliente) {
        String sql = "SELECT * FROM ENDERECO WHERE ID_CLIENTE = ?";
        List<Endereco> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Endereco e = new Endereco();
                    e.setIdEndereco(rs.getInt("ID_ENDERECO"));
                    e.setLogradouroEndereco(rs.getString("LOGRADOURO_ENDERECO"));
                    e.setNumeroEndereco(rs.getString("NUMERO_ENDERECO"));
                    e.setComplementoEndereco(rs.getString("COMPLEMENTO_ENDERECO"));
                    e.setBairroEndereco(rs.getString("BAIRRO_ENDERECO"));
                    e.setCidadeEndereco(rs.getString("CIDADE_ENDERECO"));
                    e.setEstadoEndereco(rs.getString("ESTADO_ENDERECO"));
                    e.setCepEndereco(rs.getString("CEP_ENDERECO"));
                    e.setPontoReferenciaEndereco(rs.getString("PONTO_REFERENCIA_ENDERECO"));
                    e.setIdCliente(rs.getInt("ID_CLIENTE"));
                    lista.add(e);
                }
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar endereços: " + e.getMessage(), e);
        }
    }
}