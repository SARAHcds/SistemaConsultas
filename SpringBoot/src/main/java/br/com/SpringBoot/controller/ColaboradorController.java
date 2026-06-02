package br.com.SpringBoot.controller;

import br.com.SpringBoot.dto.ColaboradorDTO;
import br.com.SpringBoot.model.Colaborador;
import br.com.SpringBoot.service.ColaboradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colaborador")
public class ColaboradorController {

    @Autowired
    private ColaboradorService colaboradorService;


    // LOGIN
    @PostMapping("/login")
    public Colaborador login(@RequestBody ColaboradorDTO colaboradorDTO) {
        return colaboradorService.login(
                colaboradorDTO.getCpf(),
                colaboradorDTO.getSenha()
        );
    }

    // SALVAR COLABORADOR
    @PostMapping
    public Colaborador salvar(@RequestBody ColaboradorDTO colaboradorDTO) {

        Colaborador colaborador = new Colaborador();

        colaborador.setNome(colaboradorDTO.getNome());
        colaborador.setCpf(colaboradorDTO.getCpf());
        colaborador.setSenha(colaboradorDTO.getSenha());

        return colaboradorService.salvar(colaborador);
    }
}
