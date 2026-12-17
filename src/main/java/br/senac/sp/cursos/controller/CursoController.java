package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.model.Curso;
import br.senac.sp.cursos.service.CursoService;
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
@RequestMapping("/v1/api/cursos")
@Tag(name = "Cursos", description = "Gerenciamento de cursos, carga horária e status de atividade.")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    @Operation(summary = "Cadastrar novo curso", description = "Cria o registro de um novo curso no sistema.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Curso cadastrado com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos.", content = @Content)
    })
    public ResponseEntity<Curso> cadastrarNovoCurso(@RequestBody Curso curso) {
        return ResponseEntity.status(201).body(cursoService.cadastrarNovoCurso(curso));
    }

    @GetMapping
    @Operation(summary = "Listar todos os cursos", description = "Retorna os cursos de forma paginada.")
    public ResponseEntity<Page<Curso>> listarTodosCursos(Pageable paginacao) {
        return ResponseEntity.ok(cursoService.listarTodosCursos(paginacao));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar curso por ID", description = "Busca um curso específico através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso encontrado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado.", content = @Content)
    })
    public ResponseEntity<Curso> buscarCursosPorId(@PathVariable int id) {
        return ResponseEntity.ok(cursoService.buscarCursosPorId(id));
    }

    @GetMapping("/titulo")
    @Operation(summary = "Buscar cursos por título", description = "Lista os cursos cujo título começa com o texto informado.")
    public ResponseEntity<List<Curso>> findByTituloStartingWithIgnoreCase(@RequestParam("titulo") String titulo) {
        return ResponseEntity.ok(cursoService.findByTituloStartingWithIgnoreCase(titulo));
    }

    @GetMapping("/ativos")
    @Operation(summary = "Listar cursos ativos", description = "Retorna apenas os cursos ativos.")
    public ResponseEntity<List<Curso>> listarCursosAtivos() {
        return ResponseEntity.ok(cursoService.listarCursosAtivos());
    }

    @GetMapping("/inativos")
    @Operation(summary = "Listar cursos inativos", description = "Retorna apenas os cursos inativos.")
    public ResponseEntity<List<Curso>> listarCursosInativos() {
        return ResponseEntity.ok(cursoService.listarCursosInativos());
    }

    @GetMapping("/horario-menor")
    @Operation(summary = "Filtrar cursos por carga horária", description = "Lista cursos com carga horária menor ou igual ao valor informado.")
    public ResponseEntity<List<Curso>> buscarPorCargaHorariaMenorOuIgual(@RequestParam("cargaHoraria") Integer horas) {
        return ResponseEntity.ok(cursoService.buscarPorCargaHorariaMenorOuIgual(horas));
    }

    @GetMapping("/horario-maior")
    @Operation(summary = "Filtrar cursos por carga horária", description = "Lista cursos com carga horária maior ou igual ao valor informado.")
    public ResponseEntity<List<Curso>> buscarPorCargaHorariaMaiorOuIgual(@RequestParam("cargaHoraria") Integer horas) {
        return ResponseEntity.ok(cursoService.buscarPorCargaHorariaMaiorOuIgual(horas));
    }

    @PutMapping
    @Operation(summary = "Atualizar dados de um curso", description = "Atualiza os dados de um curso existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Curso atualizado com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado.", content = @Content)
    })
    public ResponseEntity<Curso> atualizarCursos(@RequestBody Curso cursoAtualizado) {
        return ResponseEntity.ok(cursoService.atualizarCursos(cursoAtualizado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir curso por ID", description = "Remove um curso através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Curso excluído com sucesso!", content = @Content),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado.", content = @Content)
    })
    public ResponseEntity<Void> excluirCursoPorId(@PathVariable int id) {
        cursoService.excluirCursoPorId(id);
        return ResponseEntity.noContent().build();
    }
}
