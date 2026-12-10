package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.service.AlunoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/alunos")
public class AlunoController {


    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<Aluno> salvar(@RequestBody Aluno aluno) {

        Aluno novoAluno = alunoService.cadastrarAluno(aluno);
        return ResponseEntity.status(201).body(novoAluno);
    }
}
