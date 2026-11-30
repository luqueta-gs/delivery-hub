package br.ucsal.deliveryhub.model;

import java.math.BigDecimal;

public class Produto {
    private int idProduto;
    private String nomeProduto;
    private String descricaoProduto;
    private BigDecimal precoProduto;
    private String categoriaProduto;

    public Produto() {}

    public Produto(String nomeProduto, String descricaoProduto, BigDecimal precoProduto, String categoriaProduto) {
        this.nomeProduto = nomeProduto;
        this.descricaoProduto = descricaoProduto;
        this.precoProduto = precoProduto;
        this.categoriaProduto = categoriaProduto;
    }

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }
    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }
    public String getDescricaoProduto() { return descricaoProduto; }
    public void setDescricaoProduto(String descricaoProduto) { this.descricaoProduto = descricaoProduto; }
    public BigDecimal getPrecoProduto() { return precoProduto; }
    public void setPrecoProduto(BigDecimal precoProduto) { this.precoProduto = precoProduto; }
    public String getCategoriaProduto() { return categoriaProduto; }
    public void setCategoriaProduto(String categoriaProduto) { this.categoriaProduto = categoriaProduto; }
}