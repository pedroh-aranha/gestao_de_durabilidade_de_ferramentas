package com.industrial.demo.model;

import java.time.LocalDateTime;

public class OrdemServicoBean {
    private Long id;
    private Long idFerramenta;
    private UsuarioBean tecnico;
    private String descricao;
    private LocalDateTime dataAbertura;
    private LocalDateTime dataFechamento;
    private String status = "Aberta"; // "Aberta" / "Encerrada"

    public OrdemServicoBean() {}

    public OrdemServicoBean(Long id, Long idFerramenta, UsuarioBean tecnico, String descricao, LocalDateTime dataAbertura, LocalDateTime dataFechamento) {
        this.id = id;
        this.idFerramenta = idFerramenta;
        this.tecnico = tecnico;
        this.descricao = descricao;
        this.dataAbertura = dataAbertura;
        this.dataFechamento = dataFechamento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdFerramenta() {
        return idFerramenta;
    }

    public void setIdFerramenta(Long idFerramenta) {
        this.idFerramenta = idFerramenta;
    }

    public UsuarioBean getTecnico() {
        return tecnico;
    }

    public void setTecnico(UsuarioBean tecnico) {
        this.tecnico = tecnico;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDateTime getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDateTime dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
