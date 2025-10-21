package com.finan.orcamento.controller;

import com.finan.orcamento.model.UsuarioModel;
import com.finan.orcamento.repositories.UsuarioRepository;
import com.finan.orcamento.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public String getUsuarioPage(Model model) {
        model.addAttribute("usuarioModel", new UsuarioModel());
        return "usuarioPage";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UsuarioModel> cadastraUsuario(@ModelAttribute UsuarioModel usuarioModel) {
        return ResponseEntity.ok(usuarioService.cadastrarUsuario(usuarioModel));
    }

    @GetMapping("pesquisa")
    public String listarUsuarios(Model model) {
        List<UsuarioModel> usuarios = usuarioService.buscarUsuario();
        model.addAttribute("usuarios", usuarios);
        model.addAttribute("usuarioModel", new UsuarioModel());
        return "usuarioPage";
    }

    @GetMapping("/search")
    @ResponseBody
    public List<UsuarioModel> searchUsuarios(@RequestParam String searchTerm) {
        System.out.println("Buscando usuários com termo: " + searchTerm);
        try {
            List<UsuarioModel> usuarios = usuarioRepository.findByNomeUsuarioContainingIgnoreCase(searchTerm);
            System.out.println("Encontrados " + usuarios.size() + " usuários");
            return usuarios;
        } catch (Exception e) {
            System.err.println("Erro ao buscar usuários: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @GetMapping("/all")
    @ResponseBody
    public List<UsuarioModel> getAllUsuarios() {
        try {
            System.out.println("Buscando todos os usuários");
            List<UsuarioModel> usuarios = usuarioService.buscarUsuario();
            System.out.println("Encontrados " + usuarios.size() + " usuários");
            return usuarios;
        } catch (Exception e) {
            System.err.println("Erro ao buscar todos os usuários: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @GetMapping("/test")
    @ResponseBody
    public String testEndpoint() {
        return "Endpoint funcionando!";
    }

}