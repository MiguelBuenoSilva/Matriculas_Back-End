package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.service.CursoService;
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
@RequestMapping("/v1/api/cursos")
@Tag(name = "Cursos", description = "Gerenciamento de cursos, carga horária e status de atividade.")
public class CursoController {


    private CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    @Operation(summary = "Cadastrar novo curso", description = "Cria o registro de um novo curso no sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Curso cadastrado com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos.", content = @Content)
    })
    public ResponseEntity cadastrarNovoCurso(@RequestBody Curso curso) {
        return ResponseEntity
                .status(201)
                .body(cursoService.cadastrarNovoCurso(curso));
    }

    @GetMapping
    @Operation(summary = "Listar todos os cursos", description = "Retorna todos os cursos cadastrados (ativos e inativos).")
    public ResponseEntity<List<Curso>> listarTodosCursos() {
        return ResponseEntity.ok(cursoService.listarTodosCursos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar curso por ID", description = "Busca um curso específico através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso encontrado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado.", content = @Content)
    })
    public ResponseEntity buscarCursosPorId(@PathVariable("id") int id) {
        Optional cursoEncontrado = cursoService.buscarCursosPorId(id);
        if (cursoEncontrado.isPresent()) {
            return ResponseEntity.ok(cursoEncontrado.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/titulo")
    @Operation(summary = "Buscar cursos por título", description = "Lista os cursos cujo título começa com o texto informado (ignora maiúsculas e minúsculas).")
    public ResponseEntity<List<Curso>> findByNomeStartingWithIgnoreCase(@RequestParam("titulo") String titulo) {
        return ResponseEntity.status(200).body(cursoService.findByTituloStartingWithIgnoreCase(titulo));
    }

    @GetMapping("/ativos")
    @Operation(summary = "Listar cursos ativos", description = "Retorna apenas os cursos com status ativo = true.")
    public ResponseEntity<List<Curso>> listarCursosAtivos() {
        return ResponseEntity.ok(cursoService.listarCursosAtivos());
    }

    @GetMapping("/inativos")
    @Operation(summary = "Listar cursos inativos", description = "Retorna apenas os cursos com status inativo = false.")
    public ResponseEntity<List<Curso>> listarCursosInativos() {
        return ResponseEntity.ok(cursoService.listarCursosInativos());
    }


    @GetMapping("/horario-menor")
    @Operation(summary = "Filtrar cursos por carga horária miníma", description = "Lista cursos com carga horária menor ou igual ao valor informado.")
    public ResponseEntity<List<Curso>> buscarPorCargaHorariaMenorOuIgual(@RequestParam("cargaHoraria") Integer horas) {
        return ResponseEntity.ok(cursoService.buscarPorCargaHorariaMenorOuIgual(horas));
    }

    @GetMapping("/horario-maior")
    @Operation(summary = "Filtrar cursos por carga horária máxima", description = "Lista cursos com carga horária maior ou igual ao valor informado.")
    public ResponseEntity<List<Curso>> buscarPorCargaHorariaMaiorOuIgual(@RequestParam("cargaHoraria") Integer horas) {
        return ResponseEntity.ok(cursoService.buscarPorCargaHorariaMaiorOuIgual(horas));
    }

    @PutMapping
    @Operation(summary = "Atualizar dados de um curso", description = "Atualiza os dados de um curso existente a partir do ID informado.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso atualizado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado.", content = @Content)
    })
    public ResponseEntity atualizarCursos(@RequestBody Curso cursoAtualizado) {
        Curso novoCurso = cursoService.atualizarCursos(cursoAtualizado);
        if (novoCurso != null) {
            return ResponseEntity.status(200).body(novoCurso);
        }
        return ResponseEntity.status(404).build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir curso por ID", description = "Remove um curso do sistema através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Curso excluído com sucesso!", content = @Content),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado.", content = @Content)
    })
    public ResponseEntity<?> excluirCursoPorId(@PathVariable("id") int id) {
        if (cursoService.excluirCursoPorId(id)) {
            return ResponseEntity.status(204).build();
        }
        Map<String, Object> erro = new HashMap<>();
        erro.put("status", 404);
        erro.put("mensagem", "O curso com ID " + id + " não foi encontrado!");
        erro.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(404).body(erro);
    }

}
