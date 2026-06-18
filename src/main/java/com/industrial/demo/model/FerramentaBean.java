package com.industrial.demo.model;

public class FerramentaBean {
    private Long id;
    private String nome;
    private Integer horasUso;
    private Integer vidaUtilMaxima;
    private String status = "Em funcionamento"; // "Em funcionamento" ou "Parada"
    private GalpaoBean galpao;
    private UsuarioBean responsavel;

    public FerramentaBean() {}

    public FerramentaBean(Long id, String nome, Integer horasUso, Integer vidaUtilMaxima,
                          String status, GalpaoBean galpao, UsuarioBean responsavel) {
        this.id = id;
        this.nome = nome;
        this.horasUso = horasUso;
        this.vidaUtilMaxima = vidaUtilMaxima;
        this.status = status;
        this.galpao = galpao;
        this.responsavel = responsavel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getHorasUso() {
        return horasUso;
    }

    public void setHorasUso(Integer horasUso) {
        this.horasUso = horasUso;
    }

    public Integer getVidaUtilMaxima() {
        return vidaUtilMaxima;
    }

    public void setVidaUtilMaxima(Integer vidaUtilMaxima) {
        this.vidaUtilMaxima = vidaUtilMaxima;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public GalpaoBean getGalpao() {
        return galpao;
    }

    public void setGalpao(GalpaoBean galpao) {
        this.galpao = galpao;
    }

    public UsuarioBean getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(UsuarioBean responsavel) {
        this.responsavel = responsavel;
    }

   
    public double getPercentualDesgaste() {
        if (vidaUtilMaxima == null || vidaUtilMaxima <= 0) return 0.0;
        if (horasUso == null) return 0.0;
        return ((double) horasUso / vidaUtilMaxima) * 100;
    }
}
