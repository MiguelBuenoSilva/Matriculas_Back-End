package br.senac.sp.cursos.repository;

import br.senac.sp.cursos.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Integer> {
}
