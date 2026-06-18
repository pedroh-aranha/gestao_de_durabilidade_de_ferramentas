package com.industrial.demo.controller;

import com.industrial.demo.model.FerramentaBean;
import com.industrial.demo.model.GalpaoBean;
import com.industrial.demo.model.UsuarioBean;
import com.industrial.demo.repository.GalpaoRepository;
import com.industrial.demo.repository.UsuarioRepository;
import com.industrial.demo.service.FerramentaService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FerramentaController {

    @Autowired
    private FerramentaService service;

    @Autowired
    private GalpaoRepository galpaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private boolean verificarSessao(HttpSession session) {
        return session.getAttribute("usuarioLogado") != null;
    }

    @GetMapping("/ferramentas")
    public String listarTodas(Model model, HttpSession session) {
        if (!verificarSessao(session)) return "redirect:/login";
        List<FerramentaBean> lista = service.listaFerramentas();
        model.addAttribute("listaFerramentas", lista);
        model.addAttribute("ferramenta", new FerramentaBean());
        model.addAttribute("galpoes", galpaoRepository.listarAtivos());
        model.addAttribute("usuarios", usuarioRepository.listarTodos());
        return "lista";
    }

    @PostMapping("/ferramentas/salvar")
    public String salvar(@ModelAttribute FerramentaBean ferramenta,
                         @RequestParam Long idGalpao,
                         @RequestParam Long idResponsavel,
                         Model model, HttpSession session) {
        if (!verificarSessao(session)) return "redirect:/login";
        GalpaoBean g = new GalpaoBean();
        g.setId(idGalpao);
        ferramenta.setGalpao(g);

        UsuarioBean u = new UsuarioBean();
        u.setId(idResponsavel);
        ferramenta.setResponsavel(u);

        try {
            service.novaFerramenta(ferramenta);
            return "redirect:/ferramentas";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("listaFerramentas", service.listaFerramentas());
            model.addAttribute("ferramenta", ferramenta);
            model.addAttribute("galpoes", galpaoRepository.listarAtivos());
            model.addAttribute("usuarios", usuarioRepository.listarTodos());
            return "lista";
        }
    }

    @GetMapping("/editar")
    public String perfil(@RequestParam Long id, Model model, HttpSession session) {
        if (!verificarSessao(session)) return "redirect:/login";
        model.addAttribute("ferramenta", service.buscarPorId(id));
        model.addAttribute("galpoes", galpaoRepository.listarAtivos());
        model.addAttribute("usuarios", usuarioRepository.listarTodos());
        return "editar";
    }

    @PostMapping("/editar")
    public String salvarDados(@ModelAttribute FerramentaBean ferramenta,
                              @RequestParam Long idGalpao,
                              @RequestParam Long idResponsavel,
                              Model model, HttpSession session) {
        if (!verificarSessao(session)) return "redirect:/login";
        GalpaoBean g = new GalpaoBean();
        g.setId(idGalpao);
        ferramenta.setGalpao(g);

        UsuarioBean u = new UsuarioBean();
        u.setId(idResponsavel);
        ferramenta.setResponsavel(u);

        try {
            service.editarFerramenta(ferramenta);
            return "redirect:/ferramentas";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("ferramenta", ferramenta);
            model.addAttribute("galpoes", galpaoRepository.listarAtivos());
            model.addAttribute("usuarios", usuarioRepository.listarTodos());
            return "editar";
        }
    }

    @GetMapping("/ferramentas/deletar/{id}")
    public String deletarFerramenta(@PathVariable Long id, HttpSession session) {
        if (!verificarSessao(session)) return "redirect:/login";
        service.deletarFerramenta(id);
        return "redirect:/ferramentas";
    }
}
