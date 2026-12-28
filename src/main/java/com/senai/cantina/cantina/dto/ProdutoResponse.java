package com.senai.cantina.cantina.dto;

import java.math.BigDecimal;

import com.senai.cantina.cantina.model.Produto;
import com.senai.cantina.cantina.model.Produto.CategoriaProduto;

public record ProdutoResponse(
        Long id,
        String nome,
        String descricao,
        CategoriaProduto categoria,
        BigDecimal preco,
        boolean disponivel
) {

    public static ProdutoResponse de(Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getCategoria(),
                produto.getPrecoVenda(),
                produto.getEstoqueAtual() > 0
        );
    }
}