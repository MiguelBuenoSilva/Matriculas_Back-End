package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.dto.request.MatriculaRequestDTO;
import br.senac.sp.cursos.dto.response.MatriculaResponseDTO;
import br.senac.sp.cursos.service.MatriculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/matriculas")
@Tag(name = "Matrículas", description = "Gerenciamento de matrículas dos alunos nos cursos.")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @PostMapping
    @Operation(summary = "Realizar nova matrícula", description = "Matricula um aluno em um curso.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Matrícula realizada com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos.", content = @Content),
            @ApiResponse(responseCode = "404", description = "Aluno ou curso não encontrado.", content = @Content)
    })
    public ResponseEntity<MatriculaResponseDTO> cadastrarMatricula(@Valid @RequestBody MatriculaRequestDTO dto) {
        return ResponseEntity.status(201).body(matriculaService.cadastrarMatricula(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todas as matrículas", description = "Retorna as matrículas de forma paginada.")
    public ResponseEntity<Page<MatriculaResponseDTO>> listarTodasMatriculas(Pageable paginacao) {
        return ResponseEntity.ok(matriculaService.listarTodasMatriculas(paginacao));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar matrícula por ID", description = "Busca uma matrícula pelo seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Matrícula encontrada com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada.", content = @Content)
    })
    public ResponseEntity<MatriculaResponseDTO> buscarMatriculaPorId(@PathVariable int id) {
        return ResponseEntity.ok(matriculaService.buscarMatriculaPorId(id));
    }

    @PutMapping
    @Operation(summary = "Atualizar matrícula", description = "Atualiza os dados de uma matrícula existente.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Matrícula atualizada com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos.", content = @Content),
            @ApiResponse(responseCode = "404", description = "Matrícula, aluno ou curso não encontrado.", content = @Content)
    })
    public ResponseEntity<MatriculaResponseDTO> atualizarMatricula(@Valid @RequestBody MatriculaRequestDTO dto) {
        return ResponseEntity.ok(matriculaService.atualizarMatricula(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir matrícula por ID", description = "Remove uma matrícula através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Matrícula excluída com sucesso!", content = @Content),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada.", content = @Content)
    })
    public ResponseEntity<Void> excluirMatricula(@PathVariable int id) {
        matriculaService.excluirMatriculaPorId(id);
        return ResponseEntity.noContent().build();
    }
}
