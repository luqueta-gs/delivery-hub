package br.ucsal.deliveryhub.dao;

import br.ucsal.deliveryhub.database.ConnectionFactory;
import java.math.BigDecimal;
import java.sql.*;

public class RelatorioDAO {

    // 1. Consulta à VIEW VW_RESUMO_PEDIDOS
    public void listarResumoPedidosView() {
        String sql = "SELECT * FROM VW_RESUMO_PEDIDOS";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== RESUMO DE PEDIDOS (VIEW) ===");
            while (rs.next()) {
                System.out.printf("Pedido #%d | Cliente: %s | Endereço: %s | Entregador: %s | Status: %s | Pagamento: %s | Total: R$ %.2f%n",
                        rs.getInt("ID_PEDIDO"),
                        rs.getString("NOME_CLIENTE"),
                        rs.getString("ENDERECO_ENTREGA"),
                        rs.getString("NOME_ENTREGADOR"),
                        rs.getString("STATUS_PEDIDO"),
                        rs.getString("STATUS_PAGAMENTO"),
                        rs.getBigDecimal("VALOR_TOTAL")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao consultar VW_RESUMO_PEDIDOS: " + e.getMessage(), e);
        }
    }

    // 2. Chamada à FUNCTION FN_CALCULAR_TOTAL_PEDIDO
    public BigDecimal calcularTotalPedidoFunction(int idPedido) {
        String sql = "SELECT FN_CALCULAR_TOTAL_PEDIDO(?) AS TOTAL";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    BigDecimal total = rs.getBigDecimal("TOTAL");
                    return total != null ? total : BigDecimal.ZERO;
                }
            }
            return BigDecimal.ZERO;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao executar FN_CALCULAR_TOTAL_PEDIDO: " + e.getMessage(), e);
        }
    }

    // 3. Chamada à PROCEDURE SP_FINALIZAR_PEDIDO via CallableStatement
    public void finalizarPedidoProcedure(int idPedido) {
        String sql = "{CALL SP_FINALIZAR_PEDIDO(?)}";
        try (Connection conn = ConnectionFactory.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, idPedido);
            cs.execute();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao finalizar pedido: " + e.getMessage(), e);
        }
    }
}