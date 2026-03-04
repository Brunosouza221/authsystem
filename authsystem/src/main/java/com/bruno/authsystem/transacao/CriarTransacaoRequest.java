package com.bruno.authsystem.transacao;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CriarTransacaoRequest(
        @NotNull Long usuarioId,
        @NotNull Long produtoId,
        @NotNull TipoTransacao tipo,
        @Min(1) Integer diasAluguel
) {
}
