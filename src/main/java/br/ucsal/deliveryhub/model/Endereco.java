package br.ucsal.deliveryhub.model;

public class Endereco {
    private int idEndereco;
    private String logradouroEndereco;
    private String numeroEndereco;
    private String complementoEndereco;
    private String bairroEndereco;
    private String cidadeEndereco;
    private String estadoEndereco;
    private String cepEndereco;
    private String pontoReferenciaEndereco;
    private int idCliente;

    public Endereco() {}

    public int getIdEndereco() { return idEndereco; }
    public void setIdEndereco(int idEndereco) { this.idEndereco = idEndereco; }
    public String getLogradouroEndereco() { return logradouroEndereco; }
    public void setLogradouroEndereco(String logradouroEndereco) { this.logradouroEndereco = logradouroEndereco; }
    public String getNumeroEndereco() { return numeroEndereco; }
    public void setNumeroEndereco(String numeroEndereco) { this.numeroEndereco = numeroEndereco; }
    public String getComplementoEndereco() { return complementoEndereco; }
    public void setComplementoEndereco(String complementoEndereco) { this.complementoEndereco = complementoEndereco; }
    public String getBairroEndereco() { return bairroEndereco; }
    public void setBairroEndereco(String bairroEndereco) { this.bairroEndereco = bairroEndereco; }
    public String getCidadeEndereco() { return cidadeEndereco; }
    public void setCidadeEndereco(String cidadeEndereco) { this.cidadeEndereco = cidadeEndereco; }
    public String getEstadoEndereco() { return estadoEndereco; }
    public void setEstadoEndereco(String estadoEndereco) { this.estadoEndereco = estadoEndereco; }
    public String getCepEndereco() { return cepEndereco; }
    public void setCepEndereco(String cepEndereco) { this.cepEndereco = cepEndereco; }
    public String getPontoReferenciaEndereco() { return pontoReferenciaEndereco; }
    public void setPontoReferenciaEndereco(String pontoReferenciaEndereco) { this.pontoReferenciaEndereco = pontoReferenciaEndereco; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
}