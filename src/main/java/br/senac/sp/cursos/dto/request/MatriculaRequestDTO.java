package br.senac.sp.cursos.dto.request;

import br.senac.sp.cursos.model.Matricula;
import jakarta.validation.constraints.NotNull;


import java.time.LocalDate;

public record MatriculaRequestDTO(

        Integer id,
        @NotNull(message = "A data da matrícula é obrigatória.")
        LocalDate dataMatricula,
        @NotNull(message = "O aluno é obrigatório.")
        Integer aluno,
        @NotNull(message = "O curso é obrigatório.")
        Integer curso
)
{
        public MatriculaRequestDTO(Matricula matricula) {
                this(
                        matricula.getId(),
                        matricula.getDataMatricula(),
                        matricula.getAlunos().getId(),
                        matricula.getCursos().getId()
                );
        }
}
