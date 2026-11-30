package br.ucsal.deliveryhub.model;

import java.math.BigDecimal;

public class ProdutoPedido {
    private int idPedido;
    private int idProduto;
    private int quantidadeProdutoPedido;
    private BigDecimal precoUnitarioProdutoPedido;

    public ProdutoPedido() {}

    public ProdutoPedido(int idPedido, int idProduto, int quantidadeProdutoPedido, BigDecimal precoUnitarioProdutoPedido) {
        this.idPedido = idPedido;
        this.idProduto = idProduto;
        this.quantidadeProdutoPedido = quantidadeProdutoPedido;
        this.precoUnitarioProdutoPedido = precoUnitarioProdutoPedido;
    }

    public int getIdPedido() { return idPedido; }
    public void setIdPedido(int idPedido) { this.idPedido = idPedido; }
    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }
    public int getQuantidadeProdutoPedido() { return quantidadeProdutoPedido; }
    public void setQuantidadeProdutoPedido(int quantidadeProdutoPedido) { this.quantidadeProdutoPedido = quantidadeProdutoPedido; }
    public BigDecimal getPrecoUnitarioProdutoPedido() { return precoUnitarioProdutoPedido; }
    public void setPrecoUnitarioProdutoPedido(BigDecimal precoUnitarioProdutoPedido) { this.precoUnitarioProdutoPedido = precoUnitarioProdutoPedido; }
}