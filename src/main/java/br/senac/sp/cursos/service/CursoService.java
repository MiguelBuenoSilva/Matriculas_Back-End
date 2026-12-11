package br.senac.sp.cursos.service;

import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {
    private CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {

        this.cursoRepository = cursoRepository;
    }

    public Curso cadastrarNovoCurso(Curso categoria) {
        return cursoRepository.save(categoria);
    }

    public List<Curso> listarTodosCursos() {

        return cursoRepository.findAll();
    }

    public Optional<Curso> buscarCursosPorId(int id) {

        return cursoRepository.findById(id);
    }

    public boolean excluirCursoPorId(int id) {

        Optional<Curso> categoriaExcluir = cursoRepository.findById(id);


        if (categoriaExcluir.isPresent()) {
            cursoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Curso atualizarCursos(Curso novaCurso) {

        Optional<Curso> cursoAtual = cursoRepository.findById(novaCurso.getId());

        if (cursoAtual.isPresent()) {
            return cursoRepository.save(novaCurso);
        }

        return null;
    }

    public List<Curso> findByTituloStartingWithIgnoreCase(String titulo) {
        return cursoRepository.findByTituloStartingWithIgnoreCase(titulo);
    }

    public List<Curso> listarCursosAtivos() {
        return cursoRepository.findByAtivoTrue();
    }
    public List<Curso> listarCursosInativos() {
        return cursoRepository.findByAtivoFalse();
    }

    public List<Curso> buscarPorCargaHorariaMenorOuIgual(Integer horas) {
        return cursoRepository.findByCargaHorariaLessThanEqual(horas);
    }

    public List<Curso> buscarPorCargaHorariaMaiorOuIgual(Integer horas) {
        return cursoRepository.findByCargaHorariaGreaterThanEqual(horas);
    }

}
