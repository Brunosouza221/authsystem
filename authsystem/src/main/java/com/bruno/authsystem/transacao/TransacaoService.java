package com.bruno.authsystem.transacao;

import com.bruno.authsystem.produto.Produto;
import com.bruno.authsystem.produto.ProdutoService;
import com.bruno.authsystem.user.Usuario;
import com.bruno.authsystem.user.UsuarioService;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final UsuarioService usuarioService;
    private final ProdutoService produtoService;

    public TransacaoService(
            TransacaoRepository transacaoRepository,
            UsuarioService usuarioService,
            ProdutoService produtoService
    ) {
        this.transacaoRepository = transacaoRepository;
        this.usuarioService = usuarioService;
        this.produtoService = produtoService;
    }

    public TransacaoResponse criar(CriarTransacaoRequest request) {
        Usuario usuario = usuarioService.buscarPorId(request.usuarioId());
        Produto produto = produtoService.buscarPorId(request.produtoId());

        BigDecimal valorTotal;
        Integer diasAluguel = null;

        if (request.tipo() == TipoTransacao.ALUGUEL) {
            if (request.diasAluguel() == null || request.diasAluguel() < 1) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe os dias de aluguel");
            }
            diasAluguel = request.diasAluguel();
            valorTotal = produto.getPrecoDiaria().multiply(BigDecimal.valueOf(diasAluguel));
        } else if (request.tipo() == TipoTransacao.COMPRA) {
            valorTotal = produto.getPrecoCompra();
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo de transacao invalido");
        }

        Transacao transacao = new Transacao();
        transacao.setUsuario(usuario);
        transacao.setProduto(produto);
        transacao.setTipo(request.tipo());
        transacao.setDiasAluguel(diasAluguel);
        transacao.setValorTotal(valorTotal);
        transacao.setCriadoEm(LocalDateTime.now());

        return TransacaoResponse.fromEntity(transacaoRepository.save(transacao));
    }

    public List<TransacaoResponse> listarPorUsuario(Long usuarioId) {
        usuarioService.buscarPorId(usuarioId);
        return transacaoRepository.findByUsuarioIdOrderByCriadoEmDesc(usuarioId)
                .stream()
                .map(TransacaoResponse::fromEntity)
                .toList();
    }
}
