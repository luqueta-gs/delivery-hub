package br.ucsal.deliveryhub.model;

public class Entregador {
    private int idEntregador;
    private String nomeEntregador;
    private String telefoneEntregador;
    private String veiculoEntregador;
    private boolean disponivelEntregador;

    public Entregador() {}

    public Entregador(String nomeEntregador, String telefoneEntregador, String veiculoEntregador, boolean disponivelEntregador) {
        this.nomeEntregador = nomeEntregador;
        this.telefoneEntregador = telefoneEntregador;
        this.veiculoEntregador = veiculoEntregador;
        this.disponivelEntregador = disponivelEntregador;
    }

    public int getIdEntregador() { return idEntregador; }
    public void setIdEntregador(int idEntregador) { this.idEntregador = idEntregador; }
    public String getNomeEntregador() { return nomeEntregador; }
    public void setNomeEntregador(String nomeEntregador) { this.nomeEntregador = nomeEntregador; }
    public String getTelefoneEntregador() { return telefoneEntregador; }
    public void setTelefoneEntregador(String telefoneEntregador) { this.telefoneEntregador = telefoneEntregador; }
    public String getVeiculoEntregador() { return veiculoEntregador; }
    public void setVeiculoEntregador(String veiculoEntregador) { this.veiculoEntregador = veiculoEntregador; }
    public boolean isDisponivelEntregador() { return disponivelEntregador; }
    public void setDisponivelEntregador(boolean disponivelEntregador) { this.disponivelEntregador = disponivelEntregador; }
}