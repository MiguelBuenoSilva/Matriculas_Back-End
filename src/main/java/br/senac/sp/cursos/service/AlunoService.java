package br.senac.sp.cursos.service;

import br.senac.sp.cursos.exceptions.ResourceNotFoundException;
import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.repository.AlunoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Aluno cadastrarAlunos(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public Page<Aluno> listarTodosAlunos(Pageable paginacao) {
        return alunoRepository.findAll(paginacao);
    }

    public Aluno buscarAlunosPorId(int id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com ID: " + id));
    }

    public boolean excluirAlunosPorId(int id) {
        if (!alunoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Aluno não encontrado com ID: " + id);
        }

        alunoRepository.deleteById(id);
        return true;
    }

    public Aluno atualizarAlunos(Aluno novoAluno) {
        if (novoAluno.getId() == null || !alunoRepository.existsById(novoAluno.getId())) {
            throw new ResourceNotFoundException("Aluno não encontrado para atualização.");
        }

        return alunoRepository.save(novoAluno);
    }

    public List<Aluno> findByNomeStartingWithIgnoreCase(String nome) {
        return alunoRepository.findByNomeStartingWithIgnoreCase(nome);
    }
}
