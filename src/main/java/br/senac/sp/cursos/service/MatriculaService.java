package br.senac.sp.cursos.service;

import br.senac.sp.cursos.dto.request.MatriculaRequestDTO;
import br.senac.sp.cursos.dto.response.MatriculaResponseDTO;
import br.senac.sp.cursos.exceptions.ResourceNotFoundException;
import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.model.Matricula;
import br.senac.sp.cursos.repository.AlunoRepository;
import br.senac.sp.cursos.repository.CursoRepository;
import br.senac.sp.cursos.repository.MatriculaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            AlunoRepository alunoRepository,
                            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public MatriculaResponseDTO cadastrarMatricula(MatriculaRequestDTO dto) {
        Aluno aluno = alunoRepository.findById(dto.aluno())
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com ID: " + dto.aluno()));

        Curso curso = cursoRepository.findById(dto.curso())
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com ID: " + dto.curso()));

        Matricula matricula = new Matricula();
        matricula.setDataMatricula(dto.dataMatricula());
        matricula.setAlunos(aluno);
        matricula.setCursos(curso);

        return new MatriculaResponseDTO(matriculaRepository.save(matricula));
    }

    public Page<MatriculaResponseDTO> listarTodasMatriculas(Pageable paginacao) {
        return matriculaRepository.findAll(paginacao)
                .map(MatriculaResponseDTO::new);
    }

    public MatriculaResponseDTO buscarMatriculaPorId(int id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada com ID: " + id));

        return new MatriculaResponseDTO(matricula);
    }

    public MatriculaResponseDTO atualizarMatricula(MatriculaRequestDTO dto) {
        if (dto.id() == null || !matriculaRepository.existsById(dto.id())) {
            throw new ResourceNotFoundException("Matrícula não encontrada para atualização.");
        }

        Aluno aluno = alunoRepository.findById(dto.aluno())
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com ID: " + dto.aluno()));

        Curso curso = cursoRepository.findById(dto.curso())
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com ID: " + dto.curso()));

        Matricula matricula = new Matricula();
        matricula.setId(dto.id());
        matricula.setDataMatricula(dto.dataMatricula());
        matricula.setAlunos(aluno);
        matricula.setCursos(curso);

        return new MatriculaResponseDTO(matriculaRepository.save(matricula));
    }

    public boolean excluirMatriculaPorId(int id) {
        if (!matriculaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Matrícula não encontrada com ID: " + id);
        }

        matriculaRepository.deleteById(id);
        return true;
    }
}
