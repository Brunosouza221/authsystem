package com.bruno.authsystem.transacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransacaoResponse(
        Long id,
        Long usuarioId,
        String usuarioNome,
        Long produtoId,
        String produtoNome,
        TipoTransacao tipo,
        Integer diasAluguel,
        BigDecimal valorTotal,
        LocalDateTime criadoEm
) {
    public static TransacaoResponse fromEntity(Transacao transacao) {
        return new TransacaoResponse(
                transacao.getId(),
                transacao.getUsuario().getId(),
                transacao.getUsuario().getNome(),
                transacao.getProduto().getId(),
                transacao.getProduto().getNome(),
                transacao.getTipo(),
                transacao.getDiasAluguel(),
                transacao.getValorTotal(),
                transacao.getCriadoEm()
        );
    }
}
