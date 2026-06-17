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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Aluno
 */
@Controller
public class FerramentaController {

    @Autowired
    private FerramentaService service;

    @GetMapping("/ferramentas")
    public String listarTodas(Model model) {
        List<FerramentaBean> lista = service.listaFerramentas();
        model.addAttribute("listaFerramentas", lista);
        model.addAttribute("ferramenta", new FerramentaBean());
        return "lista";
    }

    @PostMapping("/ferramentas/salvar")
    public String salvar(@ModelAttribute FerramentaBean ferramenta, Model model) {
        try {
            service.novaFerramenta(ferramenta);
            return "redirect:/ferramentas";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("listaFerramentas", service.listaFerramentas());
            model.addAttribute("ferramenta", ferramenta);
            return "lista";
        }
    }

    @GetMapping("/editar")
    public String perfil(@RequestParam int id, Model model) {
        FerramentaBean ferramenta = service.buscarPorId(id);
        model.addAttribute("ferramenta", ferramenta);
        return "editar";
    }

    @PostMapping("/editar")
    public String salvarDados(@ModelAttribute FerramentaBean ferramenta, Model model) {
        try {
            service.editarFerramenta(ferramenta);
            return "redirect:/ferramentas";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("ferramenta", ferramenta);
            return "editar";
        }
    }

    @GetMapping("/ferramentas/deletar/{id}")
    public String deletarFerramenta(@PathVariable int id) {
        service.deletarFerramenta(id);
        return "redirect:/ferramentas";
    }
}
