package br.com.SpringBoot.repository;

import br.com.SpringBoot.model.Cliente;
import br.com.SpringBoot.model.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;


public interface ColaboradorRepository extends JpaRepository<Colaborador, Integer> {

    boolean existsByCpf(String cpf);
    Colaborador findByCpfAndSenha(String cpf, String senha);
}