package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.service.AlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/alunos")
@Tag(name = "Alunos", description = "Gerenciamento do cadastro de alunos do sistema.")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    @Operation(summary = "Cadastrar novo aluno", description = "Cria o registro de um novo aluno no sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Aluno cadastrado com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos.", content = @Content)
    })
    public ResponseEntity<Aluno> cadastrarAlunos(@RequestBody Aluno aluno) {
        return ResponseEntity.status(201).body(alunoService.cadastrarAlunos(aluno));
    }

    @GetMapping
    @Operation(summary = "Listar todos os alunos", description = "Retorna os alunos de forma paginada.")
    public ResponseEntity<Page<Aluno>> listarTodosAlunos(Pageable paginacao) {
        return ResponseEntity.ok(alunoService.listarTodosAlunos(paginacao));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno por ID", description = "Busca um aluno específico através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aluno encontrado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado.", content = @Content)
    })
    public ResponseEntity<Aluno> buscarAlunosPorId(@PathVariable int id) {
        return ResponseEntity.ok(alunoService.buscarAlunosPorId(id));
    }

    @GetMapping("/nome")
    @Operation(summary = "Buscar alunos por nome", description = "Lista os alunos cujo nome começa com o texto informado.")
    public ResponseEntity<List<Aluno>> findByNomeStartingWithIgnoreCase(@RequestParam String nome) {
        return ResponseEntity.ok(alunoService.findByNomeStartingWithIgnoreCase(nome));
    }

    @PutMapping
    @Operation(summary = "Atualizar dados de um aluno", description = "Atualiza os dados de um aluno existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aluno atualizado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado.", content = @Content)
    })
    public ResponseEntity<Aluno> atualizarAlunos(@RequestBody Aluno alunoAtualizado) {
        return ResponseEntity.ok(alunoService.atualizarAlunos(alunoAtualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir aluno por ID", description = "Remove um aluno através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Aluno excluído com sucesso!", content = @Content),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado.", content = @Content)
    })
    public ResponseEntity<Void> excluirAluno(@PathVariable int id) {
        alunoService.excluirAlunosPorId(id);
        return ResponseEntity.noContent().build();
    }
}
