package br.senac.sp.cursos.controller;

import br.senac.sp.cursos.dto.response.MatriculaResponseDTO;
import br.senac.sp.cursos.dto.request.MatriculaRequestDTO;
import br.senac.sp.cursos.service.MatriculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/v1/api/matriculas")
@Tag(name = "Matrículas", description = "Gerenciamento de matrículas dos alunos nos cursos.")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }



    @PostMapping
    @Operation(summary = "Realizar nova matrícula", description = "Matricula um aluno em um curso ativo.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Matrícula realizada com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos, ID inexistente ou curso inativo.", content = @Content)
    })
    public ResponseEntity<MatriculaResponseDTO> cadastrarMatricula(@Valid @RequestBody MatriculaRequestDTO dto) {
        return ResponseEntity
                .status(201)
                .body(matriculaService.cadastrarMatricula(dto));
    }

    @GetMapping
    @Operation(summary = "Listar todas as matrículas", description = "Retorna todas as matrículas registradas no sistema.")
    public ResponseEntity<List<MatriculaResponseDTO>> listarTodasMatriculas() {
        return ResponseEntity.ok(matriculaService.listarTodasMatriculas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar matrícula por ID", description = "Busca os detalhes de uma matrícula específica pelo seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Matrícula encontrada com sucesso!"),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada.", content = @Content)
    })
    public ResponseEntity<MatriculaResponseDTO> buscarMatriculaPorId(@PathVariable("id") int id) {
        Optional<MatriculaResponseDTO> matriculaEncontrada = matriculaService.buscarMatriculaPorId(id);
        if (matriculaEncontrada.isPresent()) {
            return ResponseEntity.ok(matriculaEncontrada.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping
    @Operation(summary = "Atualizar matrícula", description = "Atualiza os dados de uma matrícula existente (apenas se o curso estiver ativo).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Matrícula atualizada com sucesso!"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos ou curso inativo.", content = @Content),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada.", content = @Content)
    })
    public ResponseEntity<MatriculaResponseDTO> atualizarMatricula(@Valid @RequestBody MatriculaRequestDTO dto) {
        MatriculaResponseDTO matriculaAtualizada = matriculaService.atualizarMatricula(dto);
        if (matriculaAtualizada != null) {
            return ResponseEntity.status(200).body(matriculaAtualizada);
        }
        return ResponseEntity.status(404).build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir matrícula por ID", description = "Cancela/remove uma matrícula do sistema através do seu ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Matrícula excluída com sucesso!", content = @Content),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada.", content = @Content)
    })
    public ResponseEntity<?> excluirMatricula(@PathVariable("id") int id) {
        if (matriculaService.excluirMatriculaPorId(id)) {
            return ResponseEntity.status(204).build();
        }

        Map<String, Object> erro = new HashMap<>();
        erro.put("status", 404);
        erro.put("mensagem", "A matrícula com ID " + id + " não foi encontrada!");
        erro.put("timestamp", LocalDateTime.now());

        return ResponseEntity.status(404).body(erro);
    }
}
