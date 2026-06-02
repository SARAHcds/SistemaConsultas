package br.com.SpringBoot.controller;

import br.com.SpringBoot.model.Cliente;
import br.com.SpringBoot.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import br.com.SpringBoot.dto.ClienteDTO;
import java.util.List;

//  DTO NÃO é tabela DTO só transporta os dados.

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // SALVAR CLIENTE
    @PostMapping
    public Cliente salvar(@RequestBody ClienteDTO clienteDTO){

        Cliente cliente = new Cliente();

        cliente.setNome(clienteDTO.getNome());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefone(clienteDTO.getTelefone());
        cliente.setNascimento(clienteDTO.getNascimento());

        return clienteService.salvar(cliente);
    }

    //END POINT LOGIN
    @PostMapping("/login")
    public Cliente login(@RequestBody ClienteDTO clienteDTO) {

        return clienteService.login(
                clienteDTO.getCpf(),
                clienteDTO.getNascimento()
        );
    }


    // LISTAR CLIENTES
    @GetMapping
    public List<Cliente> listar(){
        return clienteService.listar();
    }

    // BUSCAR CLIENTE POR CPF
    @GetMapping("/cpf/{cpf}")
    public Cliente buscarPorCpf(@PathVariable String cpf){return clienteService.buscarPorCpf(cpf);}


    // ATUALIZAR CLIENTE
    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable Integer id, @RequestBody Cliente cliente){
        return clienteService.atualizar(id, cliente);
    }

}
