package br.com.SpringBoot.service;

import br.com.SpringBoot.model.Cliente;
import br.com.SpringBoot.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;


    //LOGIN
    public Cliente login(String cpf, LocalDate nascimento) {
        return clienteRepository.findByCpfAndNascimento(cpf, nascimento);

    }

    // SALVAR
    public Cliente salvar(Cliente cliente){
        if(clienteRepository.existsByCpf(cliente.getCpf())) {
            throw new IllegalArgumentException("CPF já cadastrado");
        }

        return clienteRepository.save(cliente);
    }

    // LISTAR
    public List<Cliente> listar(){
        return clienteRepository.findAll();
    }

    // BUSCAR CLIENTE POR CPF
    public Cliente buscarPorCpf(String cpf){return clienteRepository.findByCpf(cpf);}

    // ATUALIZAR CLIENTE
    public Cliente atualizar(Integer id, Cliente cliente){

        Cliente clienteExistente = clienteRepository.findById(id).orElse(null);

        if(clienteExistente != null){

            clienteExistente.setNome(cliente.getNome());
            clienteExistente.setCpf(cliente.getCpf());
            clienteExistente.setEmail(cliente.getEmail());
            clienteExistente.setTelefone(cliente.getTelefone());
            clienteExistente.setNascimento(cliente.getNascimento());

            return clienteRepository.save(clienteExistente);
        }

        return null;
    }

    //DELETAR CLIENTE
    public void deletarCliente(Integer id){
        clienteRepository.deleteById(id);
    }

}