package br.senac.sp.cursos.service;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.repository.AlunoRepository;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;

    }

    public Aluno cadastrarAluno(Aluno aluno){

        return alunoRepository.save(aluno);


    }


}
