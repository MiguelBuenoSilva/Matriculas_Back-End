package br.senac.sp.cursos.service;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;

    }

    public Aluno cadastrarAlunos(Aluno aluno) {

        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarTodosAlunos() {

        return alunoRepository.findAll();
    }

    public Optional<Aluno> buscarAlunosPorId(int id) {
        return alunoRepository.findById(id);
    }

    public boolean excluirAlunosPorId(int id) {

        Optional<Aluno> alunoExcluir = alunoRepository.findById(id);

        if (alunoExcluir.isPresent()) {
            alunoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Aluno atualizarAlunos(Aluno novoAluno) {

        Optional<Aluno> alunoAtual = alunoRepository.findById(novoAluno.getId());

        if (alunoAtual.isPresent()) {
            return alunoRepository.save(novoAluno);
        }

        return null;
    }

    public List<Aluno> findByNomeStartingWithIgnoreCase(String nome) {
        return alunoRepository.findByNomeStartingWithIgnoreCase(nome);
    }


}
