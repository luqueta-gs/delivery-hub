package br.ucsal.deliveryhub.service;

import br.ucsal.deliveryhub.dao.*;
import br.ucsal.deliveryhub.model.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DeliveryService {

    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final EntregadorDAO entregadorDAO = new EntregadorDAO();
    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final ProdutoPedidoDAO produtoPedidoDAO = new ProdutoPedidoDAO();
    private final PagamentoDAO pagamentoDAO = new PagamentoDAO();

    public Pedido criarPedido(int idCliente, int idEndereco) {
        Pedido pedido = new Pedido();
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setStatusPedido("Aberto");
        pedido.setValorTotal(BigDecimal.ZERO);
        pedido.setIdCliente(idCliente);
        pedido.setIdEndereco(idEndereco);
        pedido.setIdEntregador(null);

        // A chave estrangeira composta (ID_ENDERECO, ID_CLIENTE) do banco valida se o endereço é do cliente
        pedidoDAO.inserir(pedido);
        return pedido;
    }

    public void adicionarItemAoPedido(int idPedido, int idProduto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        Produto produto = produtoDAO.buscarPorId(idProduto);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        // Copia o preço atual do produto para manter o histórico no pedido
        ProdutoPedido item = new ProdutoPedido(idPedido, idProduto, quantidade, produto.getPrecoProduto());
        produtoPedidoDAO.inserir(item);
    }

    public void atribuirEntregador(int idPedido, int idEntregador) {
        Entregador entregador = entregadorDAO.buscarPorId(idEntregador);
        if (entregador == null) {
            throw new IllegalArgumentException("Entregador não encontrado.");
        }
        // Regra de negócio: entregador indisponível não pode receber pedido
        if (!entregador.isDisponivelEntregador()) {
            throw new IllegalArgumentException("Este entregador está indisponível no momento.");
        }

        pedidoDAO.atribuirEntregador(idPedido, idEntregador);
        entregadorDAO.atualizarDisponibilidade(idEntregador, false);
    }

    public void registrarPagamento(int idPedido, String formaPagamento, BigDecimal valor) {
        Pagamento pag = new Pagamento();
        pag.setFormaPagamento(formaPagamento);
        pag.setValorPagamento(valor);
        pag.setValidoPagamento(true);
        pag.setDataPagamento(LocalDateTime.now());
        pag.setIdPedido(idPedido);

        pagamentoDAO.inserir(pag);
    }
}