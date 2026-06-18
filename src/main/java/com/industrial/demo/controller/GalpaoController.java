package com.industrial.demo.controller;

import com.industrial.demo.model.GalpaoBean;
import com.industrial.demo.repository.GalpaoRepository;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GalpaoController {

    @Autowired
    private GalpaoRepository galpaoRepository;

    @GetMapping("/galpoes")
    public String listarGalpoes(Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogado") == null) return "redirect:/login";
        List<GalpaoBean> lista = galpaoRepository.listarAtivos();
        model.addAttribute("listaGalpoes", lista);
        model.addAttribute("galpao", new GalpaoBean());
        return "galpoes";
    }

    @PostMapping("/galpoes/salvar")
    public String salvar(@ModelAttribute GalpaoBean galpao, HttpSession session) {
        if (session.getAttribute("usuarioLogado") == null) return "redirect:/login";
        galpao.setAtivo(true);
        galpaoRepository.salvar(galpao);
        return "redirect:/galpoes";
    }

    // Exercício 4 - soft delete
    @GetMapping("/galpao/desativar/{id}")
    public String desativar(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("usuarioLogado") == null) return "redirect:/login";
        galpaoRepository.desativar(id);
        return "redirect:/galpoes";
    }
}
