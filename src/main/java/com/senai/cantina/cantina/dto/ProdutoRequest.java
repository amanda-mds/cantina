package com.senai.cantina.cantina.dto;

import java.math.BigDecimal;

import com.senai.cantina.cantina.model.Produto;
import com.senai.cantina.cantina.model.Produto.CategoriaProduto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProdutoRequest(

        @NotBlank(message = "Nome do produto é obrigatório")
        @Size(min = 2, max = 100, message = "Nome deve conter entre 2 e 100 caracteres")
        String nome,

        @Size(max = 500, message = "Descrição deve conter no máximo 500 caracteres")
        String descricao,

        @NotNull(message = "Categoria é obrigatória")
        CategoriaProduto categoria,

        @NotNull(message = "Preço de custo é obrigatório")
        @DecimalMin(value = "0.00", message = "Preço de custo não pode ser negativo")
        BigDecimal precoCusto,

        @NotNull(message = "Preço de venda é obrigatório")
        @DecimalMin(value = "0.01", message = "Preço de venda deve ser maior que zero")
        BigDecimal precoVenda,

        @NotNull(message = "Estoque mínimo é obrigatório")
        @PositiveOrZero(message = "Estoque mínimo não pode ser negativo")
        Integer estoqueMinimo,

        @NotNull(message = "Informe se o produto é perecível")
        Boolean perecivel
) {

    public Produto paraProduto() {
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setDescricao(descricao);
        produto.setCategoria(categoria);
        produto.setPrecoCusto(precoCusto);
        produto.setPrecoVenda(precoVenda);
        produto.setEstoqueMinimo(estoqueMinimo);
        produto.setPerecivel(perecivel);
        return produto;
    }
}