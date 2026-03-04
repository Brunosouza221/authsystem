package com.bruno.authsystem.transacao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findByUsuarioIdOrderByCriadoEmDesc(Long usuarioId);
}
