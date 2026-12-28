package com.senai.cantina.cantina.api;

import java.net.URI;
import java.util.List;

import com.senai.cantina.cantina.dto.ProdutoRequest;
import com.senai.cantina.cantina.dto.ProdutoResponse;
import com.senai.cantina.cantina.exception.RecursoNaoEncontradoException;
import com.senai.cantina.cantina.model.Produto;
import com.senai.cantina.cantina.model.Produto.CategoriaProduto;
import com.senai.cantina.cantina.service.ProdutoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Produtos")
@RestController
@RequestMapping("/api/produtos")
public class ProdutoApiController {

    private final ProdutoService produtoService;

    public ProdutoApiController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @Operation(summary = "Lista os produtos ativos, com filtro por categoria e nome")
    @GetMapping
    public List<ProdutoResponse> listar(
            @RequestParam(required = false) CategoriaProduto categoria,
            @RequestParam(required = false) String nome
    ) {
        return produtoService.filtrar(categoria, nome)
                .stream()
                .map(ProdutoResponse::de)
                .toList();
    }

    @Operation(summary = "Busca um produto pelo id")
    @GetMapping("/{id}")
    public ProdutoResponse buscar(@PathVariable Long id) {
        Produto produto = produtoService.buscarPorId(id);

        if (!produto.isAtivo()) {
            throw new RecursoNaoEncontradoException("produto", id);
        }

        return ProdutoResponse.de(produto);
    }

    @Operation(summary = "Cadastra um produto (só gerente)")
    @SecurityRequirement(name = "basic")
    @PostMapping
    public ResponseEntity<ProdutoResponse> cadastrar(
            @Valid @RequestBody ProdutoRequest request
    ) {
        Produto salvo = produtoService.cadastrar(request.paraProduto());

        return ResponseEntity
                .created(URI.create("/api/produtos/" + salvo.getId()))
                .body(ProdutoResponse.de(salvo));
    }
}