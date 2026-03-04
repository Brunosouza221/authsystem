package com.bruno.authsystem.produto;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProdutoService implements CommandLineRunner {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<ProdutoResponse> listarAtivos() {
        return produtoRepository.findByAtivoTrueOrderByNomeAsc()
                .stream()
                .map(ProdutoResponse::fromEntity)
                .toList();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado"));
    }

    @Override
    public void run(String... args) {
        if (produtoRepository.count() > 0) {
            return;
        }

        produtoRepository.save(criarProduto("Furadeira Profissional", "Ideal para obras e reparos em casa.", 35, 420));
        produtoRepository.save(criarProduto("Bicicleta Urbana", "Confortavel para passeios e deslocamentos.", 28, 890));
        produtoRepository.save(criarProduto("Projetor Full HD", "Perfeito para eventos, aulas e cinema em casa.", 55, 1350));
        produtoRepository.save(criarProduto("Camera Mirrorless", "Qualidade premium para fotos e videos.", 80, 2800));
    }

    private Produto criarProduto(String nome, String descricao, double precoDiaria, double precoCompra) {
        Produto produto = new Produto();
        produto.setNome(nome);
        produto.setDescricao(descricao);
        produto.setPrecoDiaria(BigDecimal.valueOf(precoDiaria));
        produto.setPrecoCompra(BigDecimal.valueOf(precoCompra));
        produto.setAtivo(true);
        return produto;
    }
}
