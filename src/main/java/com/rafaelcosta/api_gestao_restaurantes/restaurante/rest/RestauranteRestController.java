package com.rafaelcosta.api_gestao_restaurantes.restaurante.rest;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.controller.RestauranteController;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.request.AtualizarRestauranteRequest;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.request.CadastrarRestauranteRequest;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.response.RestauranteResponse;
import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.swagger.SwaggerExamples;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/restaurantes")
public class RestauranteRestController {
    private final IRestauranteGateway restauranteGateway;
    private final IUsuarioGateway usuarioGateway;

    private RestauranteController controller() {
        return RestauranteController.create(restauranteGateway, usuarioGateway);
    }

    @Operation(summary = "Cadastra um restaurante")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Restaurante cadastrado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = RestauranteResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Usuário informado não possui perfil de dono",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_403)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Usuário dono não encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @PostMapping
    public ResponseEntity<RestauranteResponse> cadastrar(@RequestBody @Valid CadastrarRestauranteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(controller().cadastrar(request));
    }

    @Operation(summary = "Busca restaurante por id")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Restaurante encontrado",
                    content = @Content(
                            schema = @Schema(implementation = RestauranteResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Restaurante não encontrado",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<RestauranteResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(controller().buscarPorId(id));
    }

    @Operation(summary = "Lista todos os restaurantes")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Restaurantes listados com sucesso"
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<List<RestauranteResponse>> listarTodos() {
        return ResponseEntity.ok(controller().listarTodos());
    }

    @Operation(summary = "Lista restaurantes por dono")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Restaurantes listados com sucesso"
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/por-dono/{donoId}")
    public ResponseEntity<List<RestauranteResponse>> listarPorDono(@PathVariable UUID donoId) {
        return ResponseEntity.ok(controller().listarPorDono(donoId));
    }

    @Operation(summary = "Atualiza restaurante")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Restaurante atualizado com sucesso",
                    content = @Content(schema = @Schema(implementation = RestauranteResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Restaurante ou dono não encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Usuário informado não possui perfil de dono",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_403)
                    )
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @PutMapping("/{id}")
    public ResponseEntity<RestauranteResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarRestauranteRequest request
    ) {
        return ResponseEntity.ok(controller().atualizar(id, request));
    }

    @Operation(summary = "Exclui restaurante")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Restaurante excluído com sucesso"
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        controller().excluir(id);
        return ResponseEntity.noContent().build();
    }
}
