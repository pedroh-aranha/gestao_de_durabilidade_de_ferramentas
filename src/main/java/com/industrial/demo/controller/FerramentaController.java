/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.industrial.demo.controller;

import com.industrial.demo.model.FerramentaBean;
import com.industrial.demo.service.FerramentaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Aluno
 */
@Controller
@RequestMapping("/api")
public class FerramentaController {

    @Autowired
    private FerramentaService service;

    @GetMapping("/ferramentas")
    public String listarTodas(Model model) {
        List<FerramentaBean> lista = service.listaFerramentas();
        model.addAttribute("listaferramentas", lista);
        return "lista";
    }

    @PostMapping("/ferramentas/salvar")
    public String salvar(FerramentaBean ferramenta) {
        service.novaFerramenta(ferramenta);
        return "redirect:/api/ferramentas";
    }
}
