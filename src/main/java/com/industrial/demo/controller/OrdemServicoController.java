package com.industrial.demo.controller;

import com.industrial.demo.model.OrdemServicoBean;
import com.industrial.demo.model.UsuarioBean;
import com.industrial.demo.repository.OrdemServicoRepository;
import com.industrial.demo.repository.UsuarioRepository;
import com.industrial.demo.repository.FerramentasRepository;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class OrdemServicoController {

    @Autowired
    private OrdemServicoRepository ordemRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private FerramentasRepository ferramentasRepo;

    // Exercício 7 - abrir ordem de serviço
    @PostMapping("/ordens/abrir")
    public String abrirOrdem(@RequestParam Long idFerramenta,
                             @RequestParam String descricao,
                             HttpSession session) {
        if (session.getAttribute("usuarioLogado") == null) return "redirect:/login";
        UsuarioBean tecnico = (UsuarioBean) session.getAttribute("usuarioLogado");
        OrdemServicoBean os = new OrdemServicoBean();
        os.setIdFerramenta(idFerramenta);
        os.setTecnico(tecnico);
        os.setDescricao(descricao);
        ordemRepo.abrirOrdem(os);
        return "redirect:/ferramentas";
    }

    // Exercício 8 - encerrar ordem
    @GetMapping("/ordens/encerrar/{idOrdem}/{idFerramenta}")
    public String encerrarOrdem(@PathVariable Long idOrdem,
                                @PathVariable Long idFerramenta,
                                HttpSession session) {
        if (session.getAttribute("usuarioLogado") == null) return "redirect:/login";
        ordemRepo.encerrarOrdem(idOrdem, idFerramenta);
        return "redirect:/ferramentas";
    }

    // Exercício 10 - histórico técnico
    @GetMapping("/ferramentas/{id}/detalhes")
    public String detalhes(@PathVariable Long id, Model model, HttpSession session) {
        if (session.getAttribute("usuarioLogado") == null) return "redirect:/login";
        model.addAttribute("ferramenta", ferramentasRepo.buscarPorId(id));
        model.addAttribute("ordens", ordemRepo.listarPorFerramenta(id));
        return "detalhes-ferramenta";
    }
}
