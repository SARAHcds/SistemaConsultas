package br.com.SpringBoot.repository;

import br.com.SpringBoot.enums.StatusMedico;
import  org.springframework.data.jpa.repository.JpaRepository;
import br.com.SpringBoot.model.Medico;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
@Repository
public interface MedicoRepository extends JpaRepository<Medico, Integer>{

    //ordenando pelo Repository, a regra da tela já vem orhanizada do banco
    Medico findByCpfAndSenha(String cpf, String senha);

    //Seleciona a especialidade e lista as especialidades
    @Query("SELECT DISTINCT m.especialidade FROM Medico m WHERE m.status = 'ATIVO'")
    List<String> listarEspecialidades();

    // seleciona os medicos de acordo com a especialidade
    @Query("SELECT m FROM Medico m WHERE m.especialidade = :especialidade AND m.status = 'ATIVO'")
    List<Medico> buscarPorEspecialidade(String especialidade);

}
