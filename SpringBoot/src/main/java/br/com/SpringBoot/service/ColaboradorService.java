package br.com.SpringBoot.service;

import br.com.SpringBoot.model.Colaborador;
import br.com.SpringBoot.repository.ColaboradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColaboradorService {

    @Autowired
    private ColaboradorRepository colaboradorRepository;


    //LOGIN
    public Colaborador login(String cpf, String senha) {
        return colaboradorRepository.findByCpfAndSenha(cpf, senha);

    }
    // SALVAR
    public Colaborador salvar(Colaborador colaborador) {
        if(colaboradorRepository.existsByCpf(colaborador.getCpf())) {
            throw new IllegalArgumentException("Colaborador já cadastrado");
        }

        return colaboradorRepository.save(colaborador);
    }

    // LISTAR
    public List<Colaborador> listar(){
        return colaboradorRepository.findAll();
    }

    // BUSCAR COLABORADOR POR ID
    public Colaborador buscarPorId(Integer id){
        return colaboradorRepository.findById(id).orElse(null);
    }

    // ATUALIZAR COLABORADOR
    public Colaborador atualizar(Integer id, Colaborador colaborador) {

            Colaborador colaboradorExistente = colaboradorRepository.findById(id).orElse(null);
        if(colaboradorExistente != null){

            colaboradorExistente.setNome(colaborador.getNome());
            colaboradorExistente.setCpf(colaborador.getCpf());
            colaboradorExistente.setSenha(colaborador.getSenha());
            return colaboradorRepository.save(colaboradorExistente);
        }

        return null;
    }
}