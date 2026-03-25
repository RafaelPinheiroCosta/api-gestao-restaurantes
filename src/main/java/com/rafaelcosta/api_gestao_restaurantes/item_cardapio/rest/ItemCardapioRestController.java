package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.controller.ItemCardapioController;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.request.AtualizarItemCardapioRequest;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.request.CadastrarItemCardapioRequest;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.response.ItemCardapioResponse;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.swagger.SwaggerExamples;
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

@RestController
@RequestMapping("/api/v1/itens-cardapio")
@AllArgsConstructor
public class ItemCardapioRestController {
    private final IItemCardapioGateway itemCardapioGateway;
    private final IRestauranteGateway restauranteGateway;

    private ItemCardapioController controller() {
        return ItemCardapioController.create(itemCardapioGateway, restauranteGateway);
    }

    @Operation(summary = "Cadastra item do cardápio")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Item cadastrado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = ItemCardapioResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Restaurante não encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @PostMapping
    public ResponseEntity<ItemCardapioResponse> cadastrar(@RequestBody @Valid CadastrarItemCardapioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(controller().cadastrar(request));
    }

    @Operation(summary = "Busca item do cardápio por id")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Item encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ItemCardapioResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Item não encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<ItemCardapioResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(controller().buscarPorId(id));
    }

    @Operation(summary = "Lista todos os itens do cardápio")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Itens listados com sucesso")
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<List<ItemCardapioResponse>> listarTodos() {
        return ResponseEntity.ok(controller().listarTodos());
    }

    @Operation(summary = "Lista itens por restaurante")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Itens listados com sucesso"
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/por-restaurante/{restauranteId}")
    public ResponseEntity<List<ItemCardapioResponse>> listarPorRestaurante(@PathVariable Long restauranteId) {
        return ResponseEntity.ok(controller().listarPorRestaurante(restauranteId));
    }

    @Operation(summary = "Atualiza item do cardápio")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Item atualizado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = ItemCardapioResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Item ou restaurante não encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @PutMapping("/{id}")
    public ResponseEntity<ItemCardapioResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarItemCardapioRequest request
    ) {
        return ResponseEntity.ok(controller().atualizar(id, request));
    }

    @Operation(summary = "Exclui item do cardápio")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Item excluído com sucesso")})
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        controller().excluir(id);
        return ResponseEntity.noContent().build();
    }
}
