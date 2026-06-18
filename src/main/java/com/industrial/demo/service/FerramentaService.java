package com.industrial.demo.service;

import com.industrial.demo.model.FerramentaBean;
import com.industrial.demo.repository.FerramentasRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FerramentaService {

    @Autowired
    private FerramentasRepository rservice;

    public void novaFerramenta(FerramentaBean tool) {
        String msg = "";
        if (tool.getNome() == null || tool.getNome().isEmpty())
            msg += "Nome não preenchido! ";
        
        if (tool.getHorasUso() != null && tool.getHorasUso() < 0)
            msg += "Horas de uso inválidas! ";
        
        if (tool.getVidaUtilMaxima() == null || tool.getVidaUtilMaxima() <= 0)
            msg += "Vida útil máxima inválida! ";
        
        if (tool.getGalpao() == null || tool.getGalpao().getId() == null)
            msg += "Galpão não selecionado! ";
        
        if (tool.getResponsavel() == null || tool.getResponsavel().getId() == null)
            msg += "Responsável não selecionado! ";
        
        if (!msg.isEmpty())
            throw new IllegalArgumentException("Erro de validação: " + msg);
        rservice.novaferramenta(tool);
    }

    public List<FerramentaBean> listaFerramentas() {
        return rservice.listaFerrametas();
    }

    public void editarFerramenta(FerramentaBean tool) {
        String msg = "";
        if (tool.getNome() == null || tool.getNome().trim().isEmpty())
            msg += "Nome não pode ficar em branco! ";
        
        if (tool.getHorasUso() == null)
            
            tool.setHorasUso(0);
        
        else if (tool.getHorasUso() < 0)
            msg += "Horas de uso não podem ser negativas! ";
        
        if (tool.getVidaUtilMaxima() == null || tool.getVidaUtilMaxima() <= 0)
            msg += "Vida útil máxima deve ser maior que zero! ";
        
        if (!msg.isEmpty())
            throw new IllegalArgumentException("Erro na edição: " + msg);
        rservice.editar(tool);
    }

    public FerramentaBean buscarPorId(Long id) {
        if (id == null || id <= 0)
            throw new IllegalArgumentException("ID inválido.");
        return rservice.buscarPorId(id);
    }

    public void deletarFerramenta(Long id) {
        rservice.deletebyid(id);
    }
}
