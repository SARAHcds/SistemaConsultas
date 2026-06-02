package br.com.SpringBoot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FrontController {
    // faz com que aceese index.html de cara e selecione paciente medico ou administrativo
    @GetMapping("/")
    public String Inicio() {
        return "index";
    }

    @GetMapping("/login-medico")
    public String loginMedico(  ) {
        return "login-medico";
    }

    @GetMapping("/controle-medico")
    public String abrirControleMedico() {return "controle-medico";}

    @GetMapping("/login-colaborador")
    public String abrirLoginColaborador() {
        return "login-colaborador";
    }

    @GetMapping("/controle-colaborador")
    public String abrirControleColaborador() {
        return "controle-colaborador";
    }

    @GetMapping("/login-cliente")
    public String loginCliente() {
        return "login-cliente";
    }

    @GetMapping("/cadastro-cliente")
    public String cadastroCliente() {
        return "cadastro-cliente";
    }

    @GetMapping("/controle-consulta-cliente")
    public String controleConsultasCliente() {
        return "controle-consulta-cliente";
    }

}