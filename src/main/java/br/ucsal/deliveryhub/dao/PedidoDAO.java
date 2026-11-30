package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import br.ucsal.deliveryhub.model.Pedido;
import java.sql.*;

public class PedidoDAO {

    public void inserir(Pedido pedido) {
        String sql = "INSERT INTO PEDIDO (DATA_PEDIDO, STATUS_PEDIDO, VALOR_TOTAL, ID_CLIENTE, ID_ENDERECO, ID_ENTREGADOR) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setTimestamp(1, Timestamp.valueOf(pedido.getDataPedido()));
            ps.setString(2, pedido.getStatusPedido());
            ps.setBigDecimal(3, pedido.getValorTotal());
            ps.setInt(4, pedido.getIdCliente());
            ps.setInt(5, pedido.getIdEndereco());

            if (pedido.getIdEntregador() != null) {
                ps.setInt(6, pedido.getIdEntregador());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) pedido.setIdPedido(rs.getInt(1));
            }
        } catch (SQLException e) {
            // Captura inclusive a violação da FK composta (ID_ENDERECO, ID_CLIENTE) do banco
            throw new RuntimeException("Erro ao criar pedido (verifique se o cliente e o endereço pertencem um ao outro): " + e.getMessage(), e);
        }
    }

    public void atribuirEntregador(int idPedido, int idEntregador) {
        String sql = "UPDATE PEDIDO SET ID_ENTREGADOR = ?, STATUS_PEDIDO = 'Em entrega' WHERE ID_PEDIDO = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEntregador);
            ps.setInt(2, idPedido);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atribuir entregador: " + e.getMessage(), e);
        }
    }
}
