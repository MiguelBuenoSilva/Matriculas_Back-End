package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.model.Aluno;
import br.senac.sp.cursos.service.AlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/v1/api/alunos")
@Tag(name = "Alunos", description = "Gerenciamento do cadastro de alunos do sistema.")
public class AlunoController {


    private AlunoService alunoService;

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
        return ResponseEntity
                .status(201)
                .body(alunoService.cadastrarAlunos(aluno));

    }

    @GetMapping
    @Operation(summary = "Listar todos os alunos", description = "Retorna a lista completa de alunos cadastrados.")
    public ResponseEntity<List<Aluno>>listarTodosAlunos(){
        return ResponseEntity.ok(alunoService.listarTodosAlunos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno por ID", description = "Busca um aluno específico através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aluno encontrado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado.", content = @Content)
    })
    public ResponseEntity<Aluno> buscarAlunosPorId(@PathVariable("id") int id) {
        Optional<Aluno> alunoEncontrado = alunoService.buscarAlunosPorId(id);
        if (alunoEncontrado.isPresent()) {
            return ResponseEntity.ok(alunoEncontrado.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/nome")
    @Operation(summary = "Buscar alunos por nome", description = "Lista os alunos cujo nome começa com o texto informado (ignora maiúsculas e minúsculas).")
    public ResponseEntity<List<Aluno>> findByNomeStartingWithIgnoreCase(@RequestParam String nome) {
        return ResponseEntity.status(200).body(alunoService.findByNomeStartingWithIgnoreCase(nome));
    }


    @PutMapping
    @Operation(summary = "Atualizar dados de um aluno", description = "Atualiza os dados de um aluno existente a partir do ID informado no corpo da requisição.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Aluno atualizado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado.", content = @Content)
    })
    public ResponseEntity<Aluno> atualizarAlunos(@RequestBody Aluno alunoAtualizado) {

        Aluno novoAluno = alunoService.atualizarAlunos(alunoAtualizado);
        if (novoAluno != null) {
            return ResponseEntity.status(200).body(novoAluno);
        }

        return ResponseEntity.status(404).build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir aluno por ID", description = "Remove um aluno do sistema através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Aluno excluído com sucesso!", content = @Content),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado.", content = @Content)
    })
    public ResponseEntity<?> excluirLivro(@PathVariable("id") int id) {
        if (alunoService.excluirAlunosPorId(id)) {
            return ResponseEntity.status(204).build();
        }

        Map<String, Object> erro = new HashMap<>();
        erro.put("status", 404);
        erro.put("mensagem", "O aluno com ID " + id + " não foi encontrado!");
        erro.put("timestamp", LocalDateTime.now());

        return ResponseEntity.status(404).body(erro);
    }
}
