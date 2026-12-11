package br.senac.sp.cursos.repository;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Integer> {

    // Menor ou igual (<=) -> traz registros de 40h, 20h, 10h...
    List<Curso> findByCargaHorariaLessThanEqual(Integer cargaHoraria);

    // Maior ou igual (>=) -> traz registros de 40h, 60h, 80h...
    List<Curso> findByCargaHorariaGreaterThanEqual(Integer cargaHoraria);

    List<Curso> findByTituloStartingWithIgnoreCase(String titulo);
    List<Curso> findByAtivoTrue();
    List<Curso> findByAtivoFalse();

}
