package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import br.ucsal.deliveryhub.model.Pagamento;
import java.sql.*;

public class PagamentoDAO {

    public void inserir(Pagamento pag) {
        String sql = "INSERT INTO PAGAMENTO (FORMA_PAGAMENTO, VALOR_PAGAMENTO, VALIDO_PAGAMENTO, DATA_PAGAMENTO, ID_PEDIDO) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pag.getFormaPagamento());
            ps.setBigDecimal(2, pag.getValorPagamento());
            ps.setBoolean(3, pag.isValidoPagamento());
            ps.setTimestamp(4, Timestamp.valueOf(pag.getDataPagamento()));
            ps.setInt(5, pag.getIdPedido());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) pag.setIdPagamento(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao registrar pagamento (verifique se este pedido já foi pago): " + e.getMessage(), e);
        }
    }
}