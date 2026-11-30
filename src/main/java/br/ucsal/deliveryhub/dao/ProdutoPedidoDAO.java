package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import br.ucsal.deliveryhub.model.ProdutoPedido;
import java.sql.*;

public class ProdutoPedidoDAO {

    public void inserir(ProdutoPedido item) {
        String sql = "INSERT INTO PRODUTO_PEDIDO (ID_PEDIDO, ID_PRODUTO, QUANTIDADE_PRODUTO_PEDIDO, PRECO_UNITARIO_PRODUTO_PEDIDO) " +
                "VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getIdPedido());
            ps.setInt(2, item.getIdProduto());
            ps.setInt(3, item.getQuantidadeProdutoPedido());
            ps.setBigDecimal(4, item.getPrecoUnitarioProdutoPedido());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar item ao pedido: " + e.getMessage(), e);
        }
    }
}