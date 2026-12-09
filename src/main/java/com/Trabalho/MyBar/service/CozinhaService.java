package com.Trabalho.MyBar.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.Trabalho.MyBar.dto.PedidoOperacionalDTO;
import com.Trabalho.MyBar.model.ItensDaConta;
import com.Trabalho.MyBar.repository.ItensDaContaRepository;

@Service
public class CozinhaService {

    @Autowired
    private ItensDaContaRepository itensDaContaRepository;

    @Autowired
    private ConfiguracaoService configuracaoService;

    public List<PedidoOperacionalDTO> pesquisarPedidos(Integer numeroConta, String statusFiltro) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        return itensDaContaRepository.listarPedidosCozinha(numeroConta).stream()
                .map(this::toDto)
                .filter(dto -> statusFiltro == null || statusFiltro.isBlank() || dto.getStatus().equalsIgnoreCase(statusFiltro.trim()))
                .sorted(Comparator.comparingInt((PedidoOperacionalDTO d) -> prioridadeStatus(d.getStatus()))
                        .thenComparing(PedidoOperacionalDTO::getId))
                .toList();
    }

    @Transactional
    public PedidoOperacionalDTO receberPedido(Integer itemContaId) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        ItensDaConta item = buscarItemCozinhaValido(itemContaId);
        if (item.getData_recebimento_cozinha() != null) {
            throw new IllegalStateException("Este pedido já foi recebido pela cozinha.");
        }

        item.setData_recebimento_cozinha(LocalDate.now());
        item.setHora_recebimento_cozinha(LocalTime.now().withSecond(0).withNano(0));

        return toDto(itensDaContaRepository.save(item));
    }

    @Transactional
    public PedidoOperacionalDTO entregarPedido(Integer itemContaId) {
        configuracaoService.exigirModo(ConfiguracaoService.MODO_ATENDIMENTO);

        ItensDaConta item = buscarItemCozinhaValido(itemContaId);
        if (item.getData_recebimento_cozinha() == null) {
            throw new IllegalStateException("O pedido precisa ser recebido antes de ser entregue.");
        }
        if (item.getData_entrega_cozinha() != null) {
            throw new IllegalStateException("Este pedido já foi entregue pela cozinha.");
        }

        item.setData_entrega_cozinha(LocalDate.now());
        item.setHora_entrega_cozinha(LocalTime.now().withSecond(0).withNano(0));

        return toDto(itensDaContaRepository.save(item));
    }

    private ItensDaConta buscarItemCozinhaValido(Integer itemContaId) {
        ItensDaConta item = itensDaContaRepository.findById(itemContaId)
                .orElseThrow(() -> new IllegalArgumentException("Pedido não encontrado."));

        if (!item.isAtivo() || !item.getConta_id().isAtivo()) {
            throw new IllegalStateException("O pedido ou a conta não está mais ativa.");
        }
        if (!item.getItem_cardapio_codigo().getTipo_item_codigo().getCozinha()) {
            throw new IllegalStateException("Este item não pertence à cozinha.");
        }
        return item;
    }

    private PedidoOperacionalDTO toDto(ItensDaConta ic) {
        String status;
        if (ic.getData_entrega_cozinha() != null) {
            status = "Entregue";
        } else if (ic.getData_recebimento_cozinha() != null) {
            status = "Recebido";
        } else {
            status = "Solicitado";
        }

        PedidoOperacionalDTO dto = new PedidoOperacionalDTO();
        dto.setId(ic.getId());
        dto.setNumeroConta(ic.getConta_id().getNumero());
        dto.setNomeCliente(ic.getConta_id().getCliente_cpf().getNome());
        dto.setTipoItem(ic.getItem_cardapio_codigo().getTipo_item_codigo().getDescricao());
        dto.setDescricaoItem(ic.getItem_cardapio_codigo().getDescricao());
        dto.setQuantidade(ic.getQuantidade());
        dto.setCozinha(true);
        dto.setDataSolicitacao(ic.getData_solicitacao());
        dto.setHoraSolicitacao(ic.getHora_solicitacao());
        dto.setStatus(status);
        dto.setPodeReceber("Solicitado".equals(status));
        dto.setPodeEntregar("Recebido".equals(status));
        return dto;
    }

    private int prioridadeStatus(String status) {
        return switch (status) {
            case "Solicitado" -> 1;
            case "Recebido" -> 2;
            default -> 3;
        };
    }
}