/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.industrial.demo.service;

import com.industrial.demo.model.FerramentaBean;
import com.industrial.demo.repository.FerramentasRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class FerramentaService {
    
    @Autowired
    private FerramentasRepository rservice;
    
     public void novaFerramenta(FerramentaBean tool) {
         String message = "";
        if (tool.getNome().isEmpty()) {
            message += "nome não preenchido!";
        }
        if (tool.getHorasUso() < 0) {
            message += "horas de uso não preenchida!";
        }
        if (tool.getVidaUtilMaxima() <= 0) {
            message += "vida util maxima não preenchida!";
        }
        if (!message.isEmpty()) {
            throw new IllegalArgumentException("Erro de validação: " + message);
        }
        
        rservice.novaferramenta(tool);
    }
    
    public List<FerramentaBean> listaFerramentas() {
        return rservice.listaFerrametas();
    }
    
    public void editarFerramenta(FerramentaBean tool) {
        String message = "";

        if (tool.getNome() == null || tool.getNome().trim().isEmpty()) {
            message += "Nome não pode ficar em branco! ";
        }
        if (tool.getHorasUso() == null) { 
            tool.setHorasUso(0);
        }
        else if (tool.getHorasUso() < 0) {
            message += "Horas de uso não podem ser negativas! ";
        }
        if (tool.getVidaUtilMaxima() <= 0) {
            message += "Vida útil máxima deve ser maior que zero! ";
        }

        if (!message.isEmpty()) {
            throw new IllegalArgumentException("Erro na edição: " + message);
        }

        rservice.editar(tool);
    }
    
    public FerramentaBean buscarPorId(int id) {
    if (id <= 0) {
        throw new IllegalArgumentException("ID inválido para busca.");
    }
    return rservice.buscarPorId(id);
}
    
    public void deletarFerramenta(int id) {
        rservice.deletebyid(id);
    }
}
