package br.senac.sp.cursos.dto.response;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.model.Matricula;

import java.time.LocalDate;

public record MatriculaResponseDTO (
        Integer id,
        LocalDate dataMatricula,
        Aluno aluno,
        Curso curso
) {
    public MatriculaResponseDTO(Matricula matricula) {
        this(
                matricula.getId(),
                matricula.getDataMatricula(),
                matricula.getAlunos(),
                matricula.getCursos()
        );
    }
}
