package br.senac.sp.cursos.repository;

import br.senac.sp.cursos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlunoRepository extends JpaRepository<Aluno, Integer> {

    List<Aluno> findByNomeStartingWithIgnoreCase(String nome);
}
