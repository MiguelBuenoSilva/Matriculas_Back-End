package br.senac.sp.cursos.service;

import br.senac.sp.cursos.exceptions.ResourceNotFoundException;
import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.repository.CursoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public Curso cadastrarNovoCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Page<Curso> listarTodosCursos(Pageable paginacao) {
        return cursoRepository.findAll(paginacao);
    }

    public Curso buscarCursosPorId(int id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com ID: " + id));
    }

    public boolean excluirCursoPorId(int id) {
        if (!cursoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Curso não encontrado com ID: " + id);
        }

        cursoRepository.deleteById(id);
        return true;
    }

    public Curso atualizarCursos(Curso novoCurso) {
        if (novoCurso.getId() == null || !cursoRepository.existsById(novoCurso.getId())) {
            throw new ResourceNotFoundException("Curso não encontrado para atualização.");
        }

        return cursoRepository.save(novoCurso);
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
