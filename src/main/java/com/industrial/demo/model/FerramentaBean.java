/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.industrial.demo.model;

/**
 *
 * @author Aluno
 */
public class FerramentaBean {

    private int id;
    private String nome;
    private Integer horasUso;
    private int vidaUtilMaxima;

    public FerramentaBean() {
    }

    public FerramentaBean(int id, String nome, Integer horasUso, int vidaUtilMaxima) {
        this.id = id;
        this.nome = nome;
        this.horasUso = horasUso;
        this.vidaUtilMaxima = vidaUtilMaxima;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public int getVidaUtilMaxima() {
        return vidaUtilMaxima;
    }

    public void setVidaUtilMaxima(int vidaUtilMaxima) {
        this.vidaUtilMaxima = vidaUtilMaxima;
    }

    

    public double getPercentualDesgaste() {
        if (vidaUtilMaxima <= 0) {
            return 0.0;
        }
        return ((double) horasUso / vidaUtilMaxima) * 100;
    }

}
