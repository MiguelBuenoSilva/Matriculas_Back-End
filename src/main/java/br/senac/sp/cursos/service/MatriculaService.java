package br.senac.sp.cursos.service;

import br.senac.sp.cursos.dto.response.MatriculaResponseDTO;
import br.senac.sp.cursos.dto.request.MatriculaRequestDTO;
import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.model.Matricula;
import br.senac.sp.cursos.repository.AlunoRepository;
import br.senac.sp.cursos.repository.CursoRepository;
import br.senac.sp.cursos.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MatriculaService {
    private MatriculaRepository matriculaRepository;
    private  AlunoRepository alunoRepository;
    private  CursoRepository cursoRepository;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            AlunoRepository alunoRepository,
                            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public MatriculaResponseDTO cadastrarMatricula(MatriculaRequestDTO matriculaRequestDTO) {
        Aluno aluno = alunoRepository.findById(matriculaRequestDTO.aluno())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + matriculaRequestDTO.aluno()));

        Curso curso = cursoRepository.findById(matriculaRequestDTO.curso())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com ID: " + matriculaRequestDTO.curso()));

        Matricula matricula = new Matricula();
        matricula.setDataMatricula(matriculaRequestDTO.dataMatricula());
        matricula.setAlunos(aluno);
        matricula.setCursos(curso);

        Matricula salva = matriculaRepository.save(matricula);
        return new MatriculaResponseDTO(salva);
    }

    public List<MatriculaResponseDTO> listarTodasMatriculas() {
        return matriculaRepository.findAll()
                .stream()
                .map(MatriculaResponseDTO::new)
                .toList();
    }

    public Optional<MatriculaResponseDTO> buscarMatriculaPorId(int id) {
        return matriculaRepository.findById(id)
                .map(MatriculaResponseDTO::new);
    }

    public MatriculaResponseDTO atualizarMatricula(MatriculaRequestDTO matriculaRequestDTO) {
        if (matriculaRequestDTO.id() == null || !matriculaRepository.existsById(matriculaRequestDTO.id())) {
            return null;
        }

        Aluno aluno = alunoRepository.findById(matriculaRequestDTO.aluno())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com ID: " + matriculaRequestDTO.aluno()));

        Curso curso = cursoRepository.findById(matriculaRequestDTO.curso())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com ID: " + matriculaRequestDTO.curso()));

        Matricula matricula = new Matricula();
        matricula.setId(matriculaRequestDTO.id());
        matricula.setDataMatricula(matriculaRequestDTO.dataMatricula());
        matricula.setAlunos(aluno);
        matricula.setCursos(curso);

        Matricula atualizada = matriculaRepository.save(matricula);
        return new MatriculaResponseDTO(atualizada);
    }

    public boolean excluirMatriculaPorId(int id) {
        if (matriculaRepository.existsById(id)) {
            matriculaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
