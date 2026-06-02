package br.com.SpringBoot.controller;

import br.com.SpringBoot.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import br.com.SpringBoot.model.Medico;
import br.com.SpringBoot.service.MedicoService;
import br.com.SpringBoot.dto.MedicoDTO;
import java.util.List;

@RestController
@RequestMapping("/medico")
public class MedicoController {


    @Autowired
    private MedicoService medicoService;

    @GetMapping("/teste")
    public List<Medico> teste() {
        return medicoService.listar();
    }


    //SALVAR
    @PostMapping
    public Medico salvar(@RequestBody MedicoDTO medicoDTO){

        Medico medico = new Medico();

        medico.setNome(medicoDTO.getNome());
        medico.setCpf(medicoDTO.getCpf());
        medico.setTelefone(medicoDTO.getTelefone());
        medico.setEspecialidade(medicoDTO.getEspecialidade());
        medico.setStatus(medicoDTO.getStatus());

        return medicoService.salvar(medico);
    }

    @PostMapping("/login")
    public Medico login(@RequestBody Medico medico) {
        return medicoService.login(medico.getCpf(), medico.getSenha());
    }

    //LISTAR
    @GetMapping
    public List<Medico> listar(){
        return medicoService.listar();
    }

    //BUSCAR MEDICO
    @GetMapping("/{id}")
    public Medico buscarPorId(@PathVariable Integer id) {
        return medicoService.buscarPorId(id);
    }

    // BUSCAR MÉDICO POR ESPECIALIDADE
    @GetMapping("/especialidade/{especialidade}")
    public List<Medico> buscarPorEspecialidade(@PathVariable String especialidade) {
        return medicoService.buscarPorEspecialidade(especialidade);
    }

    //LISTAR ESPECIALIDADE
    @GetMapping("/especialidades")
    public List<String> listarEspecialidades() {
        return medicoService.listarEspecialidades();
    }

    //ATUALIZAR MÉDICO

    @PutMapping("/{id}")
    public Medico atualizarMedico(@PathVariable Integer id, @RequestBody Medico medico){
        return medicoService.atualizarMedico(id,medico);
    }

    //INATIVAR MEDICO
    @PutMapping("/inativar/{id}")
    public Medico inativarMedico(@PathVariable Integer id){
        return medicoService.inativarMedico(id);
    }
}