package com.bruno.authsystem.produto;

import java.math.BigDecimal;

public record ProdutoResponse(
        Long id,
        String nome,
        String descricao,
        BigDecimal precoDiaria,
        BigDecimal precoCompra
) {
    public static ProdutoResponse fromEntity(Produto produto) {
        return new ProdutoResponse(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPrecoDiaria(),
                produto.getPrecoCompra()
        );
    }
}
