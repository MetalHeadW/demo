package com.desafio.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import com.desafio.demo.Dao.UsuarioDao;
import com.desafio.demo.Model.Usuario;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UsuarioController {
    @Autowired
    UsuarioDao dao;

    @GetMapping("/usuario/cadastro")
    public String cadastroUsuario() {
        return "cadastroUsuario";
    }

    @PostMapping("/usuario/novo")
    public String novoUsuario(Usuario usuario) {
        System.out.println("Salvando Usuário");
        dao.save(usuario);
        return "redirect:/usuario/lista";

    }

    @GetMapping("/usuario/lista")
    public ModelAndView listaUsuario() {

        ModelAndView mv = new ModelAndView("listaUsuario");
        List<Usuario> usuarios = dao.findAll();

        mv.addObject("usuarios", usuarios);
        return mv;
    }

    @GetMapping("/usuario/login")
    public String login() {
        return "login";
    }

    @PostMapping("/usuario/login")
    public String autenticar(String email, String senha) {
        Usuario usuario = dao.findByEmail(email);

        if (usuario != null && usuario.getSenha().equals(senha)) {
            return "redirect:/usuario/lista";
        }

        return "login";
    }

    @GetMapping("/usuario/excluir/{id}")
    public String delete(@PathVariable("id") int id) {
        dao.deleteById(id);
        return "redirect:/usuario/lista";
    }

}